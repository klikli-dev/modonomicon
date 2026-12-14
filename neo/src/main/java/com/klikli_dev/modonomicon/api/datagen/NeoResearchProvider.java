/*
 * SPDX-FileCopyrightText: 2026 klikli-dev
 *
 * SPDX-License-Identifier: MIT
 */

package com.klikli_dev.modonomicon.api.datagen;

import com.klikli_dev.modonomicon.api.datagen.research.ResearchCache;
import com.klikli_dev.modonomicon.api.datagen.research.ResearchProvider;
import com.klikli_dev.modonomicon.api.datagen.research.ResearchSubProvider;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.PackGatherer;

import java.util.List;

/**
 * NeoForge registration helper for the research datagen provider.
 */
public class NeoResearchProvider {
    /**
     * Creates a factory for a {@link ResearchProvider} wired to the given research cache and language cache.
     *
     * @param event           the gather data event
     * @param langCache       the language cache
     * @param researchCache   the research cache
     * @param subProviders    the research sub providers
     * @return the factory to register on the gather data event via {@code event.addProvider(...)}
     */
    public static PackGatherer.FactoryWithRegistries<ResearchProvider> of(GatherDataEvent event, LanguageProviderCache langCache,
            ResearchCache researchCache, ResearchSubProvider... subProviders) {
        return (output, registries) -> new ResearchProvider(output, registries,
                event.getModContainer().getModId(), List.of(subProviders), researchCache, langCache);
    }
}
