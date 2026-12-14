/*
 * MIT License
 *
 * Copyright 2020 klikli-dev
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy of this software and
 * associated documentation files (the "Software"), to deal in the Software without restriction, including
 * without limitation the rights to use, copy, modify, merge, publish, distribute, sublicense, and/or sell copies
 * of the Software, and to permit persons to whom the Software is furnished to do so, subject to the following
 * conditions:
 *
 * The above copyright notice and this permission notice shall be included in all copies or substantial
 * portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR IMPLIED,
 * INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY, FITNESS FOR A PARTICULAR
 * PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT HOLDERS BE
 * LIABLE FOR ANY CLAIM, DAMAGES OR OTHER LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT
 * OR OTHERWISE, ARISING FROM, OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR
 * OTHER DEALINGS IN THE SOFTWARE.
 */

package com.klikli_dev.occultism.handlers;

import com.klikli_dev.occultism.Occultism;
import com.klikli_dev.occultism.client.gui.DimensionalBattlefieldScreen;
import com.klikli_dev.occultism.client.gui.DimensionalMineshaftScreen;
import com.klikli_dev.occultism.client.gui.OccultismGuiStyles;
import com.klikli_dev.occultism.client.gui.satchel.RitualSatchelScreen;
import com.klikli_dev.occultism.client.gui.satchel.SatchelScreen;
import com.klikli_dev.occultism.client.gui.spirit.SpiritGui;
import com.klikli_dev.occultism.client.gui.spirit.SpiritTransporterGui;
import com.klikli_dev.occultism.client.gui.storage.StableWormholeGui;
import com.klikli_dev.occultism.client.gui.storage.StorageControllerGui;
import com.klikli_dev.occultism.client.gui.storage.StorageControllerGuiBase;
import com.klikli_dev.occultism.client.gui.storage.StorageRemoteGui;
import com.klikli_dev.occultism.client.gui.tablet.TeleportTabletScreen;
import com.klikli_dev.occultism.client.itemproperties.*;
import com.klikli_dev.occultism.client.model.entity.*;
import com.klikli_dev.occultism.client.render.GoldenSacrificialBowlHUD;
import com.klikli_dev.occultism.client.render.OccultismRenderType;
import com.klikli_dev.occultism.client.render.TeleportTabletHUD;
import com.klikli_dev.occultism.client.render.blockentity.*;
import com.klikli_dev.occultism.client.render.entity.*;
import com.klikli_dev.occultism.client.render.entity.DragonRendering.ThrownSwordRenderer;
import com.klikli_dev.occultism.client.render.entity.MummyFamiliarRenderer.KapowModel;
import com.klikli_dev.occultism.common.capability.FamiliarSettingsData;
import com.klikli_dev.occultism.common.container.satchel.RitualSatchelT1Container;
import com.klikli_dev.occultism.common.container.satchel.RitualSatchelT2Container;
import com.klikli_dev.occultism.common.container.spirit.SpiritContainer;
import com.klikli_dev.occultism.common.container.tablet.TeleportTabletContainer;
import com.klikli_dev.occultism.common.entity.spirit.demonicpartner.husband.DemonicHusbandRenderer;
import com.klikli_dev.occultism.common.entity.spirit.demonicpartner.wife.DemonicWifeRenderer;
import com.klikli_dev.occultism.integration.modonomicon.PageRenderers;
import com.klikli_dev.occultism.registry.OccultismBlockEntities;
import com.klikli_dev.occultism.registry.OccultismContainers;
import com.klikli_dev.occultism.registry.OccultismEntities;
import com.klikli_dev.occultism.registry.OccultismModelLayers;
import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.blaze3d.platform.InputConstants.Type;
import com.mojang.serialization.MapCodec;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.KeyMapping.Category;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.model.object.boat.BoatModel;
import net.minecraft.client.renderer.RenderPassLayouts;
import net.minecraft.client.renderer.blockentity.HangingSignRenderer;
import net.minecraft.client.renderer.blockentity.StandingSignRenderer;
import net.minecraft.client.renderer.entity.*;
import net.minecraft.client.renderer.item.properties.conditional.ConditionalItemModelProperty;
import net.minecraft.client.renderer.item.properties.numeric.RangeSelectItemModelProperty;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Inventory;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent.RegisterLayerDefinitions;
import net.neoforged.neoforge.client.event.*;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.client.event.ScreenEvent.MouseButtonPressed.Pre;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.client.gui.VanillaGuiLayers;
import net.neoforged.neoforge.common.NeoForge;

