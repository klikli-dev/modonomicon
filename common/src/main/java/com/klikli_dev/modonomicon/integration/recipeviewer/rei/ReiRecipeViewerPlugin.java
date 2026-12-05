// SPDX-FileCopyrightText: 2026 klikli-dev
//
// SPDX-License-Identifier: MIT

package com.klikli_dev.modonomicon.integration.recipeviewer.rei;

import java.util.List;

import com.klikli_dev.modonomicon.Modonomicon;
import com.klikli_dev.modonomicon.integration.recipeviewer.ItemRVIngredient;
import com.klikli_dev.modonomicon.integration.recipeviewer.RVIngredient;
import com.klikli_dev.modonomicon.integration.recipeviewer.RecipeLookupResult;
import com.klikli_dev.modonomicon.integration.recipeviewer.RecipeViewerPlugin;
import com.klikli_dev.modonomicon.integration.recipeviewer.RecipeViewerRecipe;
import com.klikli_dev.modonomicon.integration.recipeviewer.RecipeViewerRecipePreview;
import com.klikli_dev.modonomicon.integration.recipeviewer.RecipeViewerRegistry;
import com.klikli_dev.modonomicon.platform.ClientServices;
import me.shedaniel.math.Rectangle;
import me.shedaniel.rei.api.client.gui.widgets.Widget;
import me.shedaniel.rei.api.client.plugins.REIClientPlugin;
import me.shedaniel.rei.api.client.registry.category.CategoryRegistry;
import me.shedaniel.rei.api.client.registry.display.DisplayCategory;
import me.shedaniel.rei.api.client.registry.display.DisplayRegistry;
import me.shedaniel.rei.api.client.view.ViewSearchBuilder;
import me.shedaniel.rei.api.common.category.CategoryIdentifier;
import me.shedaniel.rei.api.common.display.Display;
import me.shedaniel.rei.api.common.entry.EntryIngredient;
import me.shedaniel.rei.api.common.plugins.PluginManager;
import me.shedaniel.rei.api.common.registry.ReloadStage;
import me.shedaniel.rei.api.common.util.EntryStacks;
import me.shedaniel.rei.impl.client.REIRuntimeImpl;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;

/**
 * A {@link RecipeViewerPlugin} backed by Roughly Enough Items.
 * <p>
 * REI discovers its client plugins through a loader specific mechanism (the {@code rei_client} entrypoint on Fabric
 * and the {@code me.shedaniel.rei.forge.REIPluginClient} annotation on NeoForge), so this class itself carries no
 * annotation and is never instantiated by REI directly on NeoForge. Instead, each loader registers a subclass or
 * entrypoint that points here, while {@link RecipeViewerRegistry} creates its own instance reflectively. All REI
 * state is therefore kept static.
 */
public class ReiRecipeViewerPlugin implements REIClientPlugin, RecipeViewerPlugin {

    public static final String MOD_ID = "roughlyenoughitems";

    /**
     * Lower than the JEI score, so that when both viewers are installed JEI still wins and REI is the fallback.
     */
    private static final float SCORE = 0.8f;

    private static boolean available;

    @Override
    public void preStage(PluginManager<REIClientPlugin> manager, ReloadStage stage) {
        if (stage == ReloadStage.START) {
            available = false;
        }
    }

    @Override
    public void postStage(PluginManager<REIClientPlugin> manager, ReloadStage stage) {
        if (stage == ReloadStage.END) {
            available = true;
        }
    }

    @Override
    public boolean isAvailable() {
        return available;
    }

    @Override
    public RecipeLookupResult lookup(ItemStack stack, boolean uses) {
        if (!this.isAvailable() || stack.isEmpty()) {
            return RecipeLookupResult.FAIL;
        }

        boolean found;
        try {
            found = this.createSearchBuilder(stack, uses)
                    .streamDisplays()
                    .findAny()
                    .isPresent();
        } catch (RuntimeException | LinkageError e) {
            Modonomicon.LOG.warn("Failed to look up REI {} for {}.", uses ? "usages" : "recipes", stack.getItem(), e);
            return RecipeLookupResult.FAIL;
        }

        //only offer the lookup if there actually is a recipe/usage for this stack
        if (!found) {
            return RecipeLookupResult.FAIL;
        }

        return new RecipeLookupResult(MOD_ID, SCORE, screen -> openView(this.createSearchBuilder(stack, uses)));
    }

