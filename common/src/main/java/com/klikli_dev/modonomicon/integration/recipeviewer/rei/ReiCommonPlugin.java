// SPDX-FileCopyrightText: 2026 klikli-dev
//
// SPDX-License-Identifier: MIT

package com.klikli_dev.modonomicon.integration.recipeviewer.rei;

import com.klikli_dev.modonomicon.registry.ItemRegistry;
import me.shedaniel.rei.api.common.entry.comparison.ItemComparatorRegistry;
import me.shedaniel.rei.api.common.plugins.REICommonPlugin;

/**
 * The loader independent entrypoint of the REI integration.
 * <p>
 * This mirrors the subtype registration of the JEI plugin: the modonomicon item stores its book id in a data
 * component, so without registering that component REI would treat all books as the same ingredient.
 */
public class ReiCommonPlugin implements REICommonPlugin {

    @Override
    public void registerItemComparators(ItemComparatorRegistry registry) {
        registry.registerComponents(ItemRegistry.MODONOMICON.get());
    }
}
