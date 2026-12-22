// SPDX-FileCopyrightText: 2026 klikli-dev
//
// SPDX-License-Identifier: MIT

package com.klikli_dev.modonomicon.datagen.book.demo.formatting;

import com.klikli_dev.modonomicon.api.datagen.CategoryProvider;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.klikli_dev.modonomicon.datagen.book.demo.FormattingCategory;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;
import net.minecraft.world.item.Items;

public class ConditionalLinkEntry extends EntryProvider {
    public static final String ID = "conditional_link";

    public ConditionalLinkEntry(CategoryProvider parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("page1", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText())
        );
        this.pageTitle("Conditional Links");
        this.pageText("""
                The link below points to an entry that only exists if the mod "{0}" is loaded.
                That mod is not loaded, so the entry is removed when the book loads and the link is invalid.
                The demo book allows opening with invalid links, so the book still opens and the link is
                shown in red with a custom hover message instead of the default one:

                {1}

                Hover over the link to see the custom message. The message is supplied as the
                CommonMark title of the link and is only shown for invalid links; it does not make the link non-blocking.
                """,
                MissingModEntry.MISSING_MOD_ID,
                this.entryLinkWithInvalidLinkMessage(
                        "Open the missing-mod entry",
                        FormattingCategory.ID,
                        MissingModEntry.ID,
                        "That entry only exists when the mod '" + MissingModEntry.MISSING_MOD_ID + "' is loaded, which it is not. (%s)"));
    }

    @Override
    protected String entryName() {
        return "Conditional Link Entry";
    }

    @Override
    protected String entryDescription() {
        return "An entry showcasing a custom message for a link to an entry removed by its load condition.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.LINK;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(Items.BOOK);
    }

    @Override
    protected String entryId() {
        return ID;
    }
}