    /**
     * Opens the given view, making sure that closing it returns to the screen it was opened from.
     * <p>
     * REI restores the screen it tracked as its previous screen, which is only updated while a screen is initialized
     * with {@code Minecraft#setScreen}. Modonomicon's book screens are layered, and the layers above the bottom one
     * are pushed without going through {@code Minecraft#setScreen}, so REI may end up tracking a screen underneath
     * the book. Pointing REI at the current screen keeps the whole book, including its open page, intact.
     *
     * @return true if the view was opened
     */
    public static boolean openView(ViewSearchBuilder builder) {
        var screen = ClientServices.GUI.getCurrentScreen();
        if (screen != null) {
            //internal, but REI exposes no public way to tell it where to return to
            REIRuntimeImpl.getInstance().setPreviousScreen(screen);
        }
        return builder.open();
    }

    @Override
    public float previewPriority() {
        return SCORE;
    }

    @Nullable
    @Override
    public RecipeViewerRecipePreview createRecipePreview(RecipeViewerRecipe recipe) {
        if (!this.isAvailable()) {
            return null;
        }

        try {
            var display = this.findDisplay(recipe);
            if (display == null) {
                return null;
            }

            var configuration = findCategoryConfiguration(display);
            if (configuration == null) {
                return null;
            }

            DisplayCategory<Display> category = configuration.getCategory();
            var bounds = new Rectangle(0, 0, category.getDisplayWidth(display), category.getDisplayHeight());
            List<Widget> widgets = configuration.getView(display).setupDisplay(display, bounds);
            if (widgets.isEmpty()) {
                return null;
            }

            return new ReiRecipeViewerRecipePreview(display, category, widgets, recipe.background());
        } catch (RuntimeException | LinkageError e) {
            Modonomicon.LOG.warn("Failed to create an REI recipe preview for {}.", recipe.recipeId(), e);
            return null;
        }
    }

    /**
     * Builds a view search for the given stack.
     */
    private ViewSearchBuilder createSearchBuilder(ItemStack stack, boolean uses) {
        var builder = ViewSearchBuilder.builder();
        var entry = EntryStacks.of(stack);
        if (uses) {
            builder.addUsagesFor(entry);
        } else {
            builder.addRecipesFor(entry);
        }
        return builder;
    }

    /**
     * Finds the display that represents the given recipe.
     * <p>
     * The recipe id is the fastest and most precise identifier, so it is tried first. Not every display carries a
     * location (e.g. client side displays), so as a fallback the ingredient conditions are matched against every
     * display, which also covers recipes that are not registered under the id the page references.
     */
    @Nullable
    private Display findDisplay(RecipeViewerRecipe recipe) {
        var displays = DisplayRegistry.getInstance().getAll().values();

        if (recipe.recipeId() != null) {
            for (var categoryDisplays : displays) {
                for (var display : categoryDisplays) {
                    if (display.getDisplayLocation().filter(recipe.recipeId()::equals).isPresent()) {
                        return display;
                    }
                }
            }
        }

        if (!recipe.hasQuery()) {
            return null;
        }

        for (var categoryDisplays : displays) {
            for (var display : categoryDisplays) {
                if (matches(display, recipe)) {
                    return display;
                }
            }
        }

        return null;
    }

    /**
     * @return true if the display satisfies every ingredient condition of the recipe
     */
    private static boolean matches(Display display, RecipeViewerRecipe recipe) {
        return matchesAll(display.getInputEntries(), recipe.input())
                && matchesAll(display.getOutputEntries(), recipe.output())
                && matchesAll(getWorkstations(display), recipe.workstation());
    }

    /**
     * @return the workstation ingredients registered for the category of the given display
     */
    private static List<EntryIngredient> getWorkstations(Display display) {
        var configuration = findCategoryConfiguration(display);
        return configuration != null ? configuration.getWorkstations() : List.of();
    }

    private static boolean matchesAll(List<EntryIngredient> ingredients, List<RVIngredient> conditions) {
        for (var condition : conditions) {
            //other ingredient types have no REI equivalent, so they cannot be used to narrow down the search
            if (!(condition instanceof ItemRVIngredient item)) {
                continue;
            }

            if (!contains(ingredients, item.toItemStack())) {
                return false;
            }
        }
        return true;
    }

    private static boolean contains(List<EntryIngredient> ingredients, ItemStack stack) {
        var wanted = EntryStacks.of(stack);
        for (var ingredient : ingredients) {
            for (var candidate : ingredient) {
                if (!candidate.isEmpty() && EntryStacks.equalsFuzzy(candidate, wanted)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Nullable
    @SuppressWarnings("unchecked")
    private static CategoryRegistry.CategoryConfiguration<Display> findCategoryConfiguration(Display display) {
        var category = (CategoryIdentifier<Display>) (CategoryIdentifier<?>) display.getCategoryIdentifier();
        return CategoryRegistry.getInstance().tryGet(category).orElse(null);
    }
}
