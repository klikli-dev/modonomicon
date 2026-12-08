/*
 * SPDX-FileCopyrightText: 2026 klikli-dev
 *
 * SPDX-License-Identifier: MIT
 */

package com.klikli_dev.modonomicon.command;

import com.klikli_dev.modonomicon.data.BookDataManager;
import com.klikli_dev.modonomicon.research.data.ResearchDataManager;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.suggestions.SuggestionContext;
import net.minecraft.commands.suggestions.SuggestionProviders;

public class ResearchSuggestions {

    public static final SuggestionProvider<CommandSourceStack> SUGGEST_BOOK = SuggestionProviders.serverOnly((server, context, builder) -> {
        var books = BookDataManager.get().getBooks().keySet();
        return SuggestionContext.suggestResource(books, builder);
    });

    public static final SuggestionProvider<CommandSourceStack> SUGGEST_FACT = SuggestionProviders.serverOnly((server, context, builder) -> {
        var facts = ResearchDataManager.get().data().factIds();
        return SuggestionContext.suggestResource(facts, builder);
    });

    public static final SuggestionProvider<CommandSourceStack> SUGGEST_NODE = SuggestionProviders.serverOnly((server, context, builder) -> {
        var nodes = ResearchDataManager.get().data().nodeIds();
        return SuggestionContext.suggestResource(nodes, builder);
    });

    public static final SuggestionProvider<CommandSourceStack> SUGGEST_VALUE = SuggestionProviders.serverOnly((server, context, builder) -> {
        var values = ResearchDataManager.get().data().valueIds();
        return SuggestionContext.suggestResource(values, builder);
    });

    public static final SuggestionProvider<CommandSourceStack> SUGGEST_GRAPH = SuggestionProviders.serverOnly((server, context, builder) -> {
        var graphs = ResearchDataManager.get().data().graphIds();
        return SuggestionContext.suggestResource(graphs, builder);
    });
}
