/*
 * SPDX-FileCopyrightText: 2026 klikli-dev
 *
 * SPDX-License-Identifier: MIT
 */

package com.klikli_dev.modonomicon.client.gui.book.entry.scholarship;

import com.klikli_dev.modonomicon.research.tooltip.ScholarshipTooltip;
import com.klikli_dev.modonomicon.research.tooltip.ScholarshipTooltipLine;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Presenters of scholarship tooltip line types, keyed by line type id. Line types without a presenter show nothing.
 */
public final class ScholarshipTooltipPresenterRegistry {

    private static final Map<Identifier, ScholarshipTooltipPresenter> PRESENTERS = new ConcurrentHashMap<>();

    private ScholarshipTooltipPresenterRegistry() {
    }

    /**
     * Registers the presenters of the built-in line types. Call from client setup.
     */
    public static void registerDefaults() {
        DefaultScholarshipTooltipPresenters.register();
    }

    /**
     * Registers the presenter for a line type. Replaces any presenter previously registered for the id.
     */
    public static void register(Identifier lineTypeId, ScholarshipTooltipPresenter presenter) {
        PRESENTERS.put(lineTypeId, presenter);
    }

    /**
     * Presents the lines of a layout in their order. Lines without a presenter are skipped.
     */
    public static List<Component> present(ScholarshipTooltip layout, ScholarshipTooltipContext context) {
        var lines = new ArrayList<Component>();
        for (ScholarshipTooltipLine line : layout.lines()) {
            var presenter = PRESENTERS.get(line.type().id());
            if (presenter != null) {
                presenter.present(line, context, lines);
            }
        }
        return lines;
    }
}
