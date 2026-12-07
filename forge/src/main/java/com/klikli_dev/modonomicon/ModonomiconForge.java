/*
 * SPDX-FileCopyrightText: 2023 klikli-dev
 *
 * SPDX-License-Identifier: MIT
 */

package com.klikli_dev.modonomicon;

import com.klikli_dev.modonomicon.bookstate.BookVisualStateManager;
import com.klikli_dev.modonomicon.client.AssociatedItemTooltipHandler;
import com.klikli_dev.modonomicon.client.BookModel;
import com.klikli_dev.modonomicon.client.ClientTicks;
import com.klikli_dev.modonomicon.client.ModonomiconKeys;
import com.klikli_dev.modonomicon.client.render.MultiblockPreviewRenderer;
import com.klikli_dev.modonomicon.client.gui.book.entry.scholarship.ScholarshipCostPresenterRegistry;
import com.klikli_dev.modonomicon.client.gui.book.entry.scholarship.ScholarshipTooltipPresenterRegistry;
import com.klikli_dev.modonomicon.client.gui.book.entry.scholarship.ScholarshipEffectPresenterRegistry;
import com.klikli_dev.modonomicon.client.gui.book.entry.scholarship.ScholarshipTriggerPresenterRegistry;
import com.klikli_dev.modonomicon.client.render.page.PageRendererRegistry;
import com.klikli_dev.modonomicon.client.render.pip.GuiDirectEntryConnectionRenderer;
import com.klikli_dev.modonomicon.client.render.pip.GuiMultiblockRenderer;
import com.klikli_dev.modonomicon.config.ClientConfig;
import com.klikli_dev.modonomicon.config.ServerConfig;
import com.klikli_dev.modonomicon.book.runtime.DemoRuntimeBookContent;
import com.klikli_dev.modonomicon.data.BookDataManager;
import com.klikli_dev.modonomicon.data.MultiblockDataManager;
import com.klikli_dev.modonomicon.datagen.DataGenerators;
import com.klikli_dev.modonomicon.integration.LecternIntegration;
import com.klikli_dev.modonomicon.item.IsBookOpen;
import com.klikli_dev.modonomicon.network.Networking;
import com.klikli_dev.modonomicon.registry.CommandRegistry;
import com.klikli_dev.modonomicon.registry.CreativeModeTabRegistry;
import com.klikli_dev.modonomicon.registry.RegistryBootstrap;
import com.klikli_dev.modonomicon.research.ResearchServices;
import com.klikli_dev.modonomicon.research.data.ResearchDataManager;
import com.klikli_dev.modonomicon.research.state.ResearchStateManager;
import com.mojang.blaze3d.framegraph.FramePass;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.api.commands.RenderPass;
import com.mojang.renderpearl.api.commands.RenderPassDescriptor;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LevelTargetBundle;
import net.minecraft.client.renderer.RenderBuffers;
import net.minecraft.client.renderer.SubmitNodeStorage;
import net.minecraft.client.renderer.feature.FeatureRenderDispatcher;
import net.minecraft.client.renderer.item.properties.conditional.ConditionalItemModelProperties;
import net.minecraft.client.renderer.state.level.LevelRenderState;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.level.Level;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.FramePassManager;
import net.minecraftforge.client.event.*;
import net.minecraftforge.client.gui.overlay.ForgeLayeredDraw;
import net.minecraftforge.data.event.GatherDataEvent;
import net.minecraftforge.event.*;
import net.minecraftforge.event.entity.EntityJoinLevelEvent;
import net.minecraftforge.event.entity.player.AdvancementEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.event.level.LevelEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLEnvironment;

import java.util.OptionalDouble;

@Mod(Modonomicon.MOD_ID)
public class ModonomiconForge {

