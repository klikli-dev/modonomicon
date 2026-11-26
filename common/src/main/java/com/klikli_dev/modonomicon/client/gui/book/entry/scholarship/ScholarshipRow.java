/*
 * SPDX-FileCopyrightText: 2026 klikli-dev
 *
 * SPDX-License-Identifier: MIT
 */

package com.klikli_dev.modonomicon.client.gui.book.entry.scholarship;

import com.klikli_dev.modonomicon.research.data.ResearchGroupDefinition;
import com.klikli_dev.modonomicon.research.tooltip.ScholarshipTooltip;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.Nullable;

import java.util.List;

/**
 * A single requirement as presented in the requirements block of an entry.
 * <p>
 * The tooltip of the row is built from its tooltip layout, see {@link ScholarshipTooltip} and {@link ScholarshipTooltipPresenterRegistry}.
 *
 * @param group the requirement group the row is grouped into
 * @param icons    icons to show, cycled every second if there is more than one
 * @param title    the title of the requirement
 * @param details  additional lines describing the requirement, e.g. its description
 * @param met      whether the requirement is currently met
 * @param progress optional progress, shown as count on the icon and in the tooltip, e.g. 3/5
 * @param missing  optional line stating what is still missing, defaults to a generic line
 * @param action   optional action the click on the row asks for, see {@link ScholarshipRowAction}
 * @param factId   the research fact the row is a requirement for, or null if the row is not a fact. Used to grant the fact to players with game master permission
 * @param tooltip  optional tooltip layout of this row, overrides the layout of the book, null if the row uses the book layout
 */
public record ScholarshipRow(
        ResearchGroupDefinition group,
        List<ScholarshipIcon> icons,
        Component title,
        List<Component> details,
        boolean met,
        @Nullable Progress progress,
        @Nullable Component missing,
        @Nullable ScholarshipRowAction action,
        @Nullable Identifier factId,
        @Nullable ScholarshipTooltip tooltip
) {

    /**
     * Progress of a requirement, the current value is already clamped to the target.
     */
    public record Progress(int current, int target) {
    }

    public static ScholarshipRow of(List<ScholarshipIcon> icons, Component title) {
        return new ScholarshipRow(null, icons, title, List.of(), false, null, null, null, null, null);
    }

    public ScholarshipRow withGroup(ResearchGroupDefinition group) {
        return new ScholarshipRow(group, this.icons, this.title, this.details, this.met, this.progress, this.missing, this.action, this.factId, this.tooltip);
    }

    public ScholarshipRow withIcons(List<ScholarshipIcon> icons) {
        return new ScholarshipRow(this.group, icons, this.title, this.details, this.met, this.progress, this.missing, this.action, this.factId, this.tooltip);
    }

    public ScholarshipRow withTitle(Component title) {
        return new ScholarshipRow(this.group, this.icons, title, this.details, this.met, this.progress, this.missing, this.action, this.factId, this.tooltip);
    }

    public ScholarshipRow withDetails(List<Component> details) {
        return new ScholarshipRow(this.group, this.icons, this.title, details, this.met, this.progress, this.missing, this.action, this.factId, this.tooltip);
    }

    public ScholarshipRow withMet(boolean met) {
        return new ScholarshipRow(this.group, this.icons, this.title, this.details, met, this.progress, this.missing, this.action, this.factId, this.tooltip);
    }

    public ScholarshipRow withProgress(@Nullable Progress progress) {
        return new ScholarshipRow(this.group, this.icons, this.title, this.details, this.met, progress, this.missing, this.action, this.factId, this.tooltip);
    }

    public ScholarshipRow withMissing(@Nullable Component missing) {
        return new ScholarshipRow(this.group, this.icons, this.title, this.details, this.met, this.progress, missing, this.action, this.factId, this.tooltip);
    }

    public ScholarshipRow withAction(@Nullable ScholarshipRowAction action) {
        return new ScholarshipRow(this.group, this.icons, this.title, this.details, this.met, this.progress, this.missing, action, this.factId, this.tooltip);
    }

    public ScholarshipRow withTooltip(@Nullable ScholarshipTooltip tooltip) {
        return new ScholarshipRow(this.group, this.icons, this.title, this.details, this.met, this.progress, this.missing, this.action, this.factId, tooltip);
    }
}
