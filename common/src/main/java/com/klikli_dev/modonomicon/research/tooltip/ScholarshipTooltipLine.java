/*
 * SPDX-FileCopyrightText: 2026 klikli-dev
 *
 * SPDX-License-Identifier: MIT
 */

package com.klikli_dev.modonomicon.research.tooltip;

import com.klikli_dev.modonomicon.registry.ScholarshipTooltipLineTypeRegistry;

/**
 * One line of a {@link ScholarshipTooltip}, e.g. the title, the status or the costs of a requirement.
 * The lines are registered as types, see {@link ScholarshipTooltipLineTypeRegistry}, and presented on the client
 * by the presenter registered for their type.
 */
public interface ScholarshipTooltipLine {

    ScholarshipTooltipLineType<?> type();
}