    public ModonomiconForge(FMLJavaModLoadingContext context) {
        // This method is invoked by the Forge mod loader when it is ready
        // to load your mod. You can access Forge and Common code in this
        // project.

        // Use Forge to bootstrap the Common mod.
        Modonomicon.init();

        context.registerConfig(ModConfig.Type.CLIENT, ClientConfig.get().spec);
        context.registerConfig(ModConfig.Type.SERVER, ServerConfig.get().spec);

        var modBusGroup = context.getModBusGroup();


        //Most registries are handled by common, but creative tabs are easier per loader
        CreativeModeTabRegistry.CREATIVE_MODE_TABS.register(modBusGroup);

        //directly register event handlers
        FMLCommonSetupEvent.getBus(modBusGroup).addListener(this::onCommonSetup);
        BuildCreativeModeTabContentsEvent.BUS.addListener(CreativeModeTabRegistry::onCreativeModeTabBuildContents);

        //register data managers as reload listeners
        AddReloadListenerEvent.BUS.addListener((AddReloadListenerEvent e) -> {
            BookDataManager.get().registries(e.getRegistries());
            e.addListener(BookDataManager.get());

            MultiblockDataManager.get().registries(e.getRegistries());
            e.addListener(MultiblockDataManager.get());

            ResearchDataManager.get().registries(e.getRegistries());
            e.addListener(ResearchDataManager.get());
        });

        //register commands
        RegisterCommandsEvent.BUS.addListener((RegisterCommandsEvent e) ->
                CommandRegistry.registerCommands(e.getDispatcher())
        );

        //datapack sync = build books and sync to client
        OnDatapackSyncEvent.BUS.addListener((OnDatapackSyncEvent e) -> {
            if (e.getPlayer() != null) {
                BookDataManager.get().onDatapackSync(e.getPlayer());
                MultiblockDataManager.get().onDatapackSync(e.getPlayer());
                ResearchDataManager.get().onDatapackSync(e.getPlayer());
                ResearchStateManager.get().onDatapackSync(e.getPlayer());
            } else {
                //getPlayer() is null on /reload (sync to all players). Without this books stay unbuilt
                //after a reload and the next research hook crashes the server tick (see #385).
                for (var player : e.getPlayerList().getPlayers()) {
                    BookDataManager.get().onDatapackSync(player);
                    MultiblockDataManager.get().onDatapackSync(player);
                    ResearchDataManager.get().onDatapackSync(player);
                    ResearchStateManager.get().onDatapackSync(player);
                }
            }
        });

        //sync book state on player join
        EntityJoinLevelEvent.BUS.addListener((EntityJoinLevelEvent e) -> {
            if (e.getEntity() instanceof ServerPlayer player) {
                BookVisualStateManager.get().syncFor(player);
                ResearchStateManager.get().onDatapackSync(player);
                // Replay advancement-backed hooks if research state is stale (e.g. reset while offline).
                if (ResearchServices.hooks().needsAdvancementReplay(player)) {
                    ResearchServices.hooks().replayAdvancements(player);
                    ResearchStateManager.get().syncFor(player);
                    BookVisualStateManager.get().syncFor(player);
                }
            }
        });

        //on overworld unload clear the save data reference in the state manager
        // this ensures that if another world is loaded the save data is taken from file
        // instead of bleeding in from the previous level
        LevelEvent.Unload.BUS.addListener((LevelEvent.Unload e) -> {
            //Only clear on server side: on the client this event also fires when switching dimensions
            //(the client unloads the old dimension's ClientLevel), which would wipe the cached state.
            //In singleplayer client and server share the manager instance, so a client-side clear would
            //also discard the server side state / poison it with an empty client object (see #411).
            if (e.getLevel() instanceof Level level && !level.isClientSide() && level.dimension() == Level.OVERWORLD) {
                BookVisualStateManager.get().saveData = null;
                ResearchStateManager.get().clearCachedSaveData();
            }
        });


        //Advancement event handling for condition/unlock system
        AdvancementEvent.AdvancementEarnEvent.BUS.addListener((AdvancementEvent.AdvancementEarnEvent e) -> {
            var player = (ServerPlayer) e.getEntity();
            if (ResearchServices.hooks().onAdvancement(player, e.getAdvancement().id())) {
                ResearchStateManager.get().syncFor(player);
                BookVisualStateManager.get().syncFor(player);
            }
        });

        //Item crafted event handling for research
        PlayerEvent.ItemCraftedEvent.BUS.addListener((PlayerEvent.ItemCraftedEvent e) -> {
            if (!(e.getEntity() instanceof ServerPlayer player))
                return;

            var crafting = e.getCrafting();
            if (!crafting.isEmpty()) {
                if (ResearchServices.hooks().onItemCrafted(player, crafting)) {
                    ResearchStateManager.get().syncFor(player);
                    BookVisualStateManager.get().syncFor(player);
                }
            }
        });

        //We use server tick to flush the queue of players that need a book state sync
        TickEvent.ServerTickEvent.Post.BUS.addListener(((TickEvent.ServerTickEvent.Post e) -> {
            ResearchStateManager.get().onServerTickEnd(e.server());
        }));

        //Datagen
        GatherDataEvent.getBus(modBusGroup).addListener(DataGenerators::gatherData);

        //Client stuff. The client code lives in Client so that no client-only class is referenced by this class on a dedicated server.
        if (FMLEnvironment.dist == Dist.CLIENT) {
            Client.register(context);
        }
    }