import java.util.HashMap;
import java.util.Map;

@EventBusSubscriber(modid = Occultism.MODID, value = Dist.CLIENT)
public class ClientSetupEventHandler {
    private static final Identifier HAS_ENTITY_ITEM_MODEL_PROPERTY = Identifier.fromNamespaceAndPath(Occultism.MODID, "has_entity");
    private static final Identifier LINKED_ITEM_MODEL_PROPERTY = Identifier.fromNamespaceAndPath(Occultism.MODID, "linked");
    private static final Identifier SIMULATED_ITEM_MODEL_PROPERTY = Identifier.fromNamespaceAndPath(Occultism.MODID, "simulated");
    private static final Identifier DISTANCE_ITEM_MODEL_PROPERTY = Identifier.fromNamespaceAndPath(Occultism.MODID, "distance");
    private static final Identifier ANGLE_ITEM_MODEL_PROPERTY = Identifier.fromNamespaceAndPath(Occultism.MODID, "angle");

    // Register a custom key category for this mod
    private static final Category OCCULTISM_KEY_CATEGORY = Category.register(Identifier.fromNamespaceAndPath(Occultism.MODID, "category"));

    public static final KeyMapping KEY_BACKPACK = new KeyMapping("key.occultism.backpack", Type.KEYBOARD, InputConstants.KEY_B, OCCULTISM_KEY_CATEGORY);
    public static final KeyMapping KEY_ENDER_BAG = new KeyMapping("key.occultism.ender_bag", Type.KEYBOARD, InputConstants.KEY_V, OCCULTISM_KEY_CATEGORY);
    public static final KeyMapping KEY_STORAGE_REMOTE = new KeyMapping("key.occultism.storage_remote", Type.KEYBOARD, InputConstants.KEY_N, OCCULTISM_KEY_CATEGORY);

    public static Map<EntityType<?>, KeyMapping> keysFamiliars;

    public static void registerConfigScreen(ModContainer modContainer) {
        modContainer.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
    }

