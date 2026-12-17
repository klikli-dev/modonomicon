/*
 * SPDX-FileCopyrightText: 2022 klikli-dev
 *
 * SPDX-License-Identifier: MIT
 */

package com.klikli_dev.modonomicon.client;

import com.klikli_dev.modonomicon.client.gui.book.associated.AssociatedHoverTracker;
import net.minecraft.client.Minecraft;

public class ClientTicks {
    public static long ticks = 0; //Corresponds to patchouli ticksInGame
    public static float partialTicks = 0;
    public static float delta = 0;
    public static float total = 0;

    private static void calcDelta() {
        //Use the real-time frame delta instead of ticks + partialTicks: while the game is paused
        //the partial tick is frozen, which would make the derived delta a 20Hz pulse.
        delta = Minecraft.getInstance().getDeltaTracker().getRealtimeDeltaTicks();
        total += delta;
    }

    public static void renderTickStart(float pt) {
        partialTicks = pt;
    }

    public static void renderTickEnd() {
        calcDelta();
    }

    public static void endClientTick(Minecraft mc) {
        ticks++;
        partialTicks = 0;

        AssociatedHoverTracker.onClientTick(mc);
    }
}