    public void onCommonSetup(FMLCommonSetupEvent event) {
        Networking.registerMessages();

        RegistryBootstrap.bootstrap();
        DemoRuntimeBookContent.register();

        PlayerInteractEvent.RightClickBlock.BUS.addListener((PlayerInteractEvent.RightClickBlock e) -> {
            var result = LecternIntegration.rightClick(e.getEntity(), e.getLevel(), e.getHand(), e.getHitVec());
            if (result.consumesAction()) {
                e.setCancellationResult(result);
                return true; //true = cancel
            }
            return false;
        });
    }

    public static class Client {
        public static void register(FMLJavaModLoadingContext context) {
            var modBusGroup = context.getModBusGroup();
            FMLClientSetupEvent.getBus(modBusGroup).addListener(Client::onClientSetup);
            RegisterKeyMappingsEvent.BUS.addListener((RegisterKeyMappingsEvent e) -> {
                e.register(ModonomiconKeys.OPEN_ASSOCIATED_ENTRY);
            });
            RegisterClientTooltipComponentFactoriesEvent.BUS.addListener(AssociatedItemTooltipHandler::onRegisterFactories);
            RenderTooltipEvent.GatherComponents.BUS.addListener(AssociatedItemTooltipHandler::onGatherComponents);

            ModelEvent.ModifyBakingResult.BUS.addListener(Client::onModifyBakingResult);
            RegisterPictureInPictureRendererEvent.BUS.addListener(Client::onRegisterPipRenderers);

            //Render multiblock preview HUD (previously done via MixinGui, now via the layered draw system)
            AddGuiOverlayLayersEvent.BUS.addListener((AddGuiOverlayLayersEvent e) -> {
                e.getLayeredDraw().addBelow(ForgeLayeredDraw.PRE_SLEEP_STACK, Modonomicon.loc("multiblock_hud"), ForgeLayeredDraw.BOSS_OVERLAY, (guiGraphics, delta) ->
                        MultiblockPreviewRenderer.onRenderHUD(guiGraphics, delta.getGameTimeDeltaPartialTick(true))
                );
            });

            //Prerender markdown when recipes update (replaces the dead MixinClientPacketListener mixin).
            //Forge discovers mixins via JAR manifest only, which doesn't work for exploded directory mods in dev.
            RecipesUpdatedEvent.BUS.addListener((RecipesUpdatedEvent e) -> {
                BookDataManager.get().onRecipesUpdated(Minecraft.getInstance().level);
            });

            //register client side reload listener that will reset the fallback font to handle locale changes on the fly
            RegisterClientReloadListenersEvent.BUS.addListener((RegisterClientReloadListenersEvent e) -> {
                e.registerReloadListener(BookDataManager.Client.get());
            });

            //Render multiblock preview - Phase 1: Extract render state and Phase 2: Render
            //This must be registered during mod construction (before LevelRenderer is created), because
            //AddFramePassEvent only fires once from the LevelRenderer constructor, which happens before
            //FMLClientSetupEvent. Registering here ensures the frame pass exists when the frame graph is built.
            AddFramePassEvent.BUS.addListener((AddFramePassEvent e) -> {
                e.addPass(Modonomicon.loc("multiblock_preview"), new FramePassManager.PassDefinition() {
                    private LevelTargetBundle bundle;

                    @Override
                    public void extracts(LevelTargetBundle bundle, FramePass pass, LevelRenderState state) {
                        bundle.main = pass.readsAndWrites(bundle.main);
                        this.bundle = bundle;
                    }

                    @Override
                    public void executes(LevelRenderState state) {
                        MultiblockPreviewRenderer.extractRenderState(state);
                        if (MultiblockPreviewRenderer.hasMultiblock) {
                            Client.renderMultiblockPreviewFramePass(this.bundle, state);
                        }
                    }
                });
            });

            RegisterClientCommandsEvent.BUS.addListener((RegisterClientCommandsEvent e) ->
                    CommandRegistry.registerClientCommands(e.getDispatcher())
            );
        }

