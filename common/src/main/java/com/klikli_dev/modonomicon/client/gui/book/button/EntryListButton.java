/*
 * SPDX-FileCopyrightText: 2022 klikli-dev
 * SPDX-FileCopyrightText: 2021 Authors of Patchouli
 *
 * SPDX-License-Identifier: MIT
 */


package com.klikli_dev.modonomicon.client.gui.book.button;

import com.klikli_dev.modonomicon.api.ModonomiconConstants.I18n.Gui;
import com.klikli_dev.modonomicon.book.entries.BookEntry;
import com.klikli_dev.modonomicon.bookstate.BookServices;
import com.klikli_dev.modonomicon.client.ClientTicks;
import com.klikli_dev.modonomicon.client.gui.book.BookAddress;
import com.klikli_dev.modonomicon.client.gui.book.BookContentRenderer;
import com.klikli_dev.modonomicon.client.gui.book.entry.BookEntryScreen;
import com.klikli_dev.modonomicon.client.gui.book.entry.EntryDisplayState;
import com.klikli_dev.modonomicon.data.BookDataManager;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.sounds.SoundManager;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FontDescription;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.util.ARGB;
import org.jetbrains.annotations.Nullable;

public class EntryListButton extends Button {

    private static final int ANIM_TIME = 5;

    private final BookEntry entry;
    private final @Nullable BookAddress addressToOpen;
    private float timeHovered;

    public EntryListButton(BookEntry entry, int pX, int pY, OnPress pOnPress) {
        this(entry, null, pX, pY, pOnPress);
    }

    public EntryListButton(BookEntry entry, @Nullable BookAddress addressToOpen, int pX, int pY, OnPress pOnPress) {
        super(pX, pY, BookEntryScreen.PAGE_WIDTH, 10, Component.translatable(entry.getName()), pOnPress, Button.DEFAULT_NARRATION);

        this.entry = entry;
        this.addressToOpen = addressToOpen;
    }

    public BookEntry getEntry() {
        return this.entry;
    }

    public @Nullable BookAddress getAddressToOpen() {
        return this.addressToOpen;
    }

    private int getEntryColor() {
        return 0xFF000000;
    }

    @Override
    protected void extractContents(GuiGraphicsExtractor guiGraphics) {
        if (this.active) {
            float partialTicks = guiGraphics.partialTicks();
            if (this.isHovered()) {
                this.timeHovered = Math.min(ANIM_TIME, this.timeHovered + ClientTicks.delta);
            } else {
                this.timeHovered = Math.max(0, this.timeHovered - ClientTicks.delta);
            }

            float time = Math.max(0, Math.min(ANIM_TIME, this.timeHovered + (this.isHovered() ? partialTicks : -partialTicks)));
            float widthFract = time / ANIM_TIME;
            boolean locked = !BookServices.visibility().isAccessible(Minecraft.getInstance().player, this.entry);

            guiGraphics.pose().pushMatrix();
            guiGraphics.pose().scale(0.5F, 0.5F);
            guiGraphics.fill(this.getX() * 2, (this.getY() - 1) * 2, (this.getX() + (int) ((float) this.width * widthFract)) * 2, (this.getY() + this.height + 1) * 2, 0x22000000);

            if (locked) {
                var color = ARGB.colorFromFloat(0.7f, 1f, 1f,1f);
                BookContentRenderer.drawLock(guiGraphics, this.entry.getBook(), this.getX() * 2 + 2, this.getY() * 2 + 2, color);
            } else {
                this.entry.getIcon().render(guiGraphics, this.getX() * 2 + 2, this.getY() * 2 + 2);
            }

            guiGraphics.pose().scale(2F, 2F);
            guiGraphics.pose().popMatrix();

            MutableComponent name;
            if (locked) {
                name = Component.translatable(Gui.SEARCH_ENTRY_LOCKED);
            } else {
                name = Component.translatable(this.entry.getName());
            }

            //apply the custom book font
            name.withStyle(style -> style.withFont(new FontDescription.Resource(BookDataManager.Client.get().safeFont(this.entry.getBook().getFont()))));

            int x = this.getX() + 12; //shift right to make space for the icon
            int y = this.getY() + 1;
            int maxWidth = BookEntryScreen.PAGE_WIDTH - 12; //make space for the icon and margin

            guiGraphics.pose().pushMatrix();

            var scale = Math.min(1.0f, (float) maxWidth / (float) Minecraft.getInstance().font.width(name));
            if (scale < 1) {
                guiGraphics.pose().translate(x - x * scale, y - y * scale + (Minecraft.getInstance().font.lineHeight - Minecraft.getInstance().font.lineHeight * scale) / 2.0f);
                guiGraphics.pose().scale(scale, scale);
            }
            guiGraphics.text(Minecraft.getInstance().font, name, x, y, this.getEntryColor(), false);

            guiGraphics.pose().popMatrix();

            //render marker indicator top-left of the button, same (-4, -2) relative rule as the node screen.
            //accessible entries are visible, so !locked implies the UNLOCKED display state here.
            var player = Minecraft.getInstance().player;
            if (!locked && player != null && this.entry.shouldShowMarker(player, EntryDisplayState.UNLOCKED)) {
                BookContentRenderer.drawMarkerIndicator(guiGraphics, this.entry, this.getX() - 4, this.getY() - 2);
            }
        }
    }

    @Override
    public void playDownSound(SoundManager soundHandlerIn) {
        if (this.entry != null) {
            //TODO: play flip sound
        }
    }
}
