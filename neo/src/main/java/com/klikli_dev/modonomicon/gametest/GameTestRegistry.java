/*
 * SPDX-FileCopyrightText: 2026 klikli-dev
 *
 * SPDX-License-Identifier: MIT
 */

package com.klikli_dev.modonomicon.gametest;

import com.klikli_dev.modonomicon.Modonomicon;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.gametest.framework.FunctionGameTestInstance;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.gametest.framework.TestData;
import net.minecraft.resources.ResourceKey;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.event.RegisterGameTestsEvent;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.Arrays;
import java.util.function.Consumer;

/**
 * Registers the common {@link GameTestCatalog} with NeoForge.
 * <p>
 * NeoForge does not filter game tests by {@code neoforge.enabledGameTestNamespaces}, so every mod's tests run in a
 * game test server, including the tests of mods that depend on Modonomicon. The test data is not part of the mod jar,
 * so the tests are only registered when this mod's namespace is listed in that property, see the
 * {@code gameTestServer} run in neo/build.gradle.
 */
public class GameTestRegistry {

    private static final String ENABLED_NAMESPACES_PROPERTY = "neoforge.enabledGameTestNamespaces";

    public static final DeferredRegister<Consumer<GameTestHelper>> TEST_FUNCTIONS =
            DeferredRegister.create(BuiltInRegistries.TEST_FUNCTION, Modonomicon.MOD_ID);

    static {
        for (var group : GameTestCatalog.GROUPS) {
            for (var test : group.tests()) {
                TEST_FUNCTIONS.register(testPath(group, test), () -> test.function());
            }
        }
    }

    public static void register(IEventBus modEventBus) {
        TEST_FUNCTIONS.register(modEventBus);
        modEventBus.addListener(GameTestRegistry::onRegisterGameTests);
    }

    public static void onRegisterGameTests(RegisterGameTestsEvent event) {
        if (!areTestsEnabled()) {
            return;
        }

        for (var group : GameTestCatalog.GROUPS) {
            var environment = event.registerEnvironment(Modonomicon.loc(group.name()));
            for (var test : group.tests()) {
                var function = ResourceKey.create(Registries.TEST_FUNCTION, Modonomicon.loc(testPath(group, test)));
                var testData = new TestData<>(environment, GameTestCatalog.STRUCTURE, 40, 0, true);
                event.registerTest(function.identifier(), new FunctionGameTestInstance(function, testData));
            }
        }
    }

    /**
     * Unset or empty means no namespace is enabled, so the tests are not registered.
     */
    private static boolean areTestsEnabled() {
        var enabled = System.getProperty(ENABLED_NAMESPACES_PROPERTY, "");
        return Arrays.stream(enabled.split(","))
                .map(String::trim)
                .anyMatch(Modonomicon.MOD_ID::equals);
    }

    private static String testPath(GameTestCatalog.Group group, GameTestCatalog.GameTest test) {
        return group.name() + "/" + test.name();
    }
}
