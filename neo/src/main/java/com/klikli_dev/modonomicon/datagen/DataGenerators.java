/*
 * SPDX-FileCopyrightText: 2022 klikli-dev
 *
 * SPDX-License-Identifier: MIT
 */

package com.klikli_dev.modonomicon.datagen;

import com.klikli_dev.modonomicon.Modonomicon;
import com.klikli_dev.modonomicon.api.datagen.LanguageProviderCache;
import com.klikli_dev.modonomicon.api.datagen.NeoBookProvider;
import com.klikli_dev.modonomicon.api.datagen.NeoResearchProvider;
import com.klikli_dev.modonomicon.api.datagen.research.ResearchCache;
import com.klikli_dev.modonomicon.datagen.book.DemoBook;
import com.klikli_dev.modonomicon.datagen.book.DemoIndexBook;
import com.klikli_dev.modonomicon.datagen.book.DemoLeaflet;
import com.klikli_dev.modonomicon.datagen.research.DemoResearch;
import net.neoforged.neoforge.data.event.GatherDataEvent;

public class DataGenerators {

    public static void gatherData(GatherDataEvent.Client event) {
        var langCache = new LanguageProviderCache("en_us");
        var researchCache = new ResearchCache();

        event.addProvider(NeoBookProvider.of(event, langCache, researchCache,
                new DemoBook(),
                new DemoIndexBook(),
                new DemoLeaflet()
        ));
        // a NeoResearchProvider is required, even if no explicit research is generated.
        // E.g. if entryViewedOnce() conditions are used.
        // the book provider queues generated research into researchCache, and the research provider writes those generated nodes/hooks/facts.
        event.addProvider(NeoResearchProvider.of(event, langCache, researchCache, new DemoResearch(Modonomicon.MOD_ID)));
        event.addProvider(output -> new EnUsProvider(output, langCache));
        event.addProvider(output -> new DemoMultiblockProvider(output, Modonomicon.MOD_ID));
        event.addProvider(ModonomiconModelProvider::new);

        event.addProvider(BlockTagsProvider::new);
        event.addProvider(ItemTagsProvider::new);
    }
}