    @SubscribeEvent
    public static void onRegisterEntityRendererLayerDefinitions(RegisterLayerDefinitions event) {
        //Register Entity Layers
        event.registerLayerDefinition(OccultismModelLayers.FAMILIAR_BAT, BatFamiliarModel::createBodyLayer);
        event.registerLayerDefinition(OccultismModelLayers.FAMILIAR_DEER, DeerFamiliarModel::createBodyLayer);
        event.registerLayerDefinition(OccultismModelLayers.FAMILIAR_GREEDY, GreedyFamiliarModel::createBodyLayer);
        event.registerLayerDefinition(OccultismModelLayers.FAMILIAR_CTHULHU, CthulhuFamiliarModel::createBodyLayer);
        event.registerLayerDefinition(OccultismModelLayers.FAMILIAR_DRAGON, DragonFamiliarModel::createBodyLayer);
        event.registerLayerDefinition(OccultismModelLayers.FAMILIAR_BLACKSMITH, BlacksmithFamiliarModel::createBodyLayer);
        event.registerLayerDefinition(OccultismModelLayers.FAMILIAR_GUARDIAN, GuardianFamiliarModel::createBodyLayer);
        event.registerLayerDefinition(OccultismModelLayers.FAMILIAR_HEADLESS, HeadlessFamiliarModel::createBodyLayer);
        event.registerLayerDefinition(OccultismModelLayers.FAMILIAR_CHIMERA, ChimeraFamiliarModel::createBodyLayer);
        event.registerLayerDefinition(OccultismModelLayers.FAMILIAR_GOAT, GoatFamiliarModel::createBodyLayer);
        event.registerLayerDefinition(OccultismModelLayers.FAMILIAR_SHUB_NIGGURATH, ShubNiggurathFamiliarModel::createBodyLayer);
        event.registerLayerDefinition(OccultismModelLayers.FAMILIAR_SHUB_NIGGURATH_SPAWN, ShubNiggurathSpawnModel::createBodyLayer);
        event.registerLayerDefinition(OccultismModelLayers.FAMILIAR_BEHOLDER, BeholderFamiliarModel::createBodyLayer);
        event.registerLayerDefinition(OccultismModelLayers.FAMILIAR_FAIRY, FairyFamiliarModel::createBodyLayer);
        event.registerLayerDefinition(OccultismModelLayers.FAMILIAR_MUMMY, MummyFamiliarModel::createBodyLayer);
        event.registerLayerDefinition(OccultismModelLayers.FAMILIAR_BEAVER, BeaverFamiliarModel::createBodyLayer);
        event.registerLayerDefinition(OccultismModelLayers.KAPOW, KapowModel::createBodyLayer);
        event.registerLayerDefinition(OccultismModelLayers.OTHERPLANKS_BOAT, BoatModel::createBoatModel);
        event.registerLayerDefinition(OccultismModelLayers.OTHERPLANKS_BOAT_CHEST, BoatModel::createChestBoatModel);
    }

    public static final DependentDeferredRegister.EntityRenderers ENTITY_RENDERERS =
            DependentDeferredRegister.createEntityRenderers(Occultism.MODID);
    public static final DependentDeferredRegister.BlockEntityRenderers BLOCK_ENTITY_RENDERERS =
            DependentDeferredRegister.createBlockEntityRenderers(Occultism.MODID);
    public static final DependentDeferredRegister.MenuScreen MENU_SCREENS =
            DependentDeferredRegister.createMenuScreens(Occultism.MODID);
    public static final DeferredRegister<MapCodec<? extends ConditionalItemModelProperty>> CONDITIONAL_ITEM_MODEL_PROPERTIES =
            DeferredRegister.create(ClientRegistries.CONDITIONAL_ITEM_MODEL_PROPERTY_TYPE, Occultism.MODID);
    public static final DeferredRegister<MapCodec<? extends RangeSelectItemModelProperty>> RANGE_SELECT_ITEM_MODEL_PROPERTIES =
            DeferredRegister.create(ClientRegistries.RANGE_SELECT_ITEM_MODEL_PROPERTY_TYPE, Occultism.MODID);

