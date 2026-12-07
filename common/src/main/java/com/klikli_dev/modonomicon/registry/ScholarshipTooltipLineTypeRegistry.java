/*
 * SPDX-FileCopyrightText: 2026 klikli-dev
 *
 * SPDX-License-Identifier: MIT
 */

package com.klikli_dev.modonomicon.registry;

import com.klikli_dev.modonomicon.Modonomicon;
import com.klikli_dev.modonomicon.data.DispatchCodecRegistry;
import com.klikli_dev.modonomicon.research.tooltip.ScholarshipTooltipLine;
import com.klikli_dev.modonomicon.research.tooltip.ScholarshipTooltipLineType;
import com.klikli_dev.modonomicon.research.tooltip.ScholarshipTooltipLines.ActionEffectsLine;
import com.klikli_dev.modonomicon.research.tooltip.ScholarshipTooltipLines.ActionPerformLine;
import com.klikli_dev.modonomicon.research.tooltip.ScholarshipTooltipLines.CostsLine;
import com.klikli_dev.modonomicon.research.tooltip.ScholarshipTooltipLines.DescriptionLine;
import com.klikli_dev.modonomicon.research.tooltip.ScholarshipTooltipLines.GrantHintLine;
import com.klikli_dev.modonomicon.research.tooltip.ScholarshipTooltipLines.GroupLine;
import com.klikli_dev.modonomicon.research.tooltip.ScholarshipTooltipLines.HintLine;
import com.klikli_dev.modonomicon.research.tooltip.ScholarshipTooltipLines.StageTitleLine;
import com.klikli_dev.modonomicon.research.tooltip.ScholarshipTooltipLines.StatusLine;
import com.klikli_dev.modonomicon.research.tooltip.ScholarshipTooltipLines.TextLine;
import com.klikli_dev.modonomicon.research.tooltip.ScholarshipTooltipLines.TitleLine;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.Identifier;

/**
 * Registry of scholarship tooltip line types, keyed by id. Mods register their own line types with {@link #register}
 * before research data is loaded, e.g. during mod setup. Client presenters for the types are registered separately.
 */
public final class ScholarshipTooltipLineTypeRegistry {

    private static final DispatchCodecRegistry<ScholarshipTooltipLineType<?>> TYPES =
            new DispatchCodecRegistry<>(ScholarshipTooltipLineType::id, "scholarship tooltip line type");

    public static final ScholarshipTooltipLineType<TitleLine> TITLE = register(
            Modonomicon.loc("title"), TitleLine.MAP_CODEC, TitleLine.STREAM_CODEC);

    public static final ScholarshipTooltipLineType<GroupLine> GROUP = register(
            Modonomicon.loc("group"), GroupLine.MAP_CODEC, GroupLine.STREAM_CODEC);

    public static final ScholarshipTooltipLineType<DescriptionLine> DESCRIPTION = register(
            Modonomicon.loc("description"), DescriptionLine.MAP_CODEC, DescriptionLine.STREAM_CODEC);

    public static final ScholarshipTooltipLineType<StageTitleLine> STAGE = register(
            Modonomicon.loc("stage"), StageTitleLine.MAP_CODEC, StageTitleLine.STREAM_CODEC);

    public static final ScholarshipTooltipLineType<StatusLine> STATUS = register(
            Modonomicon.loc("status"), StatusLine.MAP_CODEC, StatusLine.STREAM_CODEC);

    public static final ScholarshipTooltipLineType<HintLine> HINT = register(
            Modonomicon.loc("hint"), HintLine.MAP_CODEC, HintLine.STREAM_CODEC);

    public static final ScholarshipTooltipLineType<ActionPerformLine> ACTION_PERFORM = register(
            Modonomicon.loc("action_perform"), ActionPerformLine.MAP_CODEC, ActionPerformLine.STREAM_CODEC);

    public static final ScholarshipTooltipLineType<ActionEffectsLine> ACTION_EFFECTS = register(
            Modonomicon.loc("action_effects"), ActionEffectsLine.MAP_CODEC, ActionEffectsLine.STREAM_CODEC);

    public static final ScholarshipTooltipLineType<CostsLine> COSTS = register(
            Modonomicon.loc("costs"), CostsLine.MAP_CODEC, CostsLine.STREAM_CODEC);

    public static final ScholarshipTooltipLineType<GrantHintLine> GRANT_HINT = register(
            Modonomicon.loc("grant_hint"), GrantHintLine.MAP_CODEC, GrantHintLine.STREAM_CODEC);

    public static final ScholarshipTooltipLineType<TextLine> TEXT = register(
            Modonomicon.loc("text"), TextLine.MAP_CODEC, TextLine.STREAM_CODEC);

    /**
     * Dispatches on the {@code type} field. Declared after the built-in types so they are registered first.
     */
    public static final Codec<ScholarshipTooltipLine> CODEC = TYPES.byNameCodec()
            .dispatch("type", ScholarshipTooltipLine::type, ScholarshipTooltipLineType::codec);

    public static final StreamCodec<RegistryFriendlyByteBuf, ScholarshipTooltipLine> STREAM_CODEC = TYPES.byNameStreamCodec()
            .dispatch(ScholarshipTooltipLine::type, ScholarshipTooltipLineType::streamCodec);

    private ScholarshipTooltipLineTypeRegistry() {
    }

    public static void bootstrap() {
    }

    /**
     * Registers a line type. A duplicate id throws.
     */
    public static <T extends ScholarshipTooltipLine> ScholarshipTooltipLineType<T> register(
            Identifier id,
            MapCodec<T> codec,
            StreamCodec<RegistryFriendlyByteBuf, T> streamCodec
    ) {
        return TYPES.register(id, new ScholarshipTooltipLineType<>(id, codec, streamCodec));
    }
}
