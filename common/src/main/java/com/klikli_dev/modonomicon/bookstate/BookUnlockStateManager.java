/*
 * SPDX-FileCopyrightText: 2023 klikli-dev
 *
 * SPDX-License-Identifier: MIT
 */

package com.klikli_dev.modonomicon.bookstate;

import com.klikli_dev.modonomicon.Modonomicon;
import com.klikli_dev.modonomicon.book.Book;
import com.klikli_dev.modonomicon.book.BookCategory;
import com.klikli_dev.modonomicon.book.BookCommand;
import com.klikli_dev.modonomicon.book.entries.BookEntry;
import com.klikli_dev.modonomicon.book.page.BookPage;
import com.klikli_dev.modonomicon.data.BookDataManager;
import com.klikli_dev.modonomicon.networking.RequestSyncBookStatesMessage;
import com.klikli_dev.modonomicon.networking.SyncBookUnlockStatesMessage;
import com.klikli_dev.modonomicon.platform.Services;
import it.unimi.dsi.fastutil.objects.Object2LongArrayMap;
import it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.players.PlayerList;
import net.minecraft.util.datafix.DataFixTypes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.saveddata.SavedData;

import java.util.List;
import java.util.Set;
import java.util.UUID;

public class BookUnlockStateManager {

    private static final BookUnlockStateManager instance = new BookUnlockStateManager();
    private static final long ADVANCEMENT_UPDATE_COOLDOWN_TICKS = 100L;
    private static final SavedData.Factory<BookStatesSaveData> SAVE_DATA_FACTORY = new SavedData.Factory<>(BookStatesSaveData::new, BookStatesSaveData::load, DataFixTypes.PLAYER);
    private final Set<UUID> syncRequestedPlayers = new ObjectLinkedOpenHashSet<>();
    private final Set<UUID> immediateAdvancementUpdatePlayers = new ObjectLinkedOpenHashSet<>();
    private final Set<UUID> advancementUpdateRequestedPlayers = new ObjectLinkedOpenHashSet<>();
    private final Object2LongArrayMap<UUID> lastAdvancementUpdateRequests = new Object2LongArrayMap<>();
    public volatile BookStatesSaveData saveData;
    private boolean wasLoaded = false;

    public static BookUnlockStateManager get() {
        return instance;
    }

    public void resetRuntimeState() {
        this.syncRequestedPlayers.clear();
        this.immediateAdvancementUpdatePlayers.clear();
        this.advancementUpdateRequestedPlayers.clear();
        this.lastAdvancementUpdateRequests.clear();
        this.wasLoaded = false;
    }

    private BookUnlockStates getStateFor(Player player) {
        return this.getSaveData(player).getUnlockStates(player.getUUID());
    }

    public String getUnlockCodeFor(Player player, Book book) {
        return this.getStateFor(player).getUnlockCode(book);
    }

    public Book applyUnlockCodeFor(ServerPlayer player, String unlockCode) {
        var data = this.getSaveData(player);
        var book = data.getUnlockStates(player.getUUID()).applyUnlockCode(unlockCode);
        if (book != null) {
            data.setDirty();
            this.syncFor(player);
        }
        return book;
    }

    public void syncFor(ServerPlayer player) {
        Services.NETWORK.sendTo(player, new SyncBookUnlockStatesMessage(this.getStateFor(player)));
    }

    public void updateAndSyncFor(ServerPlayer player) {
        if (BookDataManager.get().areBooksBuilt()) {
            var data = this.getSaveData(player);
            data.getUnlockStates(player.getUUID()).update(player);
            data.setDirty();
            this.syncFor(player);
        } else {
            this.syncRequestedPlayers.add(player.getUUID());
            this.wasLoaded = false;
        }
    }

    public List<ResourceLocation> getBooksFor(Player player) {
        return this.getStateFor(player).getBooks();
    }

    public void resetFor(ServerPlayer player, Book book) {
        var data = this.getSaveData(player);
        data.getUnlockStates(player.getUUID()).reset(book);
        data.setDirty();
        this.syncFor(player);
    }

    public boolean isUnlockedFor(Player player, BookCategory category) {
        return this.getStateFor(player).isUnlocked(category);
    }

    public boolean isUnlockedFor(Player player, BookEntry entry) {
        return this.getStateFor(player).isUnlocked(entry);
    }

    public boolean isUnlockedFor(Player player, BookPage page) {
        return this.getStateFor(player).isUnlocked(page);
    }

    public List<BookPage> getUnlockedPagesFor(Player player, BookEntry entry) {
        return this.getStateFor(player).getUnlockedPagesIn(entry);
    }

    public boolean isReadFor(Player player, BookEntry entry) {
        return this.getStateFor(player).isRead(entry);
    }

    public boolean canRunFor(Player player, BookCommand command) {
        return this.getStateFor(player).canRun(command);
    }

    /**
     * Sets the given command as run (counts up the run count).
     * Modifies state, but needs to be run on client side to update the book gui quickly.
     * Does not call syncFor, needs to be done by the caller side if needed.
     */
    public void setRunFor(Player player, BookCommand command) {
        this.getStateFor(player).setRun(command);
    }