    static {
        //Register Entity Renderers
        ENTITY_RENDERERS.registerRenderer(OccultismEntities.FOLIOT, FoliotRenderer::new);
        ENTITY_RENDERERS.registerRenderer(OccultismEntities.DJINNI, DjinniRenderer::new);
        ENTITY_RENDERERS.registerRenderer(OccultismEntities.AFRIT, AfritRenderer::new);
        ENTITY_RENDERERS.registerRenderer(OccultismEntities.AFRIT_UNBOUND, AfritUnboundRenderer::new);
        ENTITY_RENDERERS.registerRenderer(OccultismEntities.MARID, MaridRenderer::new);
        ENTITY_RENDERERS.registerRenderer(OccultismEntities.MARID_UNBOUND, MaridUnboundRenderer::new);
        ENTITY_RENDERERS.registerRenderer(OccultismEntities.WONDERING_TRADER, WonderingTraderRenderer::new);
        ENTITY_RENDERERS.registerRenderer(OccultismEntities.GREEDY_FAMILIAR, GreedyFamiliarRenderer::new);
        ENTITY_RENDERERS.registerRenderer(OccultismEntities.BAT_FAMILIAR, BatFamiliarRenderer::new);
        ENTITY_RENDERERS.registerRenderer(OccultismEntities.DEER_FAMILIAR, DeerFamiliarRenderer::new);
        ENTITY_RENDERERS.registerRenderer(OccultismEntities.CTHULHU_FAMILIAR, CthulhuFamiliarRenderer::new);
        ENTITY_RENDERERS.registerRenderer(OccultismEntities.DEVIL_FAMILIAR, DevilFamiliarRenderer::new);
        ENTITY_RENDERERS.registerRenderer(OccultismEntities.DRAGON_FAMILIAR, DragonFamiliarRenderer::new);
        ENTITY_RENDERERS.registerRenderer(OccultismEntities.BLACKSMITH_FAMILIAR, BlacksmithFamiliarRenderer::new);
        ENTITY_RENDERERS.registerRenderer(OccultismEntities.GUARDIAN_FAMILIAR, GuardianFamiliarRenderer::new);
        ENTITY_RENDERERS.registerRenderer(OccultismEntities.HEADLESS_FAMILIAR, HeadlessFamiliarRenderer::new);
        ENTITY_RENDERERS.registerRenderer(OccultismEntities.THROWN_SWORD, ThrownSwordRenderer::new);
        ENTITY_RENDERERS.registerRenderer(OccultismEntities.CHIMERA_FAMILIAR, ChimeraFamiliarRenderer::new);
        ENTITY_RENDERERS.registerRenderer(OccultismEntities.SHUB_NIGGURATH_FAMILIAR, ShubNiggurathFamiliarRenderer::new);
        ENTITY_RENDERERS.registerRenderer(OccultismEntities.BEHOLDER_FAMILIAR, BeholderFamiliarRenderer::new);
        ENTITY_RENDERERS.registerRenderer(OccultismEntities.FAIRY_FAMILIAR, FairyFamiliarRenderer::new);
        ENTITY_RENDERERS.registerRenderer(OccultismEntities.MUMMY_FAMILIAR, MummyFamiliarRenderer::new);
        ENTITY_RENDERERS.registerRenderer(OccultismEntities.BEAVER_FAMILIAR, BeaverFamiliarRenderer::new);
        ENTITY_RENDERERS.registerRenderer(OccultismEntities.GOAT_FAMILIAR, GoatFamiliarRenderer::new);
        ENTITY_RENDERERS.registerRenderer(OccultismEntities.SHUB_NIGGURATH_SPAWN, ShubNiggurathSpawnRenderer::new);
        ENTITY_RENDERERS.registerRenderer(OccultismEntities.IESNIUM_GOLEM, IesniumGolemRenderer::new);
        ENTITY_RENDERERS.registerRenderer(OccultismEntities.POSSESSED_ENDERMITE, EndermiteRenderer::new);
        ENTITY_RENDERERS.registerRenderer(OccultismEntities.POSSESSED_SKELETON, SkeletonRenderer::new);
        ENTITY_RENDERERS.registerRenderer(OccultismEntities.POSSESSED_ENDERMAN, EndermanRenderer::new);
        ENTITY_RENDERERS.registerRenderer(OccultismEntities.POSSESSED_GHAST, GhastRenderer::new);
        ENTITY_RENDERERS.registerRenderer(OccultismEntities.POSSESSED_PHANTOM, PhantomRenderer::new);
        ENTITY_RENDERERS.registerRenderer(OccultismEntities.POSSESSED_WEAK_SHULKER, ShulkerRenderer::new);
        ENTITY_RENDERERS.registerRenderer(OccultismEntities.POSSESSED_SHULKER, ShulkerRenderer::new);
        ENTITY_RENDERERS.registerRenderer(OccultismEntities.POSSESSED_ELDER_GUARDIAN, ElderGuardianRenderer::new);
        ENTITY_RENDERERS.registerRenderer(OccultismEntities.POSSESSED_WARDEN, WardenRenderer::new);
        ENTITY_RENDERERS.registerRenderer(OccultismEntities.POSSESSED_HOGLIN, HoglinRenderer::new);
        ENTITY_RENDERERS.registerRenderer(OccultismEntities.POSSESSED_WITCH, WitchRenderer::new);
        ENTITY_RENDERERS.registerRenderer(OccultismEntities.POSSESSED_BLAZE, BlazeRenderer::new);
        ENTITY_RENDERERS.registerRenderer(OccultismEntities.POSSESSED_ZOMBIFIED_PIGLIN, PossessedZombifiedPiglinRenderer::new);
        ENTITY_RENDERERS.registerRenderer(OccultismEntities.POSSESSED_GUARDIAN, GuardianRenderer::new);
        ENTITY_RENDERERS.registerRenderer(OccultismEntities.POSSESSED_BEE, BeeRenderer::new);
        ENTITY_RENDERERS.registerRenderer(OccultismEntities.GOAT_OF_MERCY, GoatRenderer::new);
        ENTITY_RENDERERS.registerRenderer(OccultismEntities.WILD_HUNT_SKELETON, SkeletonRenderer::new);
        ENTITY_RENDERERS.registerRenderer(OccultismEntities.WILD_HUNT_WITHER_SKELETON, WitherSkeletonRenderer::new);
        ENTITY_RENDERERS.registerRenderer(OccultismEntities.DRIKWING_FAMILIAR, DrikwingRenderer::new);
        ENTITY_RENDERERS.registerRenderer(OccultismEntities.WINGNIS_FAMILIAR, WingnisRenderer::new);

        ENTITY_RENDERERS.registerRenderer(OccultismEntities.WILD_HORDE_HUSK, HuskRenderer::new);
        ENTITY_RENDERERS.registerRenderer(OccultismEntities.WILD_HORDE_PARCHED, ParchedRenderer::new);
        ENTITY_RENDERERS.registerRenderer(OccultismEntities.WILD_HORDE_DROWNED, DrownedRenderer::new);
        ENTITY_RENDERERS.registerRenderer(OccultismEntities.WILD_HORDE_CREEPER, CreeperRenderer::new);
        ENTITY_RENDERERS.registerRenderer(OccultismEntities.WILD_HORDE_SILVERFISH, SilverfishRenderer::new);
        ENTITY_RENDERERS.registerRenderer(OccultismEntities.POSSESSED_WEAK_BREEZE, BreezeRenderer::new);
        ENTITY_RENDERERS.registerRenderer(OccultismEntities.POSSESSED_BREEZE, BreezeRenderer::new);
        ENTITY_RENDERERS.registerRenderer(OccultismEntities.POSSESSED_STRONG_BREEZE, BreezeRenderer::new);
        ENTITY_RENDERERS.registerRenderer(OccultismEntities.POSSESSED_EVOKER, EvokerRenderer::new);

        ENTITY_RENDERERS.registerRenderer(OccultismEntities.WILD_ZOMBIE, ZombieRenderer::new);
        ENTITY_RENDERERS.registerRenderer(OccultismEntities.WILD_SKELETON, SkeletonRenderer::new);
        ENTITY_RENDERERS.registerRenderer(OccultismEntities.WILD_SILVERFISH, SilverfishRenderer::new);
        ENTITY_RENDERERS.registerRenderer(OccultismEntities.WILD_SPIDER, SpiderRenderer::new);
        ENTITY_RENDERERS.registerRenderer(OccultismEntities.WILD_BOGGED, BoggedRenderer::new);
        ENTITY_RENDERERS.registerRenderer(OccultismEntities.WILD_SLIME, SlimeRenderer::new);
        ENTITY_RENDERERS.registerRenderer(OccultismEntities.WILD_HUSK, HuskRenderer::new);
        ENTITY_RENDERERS.registerRenderer(OccultismEntities.WILD_STRAY, StrayRenderer::new);
        ENTITY_RENDERERS.registerRenderer(OccultismEntities.WILD_CAVE_SPIDER, CaveSpiderRenderer::new);

        ENTITY_RENDERERS.registerRenderer(OccultismEntities.DEMONIC_WIFE, DemonicWifeRenderer::new);
        ENTITY_RENDERERS.registerRenderer(OccultismEntities.DEMONIC_HUSBAND, DemonicHusbandRenderer::new);

        ENTITY_RENDERERS.registerRenderer(OccultismEntities.OTHERPLANKS_BOAT, context -> new BoatRenderer(context, OccultismModelLayers.OTHERPLANKS_BOAT));
        ENTITY_RENDERERS.registerRenderer(OccultismEntities.OTHERPLANKS_BOAT_CHEST, context -> new BoatRenderer(context, OccultismModelLayers.OTHERPLANKS_BOAT_CHEST));

        //Register Block Entity Renderers
        BLOCK_ENTITY_RENDERERS.registerRenderer(OccultismBlockEntities.STORAGE_CONTROLLER, StorageControllerGeoRenderer::new);
        BLOCK_ENTITY_RENDERERS.registerRenderer(OccultismBlockEntities.SACRIFICIAL_BOWL, SacrificialBowlRenderer::new);
        BLOCK_ENTITY_RENDERERS.registerRenderer(OccultismBlockEntities.GOLDEN_SACRIFICIAL_BOWL, GoldenSacrificialBowlRenderer::new);
        BLOCK_ENTITY_RENDERERS.registerRenderer(OccultismBlockEntities.RITUAL_CATCHER, RitualCatcherRenderer::new);
        BLOCK_ENTITY_RENDERERS.registerRenderer(OccultismBlockEntities.ENTITY_WORMHOLE, EntityWormholeRenderer::new);
        // Use vanilla sign renderers for custom sign types
        BLOCK_ENTITY_RENDERERS.registerRenderer(OccultismBlockEntities.OTHERPLANKS_SIGN, StandingSignRenderer::new);
        BLOCK_ENTITY_RENDERERS.registerRenderer(OccultismBlockEntities.OTHERPLANKS_HANGING_SIGN, HangingSignRenderer::new);

        //Register Menu Screens
        MENU_SCREENS.registerScreen(OccultismContainers.STORAGE_CONTROLLER, StorageControllerGui::new);
        MENU_SCREENS.registerScreen(OccultismContainers.STABLE_WORMHOLE, StableWormholeGui::new);
        MENU_SCREENS.registerScreen(OccultismContainers.STORAGE_REMOTE, StorageRemoteGui::new);
        MENU_SCREENS.registerScreen(OccultismContainers.SPIRIT, (SpiritContainer menu, Inventory inv, Component title) -> new SpiritGui<>(menu, inv, title));
        MENU_SCREENS.registerScreen(OccultismContainers.SPIRIT_TRANSPORTER, SpiritTransporterGui::new);
        MENU_SCREENS.registerScreen(OccultismContainers.OTHERWORLD_MINER, DimensionalMineshaftScreen::new);
        MENU_SCREENS.registerScreen(OccultismContainers.OTHERWORLD_BUTCHER, DimensionalBattlefieldScreen::new);
        MENU_SCREENS.registerScreen(OccultismContainers.SATCHEL, SatchelScreen::new);
        MENU_SCREENS.registerScreen(OccultismContainers.RITUAL_SATCHEL_T1, (RitualSatchelT1Container menu, Inventory inv, Component title) -> new RitualSatchelScreen<>(menu, inv, title));
        MENU_SCREENS.registerScreen(OccultismContainers.RITUAL_SATCHEL_T2, (RitualSatchelT2Container menu, Inventory inv, Component title) -> new RitualSatchelScreen<>(menu, inv, title));
        MENU_SCREENS.registerScreen(OccultismContainers.TELEPORT_TABLET, (TeleportTabletContainer menu, Inventory inv, Component title) -> new TeleportTabletScreen<>(menu, inv, title));

        //Register Item Model Properties
        CONDITIONAL_ITEM_MODEL_PROPERTIES.register("has_entity", () -> SoulGemItemPropertyGetter.MAP_CODEC);
        CONDITIONAL_ITEM_MODEL_PROPERTIES.register("linked", () -> StorageRemoteItemPropertyGetter.MAP_CODEC);
        CONDITIONAL_ITEM_MODEL_PROPERTIES.register("simulated", () -> OtherworldBlockItemPropertyGetter.MAP_CODEC);
        RANGE_SELECT_ITEM_MODEL_PROPERTIES.register("distance", () -> DivinationDistanceItemPropertyGetter.MAP_CODEC);
        RANGE_SELECT_ITEM_MODEL_PROPERTIES.register("angle", () -> VitalityCompassItemPropertyGetter.MAP_CODEC);
    }

