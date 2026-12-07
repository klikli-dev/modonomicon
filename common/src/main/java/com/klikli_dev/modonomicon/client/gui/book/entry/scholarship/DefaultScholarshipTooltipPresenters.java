/*
 * SPDX-FileCopyrightText: 2026 klikli-dev
 *
 * SPDX-License-Identifier: MIT
 */

package com.klikli_dev.modonomicon.client.gui.book.entry.scholarship;

import com.klikli_dev.modonomicon.api.ModonomiconConstants.I18n.Gui;
import com.klikli_dev.modonomicon.registry.ScholarshipTooltipLineTypeRegistry;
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
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;

import java.util.List;

/**
 * Presenters of the built-in scholarship tooltip line types. Each presenter only adds what its line is for, the order is the order of the layout.
 */
final class DefaultScholarshipTooltipPresenters {

    private static final Style RED_ITALIC = Style.EMPTY.withColor(ChatFormatting.RED).withItalic(true);
    private static final Style GREEN_ITALIC = Style.EMPTY.withColor(ChatFormatting.GREEN).withItalic(true);
    private static final Style DARK_AQUA_ITALIC = Style.EMPTY.withColor(ChatFormatting.DARK_AQUA).withItalic(true);
    private static final Style DARK_GREEN_ITALIC = Style.EMPTY.withColor(ChatFormatting.DARK_GREEN).withItalic(true);

    private DefaultScholarshipTooltipPresenters() {
    }

    static void register() {
        ScholarshipTooltipPresenterRegistry.register(ScholarshipTooltipLineTypeRegistry.TITLE.id(), (line, context, out) -> title(context, out));
        ScholarshipTooltipPresenterRegistry.register(ScholarshipTooltipLineTypeRegistry.GROUP.id(), (line, context, out) -> group((GroupLine) line, context, out));
        ScholarshipTooltipPresenterRegistry.register(ScholarshipTooltipLineTypeRegistry.DESCRIPTION.id(), (line, context, out) -> out.addAll(context.row().details()));
        ScholarshipTooltipPresenterRegistry.register(ScholarshipTooltipLineTypeRegistry.STAGE.id(), (line, context, out) -> stage((StageTitleLine) line, context, out));
        ScholarshipTooltipPresenterRegistry.register(ScholarshipTooltipLineTypeRegistry.STATUS.id(), (line, context, out) -> status((StatusLine) line, context, out));
        ScholarshipTooltipPresenterRegistry.register(ScholarshipTooltipLineTypeRegistry.HINT.id(), (line, context, out) -> hint((HintLine) line, context, out));
        ScholarshipTooltipPresenterRegistry.register(ScholarshipTooltipLineTypeRegistry.ACTION_PERFORM.id(), (line, context, out) -> actionPerform((ActionPerformLine) line, context, out));
        ScholarshipTooltipPresenterRegistry.register(ScholarshipTooltipLineTypeRegistry.ACTION_EFFECTS.id(), (line, context, out) -> actionEffects((ActionEffectsLine) line, context, out));
        ScholarshipTooltipPresenterRegistry.register(ScholarshipTooltipLineTypeRegistry.COSTS.id(), (line, context, out) -> costs((CostsLine) line, context, out));
        ScholarshipTooltipPresenterRegistry.register(ScholarshipTooltipLineTypeRegistry.GRANT_HINT.id(), (line, context, out) -> grantHint((GrantHintLine) line, context, out));
        ScholarshipTooltipPresenterRegistry.register(ScholarshipTooltipLineTypeRegistry.TEXT.id(), (line, context, out) -> text((TextLine) line, context, out));
    }

    /**
     * The title of the requirement.
     */
    private static void title(ScholarshipTooltipContext context, List<Component> out) {
        out.add(context.row().title());
    }

    /**
     * The research group, or the progress of the requirement if it has one. A key replaces the text, see {@link GroupLine}.
     */
    private static void group(GroupLine line, ScholarshipTooltipContext context, List<Component> out) {
        var row = context.row();
        var progress = row.progress();
        var groupTitle = row.group() != null ? row.group().title() : null;
        if (line.key().isPresent()) {
            Object current = progress != null ? progress.current() : "";
            Object target = progress != null ? progress.target() : "";
            out.add(Component.translatable(line.key().get(), groupTitle != null ? groupTitle : Component.empty(), current, target)
                    .withStyle(ChatFormatting.GRAY));
        } else if (progress != null) {
            out.add(Component.translatable(Gui.SCHOLARSHIP_PROGRESS, progress.current(), progress.target()).withStyle(ChatFormatting.GRAY));
        } else if (groupTitle != null) {
            out.add(groupTitle.copy().withStyle(ChatFormatting.GRAY));
        }
    }

    /**
     * The stage the requirement belongs to: "Next: %s" for the next stage, otherwise the title of the block.
     */
    private static void stage(StageTitleLine line, ScholarshipTooltipContext context, List<Component> out) {
        var stageTitle = context.stageTitle();
        if (context.nextStage() && stageTitle != null && !stageTitle.getString().isEmpty()) {
            out.add(Component.translatable(line.key().orElse(Gui.SCHOLARSHIP_NEXT), stageTitle).withStyle(ChatFormatting.DARK_GRAY));
        } else if (!context.blockTitle().getString().isEmpty()) {
            out.add(context.blockTitle().copy().withStyle(ChatFormatting.DARK_GRAY));
        }
    }

