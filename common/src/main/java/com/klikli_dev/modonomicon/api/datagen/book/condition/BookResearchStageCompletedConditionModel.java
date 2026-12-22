/*
 * SPDX-FileCopyrightText: 2026 klikli-dev
 *
 * SPDX-License-Identifier: MIT
 */

package com.klikli_dev.modonomicon.api.datagen.book.condition;

import com.klikli_dev.modonomicon.api.ModonomiconConstants.I18n.Research;
import com.klikli_dev.modonomicon.api.datagen.GeneratedResearchPaths;
import com.klikli_dev.modonomicon.book.conditions.BookCondition;
import com.klikli_dev.modonomicon.book.conditions.BookResearchStageCompletedCondition;
import net.minecraft.core.HolderLookup;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

public class BookResearchStageCompletedConditionModel extends BookConditionModel<BookResearchStageCompletedConditionModel> {
    protected Identifier nodeId;
    protected Identifier stageId;

    protected BookResearchStageCompletedConditionModel() {
        super(BookResearchStageCompletedCondition.ID);
    }

    public static BookResearchStageCompletedConditionModel create() {
        return new BookResearchStageCompletedConditionModel();
    }

    /**
     * Creates a condition that checks whether the given stage of the generated research of an entry is completed.
     * The node and stage ids are the ones the research of the entry is generated with, see {@link GeneratedResearchPaths}.
     * Does not need a book context, so it can be used from category providers as well.
     *
     * @param modId     the mod id the book's research is generated in.
     * @param bookId    the book id, i.e. the book path of the generated research.
     * @param entryId   the full id of the entry, e.g. {@code modid:category/entry}.
     * @param stageName the stage id, e.g. {@code slab}.
     */
    public static BookResearchStageCompletedConditionModel forEntryStage(String modId, String bookId, Identifier entryId, String stageName) {
        var nodeId = Identifier.fromNamespaceAndPath(modId, GeneratedResearchPaths.entryResearchNode(bookId, entryId));
        var stageId = Identifier.fromNamespaceAndPath(modId, GeneratedResearchPaths.entryResearchStage(bookId, entryId, stageName));
        return BookResearchStageCompletedConditionModel.create().withNode(nodeId).withStage(stageId);
    }

    @Override
    public BookCondition toBookCondition(HolderLookup.Provider provider) {
        return new BookResearchStageCompletedCondition(this.tooltipComponent(), this.nodeId, this.stageId);
    }

    public BookResearchStageCompletedConditionModel withNode(Identifier nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public BookResearchStageCompletedConditionModel withStage(Identifier stageId) {
        this.stageId = stageId;
        return this;
    }

    /**
     * Sets the tooltip to reference the stage's description id translation key.
     * <p>
     * This generates translation keys following the pattern
     * {@code block.<namespace>.<path>.description} for both the node and stage.
     * Ensure matching translations exist, otherwise the raw keys will be displayed.
     */
    public BookResearchStageCompletedConditionModel withStageName() {
        this.tooltip = Component.translatable(Research.stageKey(this.stageId));
        return this;
    }
}
