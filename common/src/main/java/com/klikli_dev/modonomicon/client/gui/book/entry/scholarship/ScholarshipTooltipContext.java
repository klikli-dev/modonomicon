/*
 * SPDX-FileCopyrightText: 2026 klikli-dev
 *
 * SPDX-License-Identifier: MIT
 */

package com.klikli_dev.modonomicon.client.gui.book.entry.scholarship;

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import org.jetbrains.annotations.Nullable;

/**
 * What the presenters of tooltip lines know about a requirement and the block it is shown in.
 *
 * @param row        the requirement the tooltip is shown for
 * @param player     the local player, null if there is none
 * @param blockTitle the title of the block the requirement belongs to, e.g. "Next: Stage" or "Complete"
 * @param stageTitle the title of the stage the requirement belongs to, without the "Next" prefix, null if the block is not part of a staged research
 * @param nextStage  true if the block shows the next stage of the research
 */
public record ScholarshipTooltipContext(ScholarshipRow row, @Nullable Player player, Component blockTitle, @Nullable Component stageTitle, boolean nextStage) {
}