    /**
     * Met or not met. Not met shows what is missing, met shows nothing unless the line has a met key.
     */
    private static void status(StatusLine line, ScholarshipTooltipContext context, List<Component> out) {
        var row = context.row();
        if (row.met()) {
            line.metKey().ifPresent(key -> out.add(Component.translatable(key).withStyle(GREEN_ITALIC)));
            return;
        }
        out.add(notMet(line, context).withStyle(RED_ITALIC));
    }

    private static MutableComponent notMet(StatusLine line, ScholarshipTooltipContext context) {
        var row = context.row();
        var progress = row.progress();
        Object remaining = progress != null ? Math.max(0, progress.target() - progress.current()) : "";
        if (line.notMetKey().isPresent()) {
            return Component.translatable(line.notMetKey().get(), remaining);
        }
        if (progress != null) {
            return Component.translatable(Gui.SCHOLARSHIP_NOT_MET_PROGRESS, remaining);
        }
        if (row.missing() != null) {
            return row.missing().copy();
        }
        return Component.translatable(Gui.SCHOLARSHIP_NOT_MET);
    }

    /**
     * A hint on what to do, only while the requirement is not met.
     */
    private static void hint(HintLine line, ScholarshipTooltipContext context, List<Component> out) {
        if (!context.row().met()) {
            out.add(Component.translatable(line.key().orElse(Gui.SCHOLARSHIP_NOT_MET_HINT)).withStyle(ChatFormatting.GRAY));
        }
    }

    /**
     * What clicking the requirement does: the perform title of a fact action that still records something, or the open hint of an entry link.
     */
    private static void actionPerform(ActionPerformLine line, ScholarshipTooltipContext context, List<Component> out) {
        var row = context.row();
        if (row.action() instanceof ScholarshipRowAction.OpenEntry) {
            out.add(Component.translatable(line.openKey().orElse(Gui.SCHOLARSHIP_CLICK_TO_OPEN)).withStyle(DARK_AQUA_ITALIC));
        } else if (row.action() instanceof ScholarshipRowAction.Perform perform && perform.action().grantsFact() && !row.met()) {
            //once the fact is recorded there is nothing left to record, a repeatable action only offers what it does again
            out.add(Component.translatable(line.key().orElse(Gui.SCHOLARSHIP_ACTION_PERFORM_TITLED), row.title()).copy().withStyle(ChatFormatting.DARK_AQUA));
        }
    }

    /**
     * One line per effect of the action, followed by the reason the action is unavailable, if any.
     */
    private static void actionEffects(ActionEffectsLine line, ScholarshipTooltipContext context, List<Component> out) {
        var row = context.row();
        if (!(row.action() instanceof ScholarshipRowAction.Perform perform)) {
            return;
        }
        var action = perform.action();
        var actionContext = new ScholarshipActionContext(action, row.title(), row.met());
        for (var effect : action.effects()) {
            out.add(ScholarshipEffectPresenterRegistry.get(effect.type().id()).line(effect, actionContext).copy().withStyle(ChatFormatting.DARK_AQUA));
        }
        if (context.player() != null) {
            var reason = ScholarshipInteractions.unavailableReason(action, context.player());
            if (reason != null) {
                out.add(reason.copy().withStyle(ChatFormatting.GRAY));
            }
        }
    }

    /**
     * The costs of the action, a header and one line per cost. Empty for free actions.
     */
    private static void costs(CostsLine line, ScholarshipTooltipContext context, List<Component> out) {
        if (!(context.row().action() instanceof ScholarshipRowAction.Perform perform) || context.player() == null) {
            return;
        }
        out.addAll(ScholarshipInteractions.costLines(perform.action().cost(), context.player(), line.headerKey().orElse(Gui.SCHOLARSHIP_COSTS)));
    }

    /**
     * How game masters can satisfy the requirement by shift-clicking it. Only for game masters, on unmet requirements with a grant.
     */
    private static void grantHint(GrantHintLine line, ScholarshipTooltipContext context, List<Component> out) {
        var row = context.row();
        if (row.grant() == null || row.met() || !ScholarshipInteractions.canGrantFacts(context.player())) {
            return;
        }
        out.add(Component.translatable(line.key().orElse(Gui.SCHOLARSHIP_GRANT_HINT)).withStyle(DARK_GREEN_ITALIC));
    }

    /**
     * A free translatable line, shown according to its condition. Arguments: the requirement title and the stage title.
     */
    private static void text(TextLine line, ScholarshipTooltipContext context, List<Component> out) {
        var row = context.row();
        boolean shown = switch (line.condition()) {
            case ALWAYS -> true;
            case MET -> row.met();
            case UNMET -> !row.met();
        };
        if (shown) {
            var stageTitle = context.stageTitle();
            MutableComponent text = Component.translatable(line.key(), row.title(), stageTitle != null ? stageTitle : Component.empty());
            out.add(text.withStyle(ChatFormatting.GRAY));
        }
    }
}