    @SubscribeEvent
    public static void onRegisterKeyMappings(RegisterKeyMappingsEvent event) {
        event.register(KEY_BACKPACK);
        event.register(KEY_ENDER_BAG);
        event.register(KEY_STORAGE_REMOTE);

        keysFamiliars = new HashMap<>();
        for (EntityType<?> familiar : FamiliarSettingsData.getFamiliars()) {
            // NB: never hardcode -1 as the default here. -1 was InputConstants.UNKNOWN on older versions,
            // but since 26.3 UNKNOWN is 0 and KeyMapping.setAll() indexes the SDL keyboard state buffer
            // without a bounds check, so any out-of-range value crashes the game on world join.
            KeyMapping kb = new KeyMapping("key.occultism.familiar." + BuiltInRegistries.ENTITY_TYPE.getKey(familiar).getPath(), Type.KEYBOARD, InputConstants.UNKNOWN.getValue(), OCCULTISM_KEY_CATEGORY);
            keysFamiliars.put(familiar, kb);
            event.register(kb);
        }
    }

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        // options.txt from older versions (and 1.258.x) may still hold the pre-26.3 unknown value -1
        // for these keys. Vanilla re-applies stored values without validation after registration,
        // and -1 crashes KeyMapping.setAll(), so reset any out-of-range bindings back to unbound.
        // This runs before the main menu, i.e. before setAll() can ever observe the stale values.
        if (keysFamiliars != null) {
            for (KeyMapping kb : keysFamiliars.values()) {
                if (kb.getKey().getValue() < 0)
                    kb.setKey(InputConstants.UNKNOWN);
            }
        }

