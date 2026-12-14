// SPDX-FileCopyrightText: 2024 klikli-dev
//
// SPDX-License-Identifier: MIT

package com.klikli_dev.modonomicon.api.datagen;

import com.klikli_dev.modonomicon.api.datagen.research.ResearchCache;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.PackGatherer;

import java.util.List;

public class NeoBookProvider {
    /**
     * Creates a factory for a BookProvider wired to the given caches.
     *
     * @param event           the gather data event
     * @param langCache       the language provider cache
     * @param researchCache   the research cache
     * @param subProviders    the sub providers to generate books from
     * @return the factory to register on the gather data event via {@code event.addProvider(...)}
     */
    public static PackGatherer.FactoryWithRegistries<BookProvider> of(GatherDataEvent event, LanguageProviderCache langCache, ResearchCache researchCache, BookSubProvider... subProviders) {
        return (output, registries) -> new BookProvider(output, registries,
                event.getModContainer().getModId(), List.of(subProviders), langCache, researchCache);
    }
}
