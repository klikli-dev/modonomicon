/*
 * SPDX-FileCopyrightText: 2024 DaFuqs
 *
 * SPDX-License-Identifier: MIT
 */

package com.klikli_dev.modonomicon.client.gui.book;

import com.klikli_dev.modonomicon.client.debug.BookDebugOverlay;
import com.klikli_dev.modonomicon.client.gui.BookGuiManager;
import com.klikli_dev.modonomicon.client.gui.book.button.ArrowButton;
import com.klikli_dev.modonomicon.client.gui.book.button.ExitButton;
import com.klikli_dev.modonomicon.client.gui.book.entry.BookEntryScreen;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.InputType;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

public abstract class BookPaginatedScreen extends Screen implements BookScreenWithButtons {

    public static final int FULL_WIDTH = 272;
    public static final int FULL_HEIGHT = 180;

    public static final int BOOK_BACKGROUND_WIDTH = 272;
    public static final int BOOK_BACKGROUND_HEIGHT = 178;

    protected int bookLeft;
    protected int bookTop;

    protected boolean addExitButton;

    public BookPaginatedScreen(Component component) {
        this(component, true);
    }

    public BookPaginatedScreen(Component component, boolean addExitButton) {
        super(component);

        this.addExitButton = addExitButton;
    }

    @Override
    protected void init() {
        this.bookLeft = (this.width - BOOK_BACKGROUND_WIDTH) / 2;
        this.bookTop = (this.height - BOOK_BACKGROUND_HEIGHT) / 2;

        this.initNavigationButtons();
    }

    protected void initNavigationButtons() {
        this.addRenderableWidget(new ArrowButton(this, this.bookLeft - 4, this.bookTop + FULL_HEIGHT - 6, true, () -> this.canSeeArrowButton(true), this::handleArrowButton));
        this.addRenderableWidget(new ArrowButton(this, this.bookLeft + FULL_WIDTH - 14, this.bookTop + FULL_HEIGHT - 6, false, () -> this.canSeeArrowButton(false), this::handleArrowButton));
        if (this.addExitButton) {
            this.addRenderableWidget(new ExitButton(this, this.bookLeft + FULL_WIDTH - 10, this.bookTop - 2, this::handleExitButton));
        }
    }

    public void handleExitButton(Button button) {
        this.onClose();
    }

    public abstract boolean canSeeArrowButton(boolean left);

    /**
     * Needs to use Button instead of ArrowButton to conform to Button.OnPress otherwise we can't use it as method
     * reference, which we need - lambda can't use this in super constructor call.
     */
    public void handleArrowButton(Button button) {
        this.flipPage(((ArrowButton) button).left, true);
    }

    protected abstract void flipPage(boolean left, boolean playSound);

    protected boolean isClickOutsideEntry(double pMouseX, double pMouseY) {
        return pMouseX < this.bookLeft - BookEntryScreen.CLICK_SAFETY_MARGIN
                || pMouseX > this.bookLeft + BookEntryScreen.FULL_WIDTH + BookEntryScreen.CLICK_SAFETY_MARGIN
                || pMouseY < this.bookTop - BookEntryScreen.CLICK_SAFETY_MARGIN
                || pMouseY > this.bookTop + BookEntryScreen.FULL_HEIGHT + BookEntryScreen.CLICK_SAFETY_MARGIN;
    }

    /**
     * Whether the mouse is over any widget (including widgets that extend outside the book, like side buttons).
     */
    protected boolean isMouseOverWidget(double mouseX, double mouseY) {
        return this.children().stream().anyMatch(child -> child.isMouseOver(mouseX, mouseY));
    }

    protected boolean isArrowKeyCode(int keyCode) {
        return keyCode == InputConstants.KEY_LEFT || keyCode == InputConstants.KEY_RIGHT || keyCode == InputConstants.KEY_UP || keyCode == InputConstants.KEY_DOWN;
    }

    @Override
    public boolean keyPressed(KeyEvent event) {
        //toggle the book debug overlay, only active if enabled in the client config
        if (event.key() == BookDebugOverlay.TOGGLE_KEY && BookDebugOverlay.toggle()) {
            return true;
        }

        if (event.key() == InputConstants.KEY_BACKSPACE) {
            this.back();
            return true;
        }

        if (this.isArrowKeyCode(event.key())) {
            if (event.key() == InputConstants.KEY_LEFT) {
                this.flipPage(true, true);
            } else if (event.key() == InputConstants.KEY_RIGHT) {
                this.flipPage(false, true);
            }
            // Hide all tooltips
            this.minecraft.setLastInputType(InputType.NONE);
            return true;
        }

        if (this.shouldCloseOnInventoryKey() && this.minecraft.options.keyInventory.matches(event)) {
            BookGuiManager.get().closeAll();
            return true;
        }

        return super.keyPressed(event);
    }

    @Override
    public boolean keyReleased(KeyEvent event) {
        if (this.isArrowKeyCode(event.key())) {
            // Hide all tooltips
            this.minecraft.setLastInputType(InputType.NONE);
            return true;
        }

        return super.keyReleased(event);
    }

    /**
     * Whether pressing the inventory key should close the book.
     * Search-like screens override this to keep typing working while the search field is focused.
     */
    protected boolean shouldCloseOnInventoryKey() {
        return true;
    }

    public boolean canSeeBackButton() {
        return BookGuiManager.get().getHistorySize(this.getBook().getId()) > 0;
    }

    public void handleBackButton(Button button) {
        this.back();
    }

    public void back() {
        if (BookGuiManager.get().getHistorySize(this.getBook().getId()) > 0) {
            var lastPage = BookGuiManager.get().popHistory(this.getBook().getId());
            BookGuiManager.get().openEntry(lastPage.bookId(), lastPage.categoryId(), lastPage.entryId(), lastPage.page(), lastPage.displayPage());
        } else {
            this.onClose();
        }
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean isDoubleClick) {
        if (this.isClickOutsideEntry(event.x(), event.y())) {
            //side buttons (entry tabs, bookmarks, ...) can extend past the click safety margin.
            //They show their hover state there, so a click on them must activate them instead of closing the book.
            if (this.isMouseOverWidget(event.x(), event.y())) {
                return super.mouseClicked(event, isDoubleClick);
            }

            this.onClose();
            return true; //need to return, otherwise a right click outside the entry causes a double-close (the whole book, due to calling .back() below)
        }

        if (event.button() == InputConstants.MOUSE_BUTTON_RIGHT) {
            this.back();
            return true;
        }


        return super.mouseClicked(event, isDoubleClick);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double scrollX, double scrollY) {
        if (scrollY < 0) {
            this.flipPage(false, true);
        } else if (scrollY > 0) {
            this.flipPage(true, true);
        }

        return true;
    }
}
