/*
 * SPDX-FileCopyrightText: 2026 klikli-dev
 *
 * SPDX-License-Identifier: MIT
 */

package com.klikli_dev.modonomicon.research.tooltip;

import com.klikli_dev.modonomicon.registry.ScholarshipTooltipLineTypeRegistry;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.StringRepresentable;

import java.util.Optional;

/**
 * The built-in line types of a {@link ScholarshipTooltip}. Every line self-gates: it only appears if it has something to show,
 * e.g. the costs line is empty for free actions and the grant hint only shows to game masters.
 * <p>
 * Lines with fixed text take optional translation keys, JSON fields are named after the parameters, e.g. {@code not_met_key}.
 * Keys that are not set use the built-in translation. The documented arguments are passed to the key by Modonomicon.
 * <p>
 * JSON shape: each line is an object with a {@code type}, e.g. {@code {"type": "modonomicon:status", "met_key": "my_mod.met"}}.
 */
public final class ScholarshipTooltipLines {

    private ScholarshipTooltipLines() {
    }

    /**
     * The title of the requirement, e.g. the fact or value title. Has no arguments.
     */
    public record TitleLine() implements ScholarshipTooltipLine {
        public static final MapCodec<TitleLine> MAP_CODEC = MapCodec.unit(new TitleLine());
        public static final StreamCodec<RegistryFriendlyByteBuf, TitleLine> STREAM_CODEC = StreamCodec.unit(new TitleLine());

        @Override
        public ScholarshipTooltipLineType<?> type() {
            return ScholarshipTooltipLineTypeRegistry.TITLE;
        }
    }

