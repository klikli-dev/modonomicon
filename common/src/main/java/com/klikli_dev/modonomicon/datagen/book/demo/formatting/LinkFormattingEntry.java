// SPDX-FileCopyrightText: 2024 klikli-dev
//
// SPDX-License-Identifier: MIT

package com.klikli_dev.modonomicon.datagen.book.demo.formatting;

import com.klikli_dev.modonomicon.api.datagen.CategoryProvider;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.klikli_dev.modonomicon.datagen.book.demo.FeaturesCategory;
import com.klikli_dev.modonomicon.datagen.book.demo.FormattingCategory;
import com.klikli_dev.modonomicon.datagen.book.demo.ScholarshipCategory;
import com.klikli_dev.modonomicon.datagen.book.demo.scholarship.ConditionAdvancementEntry;
import com.klikli_dev.modonomicon.datagen.book.demo.features.MultiblockEntry;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;
import net.minecraft.world.item.Items;

public class LinkFormattingEntry extends EntryProvider {
    public static final String ID = "link";

    public LinkFormattingEntry(CategoryProvider parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {

        this.page("page1", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText())
        );
        this.pageTitle("Http Links");
        this.pageText("""
                [Click me!](https://klikli-dev.github.io/modonomicon/) \\
                [Or me!](https://github.com/klikli-dev/modonomicon)
                """
        );


        this.page("page2", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText())
        );
        this.pageTitle("Book Links");
        this.pageText("""
                        {0} \\
                        {1} \\
                        {2} \\
                        [Fully qualified link](entry://modonomicon:demo/formatting/basic) \\
                        {3} \\
                        {4}
                        """,
                this.entryLink("View a Multiblock", FeaturesCategory.ID, MultiblockEntry.ID),
                this.entryLink("View a Condition", ScholarshipCategory.ID, ConditionAdvancementEntry.ID),
                this.entryLink("View basic formatting", FormattingCategory.ID, BasicFormattingEntry.ID),
                this.entryLink("Always locked", FormattingCategory.ID, AlwaysLockedEntry.ID),
                this.categoryLink("View Features Category", FeaturesCategory.ID)
        );

//        this.page("page3", () -> BookTextPageModel.create()
//                .withTitle(this.context().pageTitle())
//                .withText(this.context().pageText())
//        );
//        this.pageTitle("Patchouli Links");
//        this.pageText("""
//                [Link to a Patchouli Entry](patchouli://occultism:dictionary_of_spirits//misc/books_of_calling)
//                """
//        );


        this.page("invalid_link", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText())
        );
        this.pageTitle("Invalid Link");
        this.pageText("""
                {0}
                {1}
                """,
                this.entryLink("This is an invalid link.", "a_cat", "an_entry"),
                this.entryLinkWithInvalidLinkMessage("This invalid link has a custom message.", "a_cat", "another_missing_entry", "Custom invalid link: %s")
        );
    }

    @Override
    protected String entryName() {
        return "Link Formatting Entry";
    }

    @Override
    protected String entryDescription() {
        return "An entry showcasing link formatting.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.LINK;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(Items.WRITABLE_BOOK);
    }

    @Override
    protected String entryId() {
        return ID;
    }
}

