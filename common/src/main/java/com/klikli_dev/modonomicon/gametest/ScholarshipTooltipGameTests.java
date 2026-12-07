/*
 * SPDX-FileCopyrightText: 2026 klikli-dev
 *
 * SPDX-License-Identifier: MIT
 */

package com.klikli_dev.modonomicon.gametest;

import com.klikli_dev.modonomicon.api.datagen.research.ScholarshipTooltipModel;
import com.klikli_dev.modonomicon.registry.ScholarshipTooltipLineTypeRegistry;
import com.klikli_dev.modonomicon.research.tooltip.ScholarshipTooltip;
import com.klikli_dev.modonomicon.research.tooltip.ScholarshipTooltipLines.TextCondition;
import com.mojang.serialization.JsonOps;
import io.netty.buffer.Unpooled;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.network.RegistryFriendlyByteBuf;

import java.util.List;

public class ScholarshipTooltipGameTests {

    /**
     * Every built-in line type with its keys survives the JSON codec in the same order.
     */
    public static void layoutSurvivesJsonRoundTrip(GameTestHelper helper) {
        var layout = fullLayout();
        var json = ScholarshipTooltip.CODEC.encodeStart(JsonOps.INSTANCE, layout).result().orElseThrow();
        var decoded = ScholarshipTooltip.CODEC.parse(JsonOps.INSTANCE, json).result().orElseThrow();
        helper.assertTrue(decoded.equals(layout), "JSON round trip changed the layout, json was " + json);
        helper.succeed();
    }

    /**
     * Every built-in line type with its keys survives the network codec in the same order.
     */
    public static void layoutSurvivesNetworkRoundTrip(GameTestHelper helper) {
        var layout = fullLayout();
        var buffer = new RegistryFriendlyByteBuf(Unpooled.buffer(), helper.getLevel().registryAccess());
        ScholarshipTooltip.STREAM_CODEC.encode(buffer, layout);
        var decoded = ScholarshipTooltip.STREAM_CODEC.decode(buffer);
        helper.assertTrue(decoded.equals(layout), "Network round trip changed the layout");
        helper.succeed();
    }

    /**
     * The research display override wins over the book layout, the book layout wins over the built-in layout.
     */
    public static void resolvePrefersDisplayThenBookThenDefault(GameTestHelper helper) {
        var book = ScholarshipTooltipModel.create().title().toScholarshipTooltip();
        var display = ScholarshipTooltipModel.create().costs().toScholarshipTooltip();
        helper.assertTrue(ScholarshipTooltip.resolve(display, book).equals(display), "A display override should win over the book layout");
        helper.assertTrue(ScholarshipTooltip.resolve(null, book).equals(book), "Without an override the book layout should be used");
        helper.assertTrue(ScholarshipTooltip.resolve(null, null).equals(ScholarshipTooltip.DEFAULT), "Without any layout the built-in layout should be used");
        helper.succeed();
    }

    /**
     * The built-in layout is title, action effects, costs and grant hint, in that order.
     */
    public static void defaultLayoutIsTitleEffectsCostsGrantHint(GameTestHelper helper) {
        var types = ScholarshipTooltip.DEFAULT.lines().stream().map(line -> line.type().id()).toList();
        helper.assertTrue(types.equals(List.of(
                ScholarshipTooltipLineTypeRegistry.TITLE.id(),
                ScholarshipTooltipLineTypeRegistry.ACTION_EFFECTS.id(),
                ScholarshipTooltipLineTypeRegistry.COSTS.id(),
                ScholarshipTooltipLineTypeRegistry.GRANT_HINT.id())),
                "The built-in layout has the wrong lines: " + types);
        helper.succeed();
    }

    /**
     * The lines of the builder are kept in the order of the calls.
     */
    public static void builderKeepsCallOrder(GameTestHelper helper) {
        var layout = ScholarshipTooltipModel.create()
                .status()
                .title()
                .text("my_mod.note", TextCondition.UNMET)
                .toScholarshipTooltip();
        var types = layout.lines().stream().map(line -> line.type().id()).toList();
        helper.assertTrue(types.equals(List.of(
                ScholarshipTooltipLineTypeRegistry.STATUS.id(),
                ScholarshipTooltipLineTypeRegistry.TITLE.id(),
                ScholarshipTooltipLineTypeRegistry.TEXT.id())),
                "The builder changed the order of the lines: " + types);
        helper.succeed();
    }

    private static ScholarshipTooltip fullLayout() {
        return ScholarshipTooltipModel.create()
                .title()
                .group("my_mod.group")
                .description()
                .stage("my_mod.stage")
                .status("my_mod.not_met", "my_mod.met")
                .hint("my_mod.hint")
                .actionPerform("my_mod.perform", "my_mod.open")
                .actionEffects()
                .costs("my_mod.costs")
                .grantHint("my_mod.grant")
                .text("my_mod.note", TextCondition.MET)
                .toScholarshipTooltip();
    }
}
