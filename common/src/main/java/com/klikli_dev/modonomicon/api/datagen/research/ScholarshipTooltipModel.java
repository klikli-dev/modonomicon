/*
 * SPDX-FileCopyrightText: 2026 klikli-dev
 *
 * SPDX-License-Identifier: MIT
 */

package com.klikli_dev.modonomicon.api.datagen.research;

import com.klikli_dev.modonomicon.research.tooltip.ScholarshipTooltip;
import com.klikli_dev.modonomicon.research.tooltip.ScholarshipTooltipLine;
import com.klikli_dev.modonomicon.research.tooltip.ScholarshipTooltipLines.ActionEffectsLine;
import com.klikli_dev.modonomicon.research.tooltip.ScholarshipTooltipLines.ActionPerformLine;
import com.klikli_dev.modonomicon.research.tooltip.ScholarshipTooltipLines.CostsLine;
import com.klikli_dev.modonomicon.research.tooltip.ScholarshipTooltipLines.DescriptionLine;
import com.klikli_dev.modonomicon.research.tooltip.ScholarshipTooltipLines.GrantHintLine;
import com.klikli_dev.modonomicon.research.tooltip.ScholarshipTooltipLines.GroupLine;
import com.klikli_dev.modonomicon.research.tooltip.ScholarshipTooltipLines.HintLine;
import com.klikli_dev.modonomicon.research.tooltip.ScholarshipTooltipLines.StageTitleLine;
import com.klikli_dev.modonomicon.research.tooltip.ScholarshipTooltipLines.StatusLine;
import com.klikli_dev.modonomicon.research.tooltip.ScholarshipTooltipLines.TextCondition;
import com.klikli_dev.modonomicon.research.tooltip.ScholarshipTooltipLines.TextLine;
import com.klikli_dev.modonomicon.research.tooltip.ScholarshipTooltipLines.TitleLine;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

/**
 * Authoring-time layout of the requirement tooltips. The lines are shown in the order the builder methods are called.
 * Converts to {@link ScholarshipTooltip} via {@link #toScholarshipTooltip()}.
 * <p>
 * Lines that show fixed text take an optional translation key, null keeps the built-in text. The documented arguments are passed to the key.
 * Lines that have nothing to show for a requirement are left out by the client, e.g. costs of a free action.
 * <p>
 * Example, the layout with the built-in text of a requirement that is not met yet:
 * <pre>{@code
 * ScholarshipTooltipModel.create()
 *         .title()
 *         .status()
 *         .actionEffects()
 *         .costs()
 *         .grantHint();
 * }</pre>
 * Set it for a whole book with {@code BookModel.withScholarshipTooltip}, or for one research display with
 * {@code ResearchDisplayModel.withTooltip}. A requirement without a layout of its own uses the book layout, or the built-in
 * layout of title, action effects, costs and grant hint if the book has none.
 */
public class ScholarshipTooltipModel {

    private final List<ScholarshipTooltipLine> lines = new ArrayList<>();

    private ScholarshipTooltipModel() {
    }

    /**
     * Creates an empty layout, add lines with the builder methods.
     */
    public static ScholarshipTooltipModel create() {
        return new ScholarshipTooltipModel();
    }

    /**
     * Adds the title of the requirement, e.g. the fact or value title. No arguments.
     */
    public ScholarshipTooltipModel title() {
        return this.add(new TitleLine());
    }

    /**
     * Adds the research group of the requirement, e.g. "Knowledge", or its progress if it has one. Uses the group title.
     */
    public ScholarshipTooltipModel group() {
        return this.group(null);
    }

    /**
     * Adds the research group of the requirement, or its progress if it has one.
     *
     * @param key translation key replacing the built-in text, null for the built-in text.
     *            Arguments: %1$s group title, %2$s progress current, %3$s progress target (empty if the requirement has no progress)
     */
    public ScholarshipTooltipModel group(@Nullable String key) {
        return this.add(new GroupLine(optional(key)));
    }

    /**
     * Adds the description of the requirement, followed by its detail lines, e.g. the note that an item is consumed on completion.
     * No arguments.
     */
    public ScholarshipTooltipModel description() {
        return this.add(new DescriptionLine());
    }

    /**
     * Adds the stage the requirement belongs to, "Next: %s" for the next stage of a research.
     */
    public ScholarshipTooltipModel stage() {
        return this.stage(null);
    }

    /**
     * Adds the stage the requirement belongs to, "Next: %s" for the next stage of a research.
     *
     * @param key translation key replacing "Next: %s", null for the built-in text. Arguments: %1$s stage title
     */
    public ScholarshipTooltipModel stage(@Nullable String key) {
        return this.add(new StageTitleLine(optional(key)));
    }

    /**
     * Adds the status of the requirement: what is missing while it is not met, nothing once it is met.
     * The not-met text defaults to the "missing" text of the requirement's hook if it has one, otherwise to the built-in text.
     */
    public ScholarshipTooltipModel status() {
        return this.status(null, null);
    }

