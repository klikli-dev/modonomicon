/*
 * SPDX-FileCopyrightText: 2026 klikli-dev
 *
 * SPDX-License-Identifier: MIT
 */

package com.klikli_dev.modonomicon.research.tooltip;

import com.klikli_dev.modonomicon.registry.ScholarshipTooltipLineTypeRegistry;
import com.klikli_dev.modonomicon.research.tooltip.ScholarshipTooltipLines.ActionEffectsLine;
import com.klikli_dev.modonomicon.research.tooltip.ScholarshipTooltipLines.CostsLine;
import com.klikli_dev.modonomicon.research.tooltip.ScholarshipTooltipLines.GrantHintLine;
import com.klikli_dev.modonomicon.research.tooltip.ScholarshipTooltipLines.TitleLine;
import com.mojang.serialization.Codec;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Optional;

/**
 * The layout of the tooltip of a scholarship requirement: the lines in the order they are shown.
 * Lines whose condition is not met are left out, see the documentation of each {@link ScholarshipTooltipLine} type.
 * <p>
 * The layout of a requirement is resolved in this order: the override of its research display, then the layout of the book,
 * then {@link #DEFAULT}.
 * <p>
 * JSON shape: a list of lines, e.g. {@code [{"type": "modonomicon:title"}, {"type": "modonomicon:costs"}]}.
 *
 * @param lines the lines, in display order
 */
public record ScholarshipTooltip(List<ScholarshipTooltipLine> lines) {

    /**
     * The layout used if neither the research display nor the book define one: title, action effects, costs and grant hint.
     */
    public static final ScholarshipTooltip DEFAULT = new ScholarshipTooltip(List.of(
            new TitleLine(),
            new ActionEffectsLine(),
            new CostsLine(Optional.empty()),
            new GrantHintLine(Optional.empty())
    ));

    public ScholarshipTooltip {
        lines = List.copyOf(lines);
    }

    /**
     * Picks the layout to show: the override of the research display if set, otherwise the layout of the book if set,
     * otherwise {@link #DEFAULT}.
     */
    public static ScholarshipTooltip resolve(@Nullable ScholarshipTooltip displayOverride, @Nullable ScholarshipTooltip bookLayout) {
        if (displayOverride != null) {
            return displayOverride;
        }
        return bookLayout != null ? bookLayout : DEFAULT;
    }

    public static final Codec<ScholarshipTooltip> CODEC = ScholarshipTooltipLineTypeRegistry.CODEC.listOf()
            .xmap(ScholarshipTooltip::new, ScholarshipTooltip::lines);

    public static final StreamCodec<RegistryFriendlyByteBuf, ScholarshipTooltip> STREAM_CODEC =
            ScholarshipTooltipLineTypeRegistry.STREAM_CODEC.apply(ByteBufCodecs.list())
                    .map(ScholarshipTooltip::new, ScholarshipTooltip::lines);
}