        TooltipHandler.registerNamespaceToListenTo(Occultism.MODID);
        OccultismGuiStyles.register();

        //Register client side event handlers
        NeoForge.EVENT_BUS.register(Occultism.SELECTED_BLOCK_RENDERER);
        NeoForge.EVENT_BUS.register(Occultism.THIRD_EYE_EFFECT_RENDERER);
        NeoForge.EVENT_BUS.addListener((Pre e) -> StorageControllerGuiBase.onScreenMouseClickedPre(e));

        PageRenderers.onClientSetup(event);

        Occultism.LOGGER.debug("Registered Overlays");

        Occultism.LOGGER.info("Client setup complete.");
    }

    public static void onRegisterRenderPipelines(RegisterRenderPipelinesEvent event) {
        event.registerStaticPipeline(OccultismRenderType.OVERLAY_LINES_NO_DEPTH_PIPELINE, RenderPassLayouts.COLOR_DEPTH);
    }

    @SubscribeEvent
    public static void onRegisterGuiOverlays(RegisterGuiLayersEvent event) {
        event.registerAboveAll(Identifier.fromNamespaceAndPath(Occultism.MODID, "third_eye"), Occultism.THIRD_EYE_EFFECT_RENDERER);
        event.registerAbove(VanillaGuiLayers.HOTBAR, Identifier.fromNamespaceAndPath("occultism", "golden_sacrificial_bow_hud"), GoldenSacrificialBowlHUD.get());
        event.registerAbove(VanillaGuiLayers.HOTBAR, Identifier.fromNamespaceAndPath("occultism", "teleport_tablet_hud"), TeleportTabletHUD.get());
    }
}
