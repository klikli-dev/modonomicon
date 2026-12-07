/*
 * SPDX-FileCopyrightText: 2026 klikli-dev
 *
 * SPDX-License-Identifier: MIT
 */

package com.klikli_dev.modonomicon.client.gui.book.entry.scholarship;

import com.klikli_dev.modonomicon.research.tooltip.ScholarshipTooltipLine;
import net.minecraft.network.chat.Component;

import java.util.List;

/**
 * Presents one line of a scholarship tooltip layout. Registered per line type, see {@link ScholarshipTooltipPresenterRegistry}.
 */
@FunctionalInterface
public interface ScholarshipTooltipPresenter {

    /**
     * Adds the components of the line to out. Adds nothing if the line has nothing to show for the context.
     */
    void present(ScholarshipTooltipLine line, ScholarshipTooltipContext context, List<Component> out);
}
