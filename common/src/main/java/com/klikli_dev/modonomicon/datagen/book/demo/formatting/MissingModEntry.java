// SPDX-FileCopyrightText: 2026 klikli-dev
//
// SPDX-License-Identifier: MIT

package com.klikli_dev.modonomicon.datagen.book.demo.formatting;

import com.klikli_dev.modonomicon.api.datagen.CategoryProvider;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookEntryModel;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.condition.BookModLoadedConditionModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;
import net.minecraft.world.item.Items;

public class MissingModEntry extends EntryProvider {
    public static final String ID = "missing_mod_entry";

    /**
     * A mod id that is never present, so this entry is always removed when the book is loaded.
     */
    public static final String MISSING_MOD_ID = "nonexistent_mod";

    public MissingModEntry(CategoryProvider parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("page1", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText())
        );
        this.pageTitle("Missing Mod Entry");
        this.pageText("""
                You can only read this entry if the mod "%s" is loaded.
                In the demo book it never is, so this entry is removed when the book loads
                and links to it are invalid. See the conditional link entry for an example.
                """.formatted(MISSING_MOD_ID));
    }

    @Override
    protected BookEntryModel additionalSetup(BookEntryModel entry) {
        return entry.withLoadCondition(BookModLoadedConditionModel.create().withModId(MISSING_MOD_ID));
    }

    @Override
    protected String entryName() {
        return "Missing Mod Entry";
    }

    @Override
    protected String entryDescription() {
        return "An entry that is only loaded if a mod that is never present is loaded.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.LINK;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(Items.BARRIER);
    }

    @Override
    protected String entryId() {
        return ID;
    }
}
