/*
 * SPDX-FileCopyrightText: 2026 klikli-dev
 *
 * SPDX-License-Identifier: MIT
 */

package com.klikli_dev.modonomicon.research.tooltip;

import com.mojang.serialization.MapCodec;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.Identifier;

/**
 * Registered type of a {@link ScholarshipTooltipLine}, holding the codecs for its parameters.
 *
 * @param id unique identifier of the line type, e.g. {@code modonomicon:status}
 * @param codec codec for the line parameters, the {@code type} field is handled by the dispatch
 * @param streamCodec network codec for the line
 */
public record ScholarshipTooltipLineType<T extends ScholarshipTooltipLine>(
        Identifier id,
        MapCodec<T> codec,
        StreamCodec<RegistryFriendlyByteBuf, T> streamCodec
) {
}