    /**
     * The research group the requirement belongs to, e.g. "Knowledge". Shows the progress instead if the requirement has one.
     * Default: the group title alone.
     *
     * @param key optional translation key, arguments: %1$s group title, %2$s progress current, %3$s progress target
     *            (the progress arguments are empty if the requirement has no progress)
     */
    public record GroupLine(Optional<String> key) implements ScholarshipTooltipLine {
        public static final MapCodec<GroupLine> MAP_CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
                Codec.STRING.optionalFieldOf("key").forGetter(GroupLine::key)
        ).apply(instance, GroupLine::new));
        public static final StreamCodec<RegistryFriendlyByteBuf, GroupLine> STREAM_CODEC = StreamCodec.composite(
                ByteBufCodecs.optional(ByteBufCodecs.STRING_UTF8), GroupLine::key,
                GroupLine::new
        );

        @Override
        public ScholarshipTooltipLineType<?> type() {
            return ScholarshipTooltipLineTypeRegistry.GROUP;
        }
    }

    /**
     * The description of the requirement, followed by its detail lines, e.g. the note that the item is consumed on completion.
     * Has no arguments.
     */
    public record DescriptionLine() implements ScholarshipTooltipLine {
        public static final MapCodec<DescriptionLine> MAP_CODEC = MapCodec.unit(new DescriptionLine());
        public static final StreamCodec<RegistryFriendlyByteBuf, DescriptionLine> STREAM_CODEC = StreamCodec.unit(new DescriptionLine());

        @Override
        public ScholarshipTooltipLineType<?> type() {
            return ScholarshipTooltipLineTypeRegistry.DESCRIPTION;
        }
    }

    /**
     * The stage the requirement belongs to. Shows "Next: %s" for the next stage of a research, and the title of the block otherwise
     * (e.g. the browsed stage or "Complete").
     * Default: "Next: %s".
     *
     * @param key optional translation key for the next stage, arguments: %1$s stage title
     */
    public record StageTitleLine(Optional<String> key) implements ScholarshipTooltipLine {
        public static final MapCodec<StageTitleLine> MAP_CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
                Codec.STRING.optionalFieldOf("key").forGetter(StageTitleLine::key)
        ).apply(instance, StageTitleLine::new));
        public static final StreamCodec<RegistryFriendlyByteBuf, StageTitleLine> STREAM_CODEC = StreamCodec.composite(
                ByteBufCodecs.optional(ByteBufCodecs.STRING_UTF8), StageTitleLine::key,
                StageTitleLine::new
        );

        @Override
        public ScholarshipTooltipLineType<?> type() {
            return ScholarshipTooltipLineTypeRegistry.STAGE;
        }
    }

    /**
     * Whether the requirement is met. Not met shows what is missing, met shows nothing unless a met key is given.
     * Not met defaults to the "missing" text of the requirement hook if it has one, otherwise to the generic not-met text.
     * A given key replaces these defaults.
     *
     * @param notMetKey optional translation key for the not-met line, arguments: %1$s remaining count
     *                  (empty if the requirement has no progress)
     * @param metKey    optional translation key for the met line, has no arguments
     */
    public record StatusLine(Optional<String> notMetKey, Optional<String> metKey) implements ScholarshipTooltipLine {
        public static final MapCodec<StatusLine> MAP_CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
                Codec.STRING.optionalFieldOf("not_met_key").forGetter(StatusLine::notMetKey),
                Codec.STRING.optionalFieldOf("met_key").forGetter(StatusLine::metKey)
        ).apply(instance, StatusLine::new));
        public static final StreamCodec<RegistryFriendlyByteBuf, StatusLine> STREAM_CODEC = StreamCodec.composite(
                ByteBufCodecs.optional(ByteBufCodecs.STRING_UTF8), StatusLine::notMetKey,
                ByteBufCodecs.optional(ByteBufCodecs.STRING_UTF8), StatusLine::metKey,
                StatusLine::new
        );

        @Override
        public ScholarshipTooltipLineType<?> type() {
            return ScholarshipTooltipLineTypeRegistry.STATUS;
        }
    }

    /**
     * A hint on what to do, only shown while the requirement is not met. Default: "Do this to unlock more of this entry."
     *
     * @param key optional translation key, has no arguments
     */
    public record HintLine(Optional<String> key) implements ScholarshipTooltipLine {
        public static final MapCodec<HintLine> MAP_CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
                Codec.STRING.optionalFieldOf("key").forGetter(HintLine::key)
        ).apply(instance, HintLine::new));
        public static final StreamCodec<RegistryFriendlyByteBuf, HintLine> STREAM_CODEC = StreamCodec.composite(
                ByteBufCodecs.optional(ByteBufCodecs.STRING_UTF8), HintLine::key,
                HintLine::new
        );

        @Override
        public ScholarshipTooltipLineType<?> type() {
            return ScholarshipTooltipLineTypeRegistry.HINT;
        }
    }

    /**
     * What clicking the requirement does. Only shown on requirements with an action: a perform action shows its title
     * while it still records a fact that is not yet met, an entry link shows that clicking opens the entry.
     * Default: "Click to perform: %s" and "Click to open".
     *
     * @param key     optional translation key for the perform action, arguments: %1$s action title
     * @param openKey optional translation key for an entry link, has no arguments
     */
    public record ActionPerformLine(Optional<String> key, Optional<String> openKey) implements ScholarshipTooltipLine {
        public static final MapCodec<ActionPerformLine> MAP_CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
                Codec.STRING.optionalFieldOf("key").forGetter(ActionPerformLine::key),
                Codec.STRING.optionalFieldOf("open_key").forGetter(ActionPerformLine::openKey)
        ).apply(instance, ActionPerformLine::new));
        public static final StreamCodec<RegistryFriendlyByteBuf, ActionPerformLine> STREAM_CODEC = StreamCodec.composite(
                ByteBufCodecs.optional(ByteBufCodecs.STRING_UTF8), ActionPerformLine::key,
                ByteBufCodecs.optional(ByteBufCodecs.STRING_UTF8), ActionPerformLine::openKey,
                ActionPerformLine::new
        );

        @Override
        public ScholarshipTooltipLineType<?> type() {
            return ScholarshipTooltipLineTypeRegistry.ACTION_PERFORM;
        }
    }

    /**
     * The effects of the action of the requirement, one line per effect, followed by the reason the action is unavailable, if any.
     * The effect lines are written by the effect presenters. Has no arguments of its own.
     */
    public record ActionEffectsLine() implements ScholarshipTooltipLine {
        public static final MapCodec<ActionEffectsLine> MAP_CODEC = MapCodec.unit(new ActionEffectsLine());
        public static final StreamCodec<RegistryFriendlyByteBuf, ActionEffectsLine> STREAM_CODEC = StreamCodec.unit(new ActionEffectsLine());

        @Override
        public ScholarshipTooltipLineType<?> type() {
            return ScholarshipTooltipLineTypeRegistry.ACTION_EFFECTS;
        }
    }

    /**
     * The costs of the action of the requirement, a header and one line per cost. Entries the player cannot pay are red.
     * Empty for free actions.
     *
     * @param headerKey optional translation key for the header, has no arguments
     */
    public record CostsLine(Optional<String> headerKey) implements ScholarshipTooltipLine {
        public static final MapCodec<CostsLine> MAP_CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
                Codec.STRING.optionalFieldOf("header_key").forGetter(CostsLine::headerKey)
        ).apply(instance, CostsLine::new));
        public static final StreamCodec<RegistryFriendlyByteBuf, CostsLine> STREAM_CODEC = StreamCodec.composite(
                ByteBufCodecs.optional(ByteBufCodecs.STRING_UTF8), CostsLine::headerKey,
                CostsLine::new
        );

        @Override
        public ScholarshipTooltipLineType<?> type() {
            return ScholarshipTooltipLineTypeRegistry.COSTS;
        }
    }

    /**
     * How game masters can satisfy the requirement by shift-clicking it. Only shown to game masters on unmet, grantable requirements.
     * Default: "Shift-click to grant this".
     *
     * @param key optional translation key, has no arguments
     */
    public record GrantHintLine(Optional<String> key) implements ScholarshipTooltipLine {
        public static final MapCodec<GrantHintLine> MAP_CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
                Codec.STRING.optionalFieldOf("key").forGetter(GrantHintLine::key)
        ).apply(instance, GrantHintLine::new));
        public static final StreamCodec<RegistryFriendlyByteBuf, GrantHintLine> STREAM_CODEC = StreamCodec.composite(
                ByteBufCodecs.optional(ByteBufCodecs.STRING_UTF8), GrantHintLine::key,
                GrantHintLine::new
        );

        @Override
        public ScholarshipTooltipLineType<?> type() {
            return ScholarshipTooltipLineTypeRegistry.GRANT_HINT;
        }
    }

    /**
     * A free translatable line, e.g. for a note the mod wants to add to a requirement.
     * Its arguments are %1$s the requirement title and %2$s the stage title (empty if the requirement is not part of a stage).
     *
     * @param key       translation key of the line
     * @param condition when the line is shown, see {@link TextCondition}
     */
    public record TextLine(String key, TextCondition condition) implements ScholarshipTooltipLine {
        public static final MapCodec<TextLine> MAP_CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
                Codec.STRING.fieldOf("key").forGetter(TextLine::key),
                TextCondition.CODEC.optionalFieldOf("condition", TextCondition.ALWAYS).forGetter(TextLine::condition)
        ).apply(instance, TextLine::new));
        public static final StreamCodec<RegistryFriendlyByteBuf, TextLine> STREAM_CODEC = StreamCodec.composite(
                ByteBufCodecs.STRING_UTF8, TextLine::key,
                TextCondition.STREAM_CODEC, TextLine::condition,
                TextLine::new
        );

        @Override
        public ScholarshipTooltipLineType<?> type() {
            return ScholarshipTooltipLineTypeRegistry.TEXT;
        }
    }

    /**
     * When a {@link TextLine} is shown.
     */
    public enum TextCondition implements StringRepresentable {
        /**
         * Shown for every requirement.
         */
        ALWAYS("always"),
        /**
         * Shown only once the requirement is met.
         */
        MET("met"),
        /**
         * Shown only while the requirement is not met.
         */
        UNMET("unmet");

        public static final StringRepresentable.EnumCodec<TextCondition> CODEC = StringRepresentable.fromEnum(TextCondition::values);
        public static final StreamCodec<ByteBuf, TextCondition> STREAM_CODEC = ByteBufCodecs.VAR_INT
                .map(index -> values()[index], TextCondition::ordinal);

        private final String serializedName;

        TextCondition(String serializedName) {
            this.serializedName = serializedName;
        }

        @Override
        public String getSerializedName() {
            return this.serializedName;
        }
    }
}
