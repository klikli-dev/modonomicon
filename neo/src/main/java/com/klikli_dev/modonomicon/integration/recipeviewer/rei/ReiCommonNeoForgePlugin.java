/*
 * SPDX-FileCopyrightText: 2026 klikli-dev
 *
 * SPDX-License-Identifier: MIT
 */

package com.klikli_dev.modonomicon.integration.recipeviewer.rei;

import me.shedaniel.rei.forge.REIPluginCommon;

/**
 * The NeoForge entrypoint of the loader independent part of the REI integration.
 * <p>
 * REI only discovers plugins that are annotated with its loader specific annotations, which do not exist in the
 * Fabric distribution, so this subclass lives in the NeoForge module while the actual implementation is shared in
 * the common module.
 */
@REIPluginCommon
public class ReiCommonNeoForgePlugin extends ReiCommonPlugin {
}
