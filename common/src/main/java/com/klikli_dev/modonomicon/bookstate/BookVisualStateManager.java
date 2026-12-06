/*
 * SPDX-FileCopyrightText: 2023 klikli-dev
 *
 * SPDX-License-Identifier: MIT
 */

package com.klikli_dev.modonomicon.bookstate;

import com.klikli_dev.modonomicon.Modonomicon;
import com.klikli_dev.modonomicon.book.Book;
import com.klikli_dev.modonomicon.book.BookCategory;
import com.klikli_dev.modonomicon.book.entries.BookEntry;
import com.klikli_dev.modonomicon.bookstate.visual.BookVisualState;
import com.klikli_dev.modonomicon.bookstate.visual.CategoryVisualState;
import com.klikli_dev.modonomicon.bookstate.visual.EntryVisualState;
import com.klikli_dev.modonomicon.client.gui.book.BookAddress;
import com.klikli_dev.modonomicon.networking.RequestSyncBookStatesMessage;
import com.klikli_dev.modonomicon.networking.SyncBookVisualStatesMessage;
import com.klikli_dev.modonomicon.platform.Services;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.datafix.DataFixTypes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.saveddata.SavedData;

import java.util.List;

public class BookVisualStateManager {

    private static final BookVisualStateManager instance = new BookVisualStateManager();
    private static final SavedData.Factory<BookStatesSaveData> SAVE_DATA_FACTORY = new SavedData.Factory<>(BookStatesSaveData::new, BookStatesSaveData::load, DataFixTypes.PLAYER);
    public volatile BookStatesSaveData saveData;

    public static BookVisualStateManager get() {
        return instance;
    }

    private BookVisualStates getStateFor(Player player) {
        return this.getSaveData(player).getVisualStates(player.getUUID());
    }

    public BookVisualState getBookStateFor(Player player, Book book) {
        return this.getStateFor(player).getBookState(book);
    }

    public CategoryVisualState getCategoryStateFor(Player player, BookCategory category) {
        return this.getStateFor(player).getCategoryState(category);
    }

    public EntryVisualState getEntryStateFor(Player player, BookEntry entry) {
        return this.getStateFor(player).getEntryState(entry);
    }

    public List<BookAddress> getBookmarksFor(Player player, Book book) {
        return this.getStateFor(player).getBookmarks(book);
    }

    public void setEntryStateFor(ServerPlayer player, BookEntry entry, EntryVisualState state) {
        var data = this.getSaveData(player);
        data.getVisualStates(player.getUUID()).setEntryState(entry, state);
        data.setDirty();
    }

    public void setCategoryStateFor(ServerPlayer player, BookCategory category, CategoryVisualState state) {
        var data = this.getSaveData(player);
        data.getVisualStates(player.getUUID()).setCategoryState(category, state);
        data.setDirty();
    }

    public void setBookStateFor(ServerPlayer player, Book book, BookVisualState state) {
        var data = this.getSaveData(player);
        data.getVisualStates(player.getUUID()).setBookState(book, state);
        data.setDirty();
    }

    public void setBookmarksFor(ServerPlayer player, Book book, List<BookAddress> bookmarks) {
        var data = this.getSaveData(player);
        data.getVisualStates(player.getUUID()).setBookmarks(book, bookmarks);
        data.setDirty();
    }

    public void addBookmarkFor(Player player, Book book, BookAddress bookmark) {
        var data = this.getSaveData(player);
        data.getVisualStates(player.getUUID()).addBookmark(book, bookmark);
        data.setDirty();
    }

    public boolean removeBookmarkFor(Player player, Book book, BookAddress bookmark) {
        var data = this.getSaveData(player);
        var result = data.getVisualStates(player.getUUID()).removeBookmark(book, bookmark);
        data.setDirty();
        return result;
    }

    public void syncFor(ServerPlayer player) {
        Services.NETWORK.sendTo(player, new SyncBookVisualStatesMessage(this.getStateFor(player)));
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


}