    /**
     * Adds the status of the requirement, see {@link #status()}.
     *
     * @param notMetKey translation key replacing the not-met text, null for the default.
     *                  Arguments: %1$s remaining count (empty if the requirement has no progress)
     */
    public ScholarshipTooltipModel status(@Nullable String notMetKey) {
        return this.status(notMetKey, null);
    }

    /**
     * Adds the status of the requirement, see {@link #status()}.
     *
     * @param notMetKey translation key replacing the not-met text, null for the default.
     *                  Arguments: %1$s remaining count (empty if the requirement has no progress)
     * @param metKey    translation key shown once the requirement is met, null to show nothing. No arguments.
     */
    public ScholarshipTooltipModel status(@Nullable String notMetKey, @Nullable String metKey) {
        return this.add(new StatusLine(optional(notMetKey), optional(metKey)));
    }

    /**
     * Adds a hint on what to do, shown only while the requirement is not met.
     */
    public ScholarshipTooltipModel hint() {
        return this.hint(null);
    }

    /**
     * Adds a hint on what to do, shown only while the requirement is not met.
     *
     * @param key translation key replacing "Do this to unlock more of this entry.", null for the built-in text. No arguments.
     */
    public ScholarshipTooltipModel hint(@Nullable String key) {
        return this.add(new HintLine(optional(key)));
    }

    /**
     * Adds what clicking the requirement does: the title of a perform action that still records something, or that clicking opens the entry.
     */
    public ScholarshipTooltipModel actionPerform() {
        return this.actionPerform(null, null);
    }

    /**
     * Adds what clicking the requirement does, see {@link #actionPerform()}.
     *
     * @param key translation key of the perform action, null for "Click to perform: %s". Arguments: %1$s action title
     */
    public ScholarshipTooltipModel actionPerform(@Nullable String key) {
        return this.actionPerform(key, null);
    }

    /**
     * Adds what clicking the requirement does, see {@link #actionPerform()}.
     *
     * @param key     translation key of the perform action, null for "Click to perform: %s". Arguments: %1$s action title
     * @param openKey translation key of the entry link, null for "Click to open". No arguments.
     */
    public ScholarshipTooltipModel actionPerform(@Nullable String key, @Nullable String openKey) {
        return this.add(new ActionPerformLine(optional(key), optional(openKey)));
    }

    /**
     * Adds the effects of the action of the requirement, one line per effect, followed by the reason the action is unavailable, if any.
     * The effect lines are written by the effect types, no arguments of its own.
     */
    public ScholarshipTooltipModel actionEffects() {
        return this.add(new ActionEffectsLine());
    }

    /**
     * Adds the costs of the action of the requirement: a header and one line per cost, empty for free actions.
     */
    public ScholarshipTooltipModel costs() {
        return this.costs(null);
    }

    /**
     * Adds the costs of the action of the requirement, see {@link #costs()}.
     *
     * @param headerKey translation key replacing "Costs:", null for the built-in header. No arguments.
     */
    public ScholarshipTooltipModel costs(@Nullable String headerKey) {
        return this.add(new CostsLine(optional(headerKey)));
    }

    /**
     * Adds how game masters can satisfy the requirement by shift-clicking it. Only shown to game masters on unmet requirements.
     */
    public ScholarshipTooltipModel grantHint() {
        return this.grantHint(null);
    }

    /**
     * Adds how game masters can satisfy the requirement by shift-clicking it, see {@link #grantHint()}.
     *
     * @param key translation key replacing the built-in text, null for the built-in text. No arguments.
     */
    public ScholarshipTooltipModel grantHint(@Nullable String key) {
        return this.add(new GrantHintLine(optional(key)));
    }

    /**
     * Adds a free translatable line, shown for every requirement. Arguments: %1$s requirement title, %2$s stage title
     * (empty if the requirement is not part of a stage).
     *
     * @param key translation key of the line
     */
    public ScholarshipTooltipModel text(String key) {
        return this.text(key, TextCondition.ALWAYS);
    }

    /**
     * Adds a free translatable line, shown according to the condition. Arguments: %1$s requirement title, %2$s stage title
     * (empty if the requirement is not part of a stage).
     *
     * @param key       translation key of the line
     * @param condition when the line is shown: {@link TextCondition#ALWAYS}, {@link TextCondition#MET} or {@link TextCondition#UNMET}
     */
    public ScholarshipTooltipModel text(String key, TextCondition condition) {
        return this.add(new TextLine(Objects.requireNonNull(key, "key"), Objects.requireNonNull(condition, "condition")));
    }

    /**
     * Converts this layout into the runtime layout. The lines are kept in the order they were added.
     */
    public ScholarshipTooltip toScholarshipTooltip() {
        return new ScholarshipTooltip(List.copyOf(this.lines));
    }

    private ScholarshipTooltipModel add(ScholarshipTooltipLine line) {
        this.lines.add(line);
        return this;
    }

    private static Optional<String> optional(@Nullable String key) {
        return Optional.ofNullable(key);
    }
}
