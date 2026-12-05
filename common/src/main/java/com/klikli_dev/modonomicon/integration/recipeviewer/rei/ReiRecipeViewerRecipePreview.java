// SPDX-FileCopyrightText: 2026 klikli-dev
//
// SPDX-License-Identifier: MIT

package com.klikli_dev.modonomicon.integration.recipeviewer.rei;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.klikli_dev.modonomicon.integration.recipeviewer.RecipeViewerRecipePreview;
import me.shedaniel.math.Point;
import me.shedaniel.math.Rectangle;
import me.shedaniel.rei.api.client.REIRuntime;
import me.shedaniel.rei.api.client.gui.compat.GuiGraphics;
import me.shedaniel.rei.api.client.gui.widgets.Panel;
import me.shedaniel.rei.api.client.gui.widgets.Slot;
import me.shedaniel.rei.api.client.gui.widgets.Tooltip;
import me.shedaniel.rei.api.client.gui.widgets.TooltipContext;
import me.shedaniel.rei.api.client.gui.widgets.Widget;
import me.shedaniel.rei.api.client.gui.widgets.Widgets;
import me.shedaniel.rei.api.client.registry.display.DisplayCategory;
import me.shedaniel.rei.api.client.view.ViewSearchBuilder;
import me.shedaniel.rei.api.common.display.Display;
import me.shedaniel.rei.api.common.entry.EntryStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;

/**
 * A {@link RecipeViewerRecipePreview} backed by the widgets REI sets up for a {@link Display}.
 * <p>
 * REI has no public "drawable layout" abstraction, displays are rendered by the widgets returned from
 * {@link DisplayCategory#setupDisplay(Display, Rectangle)}. This mirrors how REI itself renders display previews,
 * see {@code me.shedaniel.rei.impl.client.gui.widget.DisplayTooltipComponent}.
 */
public class ReiRecipeViewerRecipePreview implements RecipeViewerRecipePreview {

    /**
     * The widgets of the display, without the recipe base if the page did not request a background.
     */
    private final List<Widget> widgets;
    private final Widget root;
    private final int width;
    private final int height;

    public ReiRecipeViewerRecipePreview(Display display, DisplayCategory<Display> category, List<Widget> widgets, boolean background) {
        this.widgets = hideRecipeBase(widgets, background);
        this.root = Widgets.concat(this.widgets);
        this.width = category.getDisplayWidth(display);
        this.height = category.getDisplayHeight();
    }

    /**
     * Removes the recipe base (background and border) from the widget list unless the page asked for it.
     * <p>
     * Categories conventionally start their widget list with a {@code Widgets.createRecipeBase(bounds)} panel, see
     * {@link DisplayCategory#setupDisplay(Display, Rectangle)}.
     */
    private static List<Widget> hideRecipeBase(List<Widget> widgets, boolean background) {
        if (background || widgets.isEmpty() || !(widgets.getFirst() instanceof Panel)) {
            return widgets;
        }
        return new ArrayList<>(widgets.subList(1, widgets.size()));
    }

    @Override
    public int getWidth() {
        return this.width;
    }

    @Override
    public int getHeight() {
        return this.height;
    }

    @Override
    public void render(GuiGraphicsExtractor guiGraphics, int x, int y, int mouseX, int mouseY, float scale) {
        var graphics = GuiGraphics.of(guiGraphics);
        //REI's compatibility graphics starts with its own pose stack, so inherit the transform of the page first
        graphics.pose().set(guiGraphics.pose());
        var pose = graphics.pose();
        pose.pushMatrix();
        try {
            pose.translate(x, y);
            if (scale != 1.0f) {
                pose.scale(scale, scale);
            }

            //the widgets live in an unscaled local frame, so convert the mouse into that frame
            this.root.render(graphics, toLocal(mouseX - x, scale), toLocal(mouseY - y, scale), 0.0f);

            //the widgets queue tooltips while rendering, but the book draws item stack tooltips itself and other
            //ingredients through renderOverlays, so drop the queued ones to avoid duplicate tooltips
            REIRuntime.getInstance().clearTooltips();
        } finally {
            pose.popMatrix();
        }
    }

    @Override
    public void tick() {
        //REI widgets animate based on the global game time, so there is no per-preview state to advance
    }