    /**
     * Modifies state, but does not call syncFor, needs to be done by the caller side if needed.
     */
    public boolean readFor(ServerPlayer player, BookEntry entry) {
        return this.getStateFor(player).read(entry, player);
    }

    public void onAdvancement(ServerPlayer player) {
        var uuid = player.getUUID();
        var gameTime = player.level().getGameTime();
        var hasLastUpdate = this.lastAdvancementUpdateRequests.containsKey(uuid);
        var lastAdvancementUpdate = this.lastAdvancementUpdateRequests.getOrDefault(uuid, 0L);

        // If the player has not requested an update in the last 5 seconds (or ever / time rewound),
        // queue for an immediate update at the end of this tick so same-tick advancements coalesce.
        // Otherwise, queue for the periodic 5-second update.
        if (!hasLastUpdate || gameTime < lastAdvancementUpdate || gameTime - lastAdvancementUpdate > ADVANCEMENT_UPDATE_COOLDOWN_TICKS) {
            this.immediateAdvancementUpdatePlayers.add(uuid);
        } else {
            this.advancementUpdateRequestedPlayers.add(uuid);
        }
    }

    /**
     * On the server will use the player reference to obtain the BookStatesSaveData from the overworld data storage.
     * Won't do anything on the client, clients get their save data set by the server via packet.
     */
    private BookStatesSaveData getSaveData(Player player) {
        if (player instanceof ServerPlayer serverPlayer) {
            var server = serverPlayer.getServer();
            if (server != null) {
                var overworld = server.overworld();
                if (overworld != null) {
                    var data = overworld.getDataStorage().computeIfAbsent(SAVE_DATA_FACTORY, BookStatesSaveData.ID);
                    this.saveData = data;
                    return data;
                }
            }
        }
        var data = this.saveData;
        if (data == null) {
            //this should not happen, we set an empty object to prevent a crash
            data = new BookStatesSaveData();
            this.saveData = data;
            if (!(player instanceof ServerPlayer)) {
                //and we request a sync
                Services.NETWORK.sendToServer(RequestSyncBookStatesMessage.INSTANCE);
                Modonomicon.LOG.error("Tried to get Modonomicon save data for player on client side, but was not set. This should not happen. Requesting a sync from the server. Please re-open the book in a few seconds to see your progress.");
            }
        }
        return data;
    }

    public void onServerTickEnd(MinecraftServer server) {
        this.handleSyncRequestedPlayers(server);
        this.handleAdvancementUpdateRequestedPlayers(server);
    }

    /**
     * If a player unlocks a lot of advancements in a short amount of time, the state update is delayed to prevent overload.
     * This method coalesces same-tick updates and performs periodic updates for all queued players.
     */
    public void handleAdvancementUpdateRequestedPlayers(MinecraftServer server) {
        var list = server.getPlayerList();

        if (!this.immediateAdvancementUpdatePlayers.isEmpty()) {
            var immediatePlayers = List.copyOf(this.immediateAdvancementUpdatePlayers);
            this.immediateAdvancementUpdatePlayers.clear();
            for (UUID id : immediatePlayers) {
                ServerPlayer player = list.getPlayer(id);
                if (player != null) {
                    this.lastAdvancementUpdateRequests.put(id, player.level().getGameTime());
                    this.advancementUpdateRequestedPlayers.remove(id);
                    this.updateAndSyncFor(player);
                }
            }
        }

        if (server.getTickCount() % ADVANCEMENT_UPDATE_COOLDOWN_TICKS != 0) return; //We only update every 5 seconds (100 ticks)

        if (!this.advancementUpdateRequestedPlayers.isEmpty()) {
            var delayedPlayers = List.copyOf(this.advancementUpdateRequestedPlayers);
            this.advancementUpdateRequestedPlayers.clear();
            for (UUID id : delayedPlayers) {
                ServerPlayer player = list.getPlayer(id);
                if (player != null) {
                    this.lastAdvancementUpdateRequests.put(id, player.level().getGameTime());
                    this.updateAndSyncFor(player);
                }
            }
        }
    }

    /**
     * If players request a sync while the books are not built, they are queued up. 
     * This method then performs the sync for all queued players.
     */
    public void handleSyncRequestedPlayers(MinecraftServer server){
        if (server.getTickCount() % 100 != 0) return; //We only update every 5 seconds (100 ticks)
        boolean newState = BookDataManager.get().areBooksBuilt();
        if (newState != this.wasLoaded) { // we only check for things if the state changed for some reason.
            if (!this.wasLoaded && !this.syncRequestedPlayers.isEmpty()) { //we only process players if we have any and the state was correct.
                PlayerList list = server.getPlayerList();
                for (UUID id : this.syncRequestedPlayers) {
                    ServerPlayer player = list.getPlayer(id);
                    if (player != null) this.updateAndSyncFor(player);
                }
                this.syncRequestedPlayers.clear();
            }
            this.wasLoaded = newState;
        }
    }
}