        public static void onClientSetup(FMLClientSetupEvent event) {
            PageRendererRegistry.registerPageRenderers();
            ScholarshipTriggerPresenterRegistry.registerDefaults();
            ScholarshipEffectPresenterRegistry.registerDefaults();
            ScholarshipCostPresenterRegistry.registerDefaults();
            ScholarshipTooltipPresenterRegistry.registerDefaults();

            TickEvent.ClientTickEvent.Post.BUS.addListener((TickEvent.ClientTickEvent.Post e) -> {
                ClientTicks.endClientTick(Minecraft.getInstance());
            });
            TickEvent.RenderTickEvent.Pre.BUS.addListener((TickEvent.RenderTickEvent.Pre e) -> {
                ClientTicks.renderTickStart(e.timer().getGameTimeDeltaPartialTick(true));
            });
            TickEvent.RenderTickEvent.Post.BUS.addListener((TickEvent.RenderTickEvent.Post e) -> {
                ClientTicks.renderTickEnd();
            });

            //let multiblock preview renderer handle right clicks for anchoring
            PlayerInteractEvent.RightClickBlock.BUS.addListener((PlayerInteractEvent.RightClickBlock e) -> {
                InteractionResult result = MultiblockPreviewRenderer.onPlayerInteract(e.getEntity(), e.getLevel(), e.getHand(), e.getHitVec());
                if (result.consumesAction()) {
                    e.setCancellationResult(result);
                    return true; //true = cancel
                }
                return false;
            });

            //Tick multiblock preview
            TickEvent.ClientTickEvent.Post.BUS.addListener((TickEvent.ClientTickEvent.Post e) -> {
                MultiblockPreviewRenderer.onClientTick(Minecraft.getInstance());
            });

            //register item model properties
            event.enqueueWork(() -> {
                ConditionalItemModelProperties.ID_MAPPER.put(
                        // The registry name
                        Modonomicon.loc("is_book_open"),
                        // The map codec
                        IsBookOpen.MAP_CODEC
                );
            });

        }

        public static void onModifyBakingResult(ModelEvent.ModifyBakingResult event) {
            BookModel.replace(event.getResults().itemStackModels());
        }

        public static void onRegisterPipRenderers(RegisterPictureInPictureRendererEvent event) {
            event.register(
                    new GuiDirectEntryConnectionRenderer()
            );
            event.register(
                    new GuiMultiblockRenderer()
            );
        }

        //Forge does not expose the level's SubmitNodeCollector (NeoForge fires SubmitCustomGeometryEvent,
        //Fabric injects into LevelRenderer.submitFeatures), so the multiblock preview renders into a dedicated
        //feature frame during the frame pass. It uses a separate RenderBuffers/StagedVertexBuffer so its
        //upload()/endDraw() cannot clash with the level's own feature frame.
        private static RenderBuffers multiblockRenderBuffers;
        private static FeatureRenderDispatcher multiblockFeatureDispatcher;

        private static void renderMultiblockPreviewFramePass(LevelTargetBundle bundle, LevelRenderState state) {
            var mc = Minecraft.getInstance();

            var collector = new SubmitNodeStorage();
            MultiblockPreviewRenderer.renderMultiblock(state, collector);

            if (multiblockRenderBuffers == null) {
                multiblockRenderBuffers = new RenderBuffers(0);
            }
            if (multiblockFeatureDispatcher == null) {
                multiblockFeatureDispatcher = new FeatureRenderDispatcher(
                        multiblockRenderBuffers,
                        mc.getModelManager(),
                        mc.getAtlasManager(),
                        mc.font,
                        mc.gameRenderer.gameRenderState()
                );
            }

            //Render into the main target, loading (not clearing) color and depth so the preview
            //depth-tests against the already rendered world. On 26.3 feature phases need an explicit
            //RenderPass, so this runs the same phases renderAllFeatures ran on 26.2 (solid, translucent,
            //translucent-after-terrain, always-on-top), mirroring how LevelRenderer executes them.
            //NB: prepareFrame (which uploads staged vertices via copyToBuffer) must run BEFORE the
            //RenderPass is opened - the encoder rejects buffer copies while a pass is open.
            RenderTarget target = bundle.main.get();
            RenderPassDescriptor descriptor = RenderPassDescriptor.builder(() -> "modonomicon:multiblock_preview")
                    .withColorAttachment(target.getColorTextureView())
                    .withDepthAttachment(target.getDepthTextureView(), OptionalDouble.empty())
                    .build();
            try (FeatureRenderDispatcher.PreparedFrame frame = multiblockFeatureDispatcher.prepareFrame(collector);
                 RenderPass renderPass = RenderSystem.getDevice().createCommandEncoder().createRenderPass(descriptor)) {
                RenderSystem.bindDefaultUniforms(renderPass);
                frame.executeSolid(renderPass);
                frame.executeTranslucent(renderPass);
                frame.executeTranslucentAfterTerrain(renderPass);
                frame.executeAlwaysOnTop(renderPass);
            } finally {
                multiblockRenderBuffers.endFrame();
            }
        }
    }
}
