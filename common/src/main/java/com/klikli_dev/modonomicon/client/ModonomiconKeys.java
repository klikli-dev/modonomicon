/*
 * SPDX-FileCopyrightText: 2026 klikli-dev
 *
 * SPDX-License-Identifier: MIT
 */

package com.klikli_dev.modonomicon.client;

import com.klikli_dev.modonomicon.Modonomicon;
import com.mojang.blaze3d.platform.InputConstants;
import org.lwjgl.sdl.SDLMouse;

import java.nio.FloatBuffer;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;

/**
 * Key mappings for out-of-book features. Registered per loader
 * (Fabric {@code KeyBindingHelper}, Neo/Forge {@code RegisterKeyMappingsEvent}).
 */
public class ModonomiconKeys {

    /**
     * Category id {@code modonomicon:modonomicon}, shown with the lang key
     * {@code key.category.modonomicon.modonomicon}.
     * <p>
     * NB: Neo deprecates Category#register in favor of
     * RegisterKeyMappingsEvent#registerCategory, which is Neo-specific
     * (Forge's event has no such method, Fabric registers via
     * KeyBindingHelper), so common code keeps the static registration that
     * populates SORT_ORDER on all loaders.
     */
    @SuppressWarnings("deprecation")
    public static final KeyMapping.Category CATEGORY =
            KeyMapping.Category.register(Modonomicon.loc("modonomicon"));

    /**
     * Hold this key while hovering an associated item to open the linked book entry/page.
     * Defaults to left alt, rebindable in the controls screen.
     */
    public static final KeyMapping OPEN_ASSOCIATED_ENTRY = new KeyMapping(
            "key.modonomicon.open_associated_entry",
            InputConstants.Type.KEYBOARD,
            InputConstants.KEY_LALT,
            CATEGORY
    );

    /**
     * Physical held-state of the open key, for use inside screens.
     * <p>
     * Vanilla only updates {@link KeyMapping#isDown()} while no screen is open, so it is
     * permanently false when hovering items in an inventory or recipe viewer. Like JEI and
     * Create Ponder, poll the physical state of the currently bound key instead. The bound
     * key is resolved via {@link KeyMapping#saveString()}, so rebinds (including mouse
     * buttons) keep working.
     */
    public static boolean isOpenAssociatedEntryDown() {
        var mapping = OPEN_ASSOCIATED_ENTRY;
        if (mapping.isUnbound()) {
            return false;
        }

        InputConstants.Key bound;
        try {
            bound = InputConstants.getKey(mapping.saveString());
        } catch (IllegalArgumentException e) {
            Modonomicon.LOG.warn("Failed to resolve bound key for '{}': {}", mapping.getName(), mapping.saveString());
            return false;
        }

        var window = Minecraft.getInstance().getWindow();
        if (window == null) {
            return false;
        }

        return switch (bound.getType()) {
            //NB: 26.3 removed GLFW/LWJGL input polling; InputConstants.isKeyDown(int) is SDL-based
            case KEYBOARD -> InputConstants.isKeyDown(bound.getValue());
            //NB: 26.4 removed MouseHandler#is*Pressed; query SDL mouse state directly (1-indexed buttons).
            case MOUSE -> bound.getValue() >= 1 && bound.getValue() <= 32
                    ? (SDLMouse.SDL_GetMouseState((FloatBuffer) null, (FloatBuffer) null) & (1 << (bound.getValue() - 1))) != 0
                    : mapping.isDown();
        };
    }
}
