// SPDX-FileCopyrightText: 2024 klikli-dev
//
// SPDX-License-Identifier: MIT

package com.klikli_dev.modonomicon.datagen.book.demo;

import com.klikli_dev.modonomicon.api.datagen.CategoryLayout;
import com.klikli_dev.modonomicon.api.datagen.CategoryProvider;
import com.klikli_dev.modonomicon.api.datagen.SingleBookSubProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookCategoryModel;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.book.BookBackgroundRenderingMode;
import com.klikli_dev.modonomicon.book.BookCategoryBackgroundParallaxLayer;
import com.klikli_dev.modonomicon.datagen.book.demo.formatting.AdvancedFormattingEntry;
import com.klikli_dev.modonomicon.datagen.book.demo.formatting.AlwaysLockedEntry;
import com.klikli_dev.modonomicon.datagen.book.demo.formatting.BasicFormattingEntry;
import com.klikli_dev.modonomicon.datagen.book.demo.formatting.ConditionalLinkEntry;
import com.klikli_dev.modonomicon.datagen.book.demo.formatting.LinkFormattingEntry;
import com.klikli_dev.modonomicon.datagen.book.demo.formatting.MissingModEntry;
import net.minecraft.world.item.Items;

public class FormattingCategory extends CategoryProvider {
    public static final String ID = "formatting";

    public FormattingCategory(SingleBookSubProvider parent) {
        super(parent);
    }

    @Override
    protected void configureLayout(CategoryLayout layout) {
        layout.entry(BasicFormattingEntry.ID).at(-8, -1);
        layout.entry(AdvancedFormattingEntry.ID).rightOf(BasicFormattingEntry.ID, 4);
        layout.entry(LinkFormattingEntry.ID).rightOf(AdvancedFormattingEntry.ID, 4).below(1);
        layout.entry(AlwaysLockedEntry.ID).rightOf(LinkFormattingEntry.ID, 6);
        layout.entry(ConditionalLinkEntry.ID).below(LinkFormattingEntry.ID, 4);
        layout.entry(MissingModEntry.ID).rightOf(ConditionalLinkEntry.ID, 4);
    }

    @Override
    protected void generateEntries() {
        var basicFormattingEntry = this.add(new BasicFormattingEntry(this).generate());

        var advancedFormattingEntry = this.add(new AdvancedFormattingEntry(this).generate())
                .withParent(this.parent(basicFormattingEntry));

        var linkFormattingEntry = this.add(new LinkFormattingEntry(this).generate())
                .withParent(advancedFormattingEntry);

        var alwaysLockedEntry = this.add(new AlwaysLockedEntry(this).generate());

        var conditionalLinkEntry = this.add(new ConditionalLinkEntry(this).generate())
                .withParent(linkFormattingEntry);

        this.add(new MissingModEntry(this).generate());
    }

    @Override
    protected BookCategoryModel additionalSetup(BookCategoryModel category) {
        //When first opening the category, open the basic formatting entry automatically.
        return category.withEntryToOpen(this.modLoc(ID, BasicFormattingEntry.ID), true)
                .withBackgroundParallaxLayers(
                        new BookCategoryBackgroundParallaxLayer(this.modLoc("textures/gui/parallax/flow/base.png"), 0.7f, -1, BookBackgroundRenderingMode.FIT, 1.25f),
                        new BookCategoryBackgroundParallaxLayer(this.modLoc("textures/gui/parallax/flow/1.png"), 1f, -1, BookBackgroundRenderingMode.FIT, 1.25f),
                        new BookCategoryBackgroundParallaxLayer(this.modLoc("textures/gui/parallax/flow/2.png"), 1.4f, -1, BookBackgroundRenderingMode.FIT, 1.25f)
                );
    }

    @Override
    protected String categoryName() {
        return "Formatting Category";
    }

    @Override
    protected BookIconModel categoryIcon() {
        return BookIconModel.create(Items.BOOK);
    }

    @Override
    public String categoryId() {
        return ID;
    }
}