    @Override
    public ItemStack getItemStackUnderMouse(int x, int y, int mouseX, int mouseY, float scale) {
        var slot = this.findSlotUnderMouse(toLocal(mouseX - x, scale), toLocal(mouseY - y, scale));
        if (slot == null) {
            return ItemStack.EMPTY;
        }

        return getItemStack(slot.getCurrentEntry());
    }

    @Override
    public boolean handleIngredientClick(int x, int y, int mouseX, int mouseY, float scale, boolean uses) {
        var slot = this.findSlotUnderMouse(toLocal(mouseX - x, scale), toLocal(mouseY - y, scale));
        if (slot == null) {
            return false;
        }

        var entry = slot.getCurrentEntry();
        if (entry == null || entry.isEmpty()) {
            return false;
        }

        //item stacks are handled by the book itself (tooltip + click-to-lookup), so only take over other ingredients
        if (!getItemStack(entry).isEmpty()) {
            return false;
        }

        var builder = ViewSearchBuilder.builder();
        if (uses) {
            builder.addUsagesFor(entry);
        } else {
            builder.addRecipesFor(entry);
        }
        return ReiRecipeViewerPlugin.openView(builder);
    }

    @Override
    public void renderOverlays(GuiGraphicsExtractor guiGraphics, int x, int y, int mouseX, int mouseY, float scale, int screenMouseX, int screenMouseY) {
        int localMouseX = toLocal(mouseX - x, scale);
        int localMouseY = toLocal(mouseY - y, scale);

        var slot = this.findSlotUnderMouse(localMouseX, localMouseY);
        if (slot == null) {
            return;
        }

        var entry = slot.getCurrentEntry();
        if (entry == null || entry.isEmpty() || !getItemStack(entry).isEmpty()) {
            //item stack tooltips are handled by the book itself, so skip those to avoid a duplicate tooltip
            return;
        }

        var tooltip = slot.getCurrentTooltip(TooltipContext.of(
                new Point(localMouseX, localMouseY),
                Item.TooltipContext.of(Minecraft.getInstance().level)));
        if (tooltip == null) {
            return;
        }

        List<Component> lines = getTooltipLines(tooltip);
        if (lines.isEmpty()) {
            return;
        }

        guiGraphics.setTooltipForNextFrame(Minecraft.getInstance().font, lines, Optional.empty(), screenMouseX, screenMouseY);
    }

    /**
     * @return the plain text lines of the tooltip, tooltip components are not supported here
     */
    private static List<Component> getTooltipLines(Tooltip tooltip) {
        var lines = new ArrayList<Component>();
        for (var entry : tooltip.entries()) {
            if (entry.isText()) {
                lines.add(entry.getAsText());
            }
        }
        return lines;
    }

    /**
     * @return the item stack held by the entry, or {@link ItemStack#EMPTY} if the entry is not an item stack
     */
    private static ItemStack getItemStack(@Nullable EntryStack<?> entry) {
        if (entry == null || entry.isEmpty() || entry.getValueType() != ItemStack.class) {
            return ItemStack.EMPTY;
        }
        return entry.castValue();
    }

    @Nullable
    private Slot findSlotUnderMouse(int mouseX, int mouseY) {
        //later widgets are rendered on top, so they also win the hit test
        for (int i = this.widgets.size() - 1; i >= 0; i--) {
            var slot = findSlotUnderMouse(this.widgets.get(i), mouseX, mouseY);
            if (slot != null) {
                return slot;
            }
        }
        return null;
    }

    @Nullable
    private static Slot findSlotUnderMouse(Widget widget, int mouseX, int mouseY) {
        if (widget instanceof Slot slot && slot.containsMouse(mouseX, mouseY)) {
            return slot;
        }

        //slots are often wrapped, e.g. in a tooltip or padding widget, so walk the whole widget tree
        for (GuiEventListener child : widget.children()) {
            if (child instanceof Widget childWidget) {
                var slot = findSlotUnderMouse(childWidget, mouseX, mouseY);
                if (slot != null) {
                    return slot;
                }
            }
        }

        return null;
    }

    private static int toLocal(int pageRelative, float scale) {
        return Math.round(pageRelative / scale);
    }
}
