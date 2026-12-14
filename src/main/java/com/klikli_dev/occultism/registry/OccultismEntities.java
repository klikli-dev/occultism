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
package com.klikli_dev.occultism.registry;
import com.klikli_dev.occultism.Occultism;
import com.klikli_dev.occultism.common.entity.familiar.*;
import com.klikli_dev.occultism.common.entity.possessed.*;
import com.klikli_dev.occultism.common.entity.possessed.horde.*;
import com.klikli_dev.occultism.common.entity.spirit.*;
import com.klikli_dev.occultism.common.entity.spirit.demonicpartner.husband.DemonicHusband;
import com.klikli_dev.occultism.common.entity.spirit.demonicpartner.wife.DemonicWife;
import com.klikli_dev.occultism.common.entity.spirit.wonderingtrader.WonderingTraderEntity;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityType.Builder;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.vehicle.boat.Boat;
import net.minecraft.world.entity.vehicle.boat.ChestBoat;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.common.util.Lazy;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class OccultismEntities {
    public static final DeferredRegister<EntityType<?>> ENTITIES = DeferredRegister.create(BuiltInRegistries.ENTITY_TYPE,
            Occultism.MODID);
    public static final Lazy<EntityType<FoliotEntity>> FOLIOT_TYPE =
            Lazy.of(() -> Builder.of(FoliotEntity::new, MobCategory.CREATURE)
                    .sized(0.5f, 1.4f)
                    .clientTrackingRange(8)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(Occultism.MODID, "foliot"))));
    public static final Lazy<EntityType<DjinniEntity>> DJINNI_TYPE =
            Lazy.of(() -> Builder.of(DjinniEntity::new, MobCategory.CREATURE)
                    .sized(1.0f, 2.4f)
                    .clientTrackingRange(8)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(Occultism.MODID, "djinni"))));
    public static final Lazy<EntityType<AfritEntity>> AFRIT_TYPE =
            Lazy.of(() -> Builder.of((EntityType<AfritEntity> t, Level l) -> new AfritEntity(t, l), MobCategory.CREATURE)
                    .fireImmune()
                    .sized(1.0f, 2.4f)
                    .clientTrackingRange(8)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(Occultism.MODID, "afrit"))));
    public static final Lazy<EntityType<AfritUnboundEntity>> AFRIT_UNBOUND_TYPE =
            Lazy.of(() -> Builder.of(AfritUnboundEntity::new, MobCategory.CREATURE)
                    .fireImmune()
                    .sized(1.0f, 2.4f)
                    .clientTrackingRange(8)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(Occultism.MODID, "afrit_unbound"))));
    public static final Lazy<EntityType<MaridEntity>> MARID_TYPE =
            Lazy.of(() -> Builder.of(MaridEntity::new, MobCategory.CREATURE)
                    .sized(1.0f, 2.4f)
                    .clientTrackingRange(8)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(Occultism.MODID, "marid"))));
    public static final Lazy<EntityType<MaridUnboundEntity>> MARID_UNBOUND_TYPE =
            Lazy.of(() -> Builder.of(MaridUnboundEntity::new, MobCategory.CREATURE)
                    .sized(1.0f, 2.4f)
                    .clientTrackingRange(16)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(Occultism.MODID, "marid_unbound"))));
    public static final Lazy<EntityType<WonderingTraderEntity>> WONDERING_TRADER_TYPE =
            Lazy.of(() -> Builder.of(WonderingTraderEntity::new, MobCategory.CREATURE)
                    .sized(0.6f, 1.9f)
                    .clientTrackingRange(16)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(Occultism.MODID, "wondering_trader"))));
    public static final Lazy<EntityType<PossessedEndermiteEntity>> POSSESSED_ENDERMITE_TYPE =
            Lazy.of(() -> Builder.of(PossessedEndermiteEntity::new, MobCategory.MONSTER)
                    .sized(0.4F, 0.3F)
                    .clientTrackingRange(8)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(Occultism.MODID, "possessed_endermite"))));
    public static final Lazy<EntityType<PossessedSkeletonEntity>> POSSESSED_SKELETON_TYPE =
            Lazy.of(() -> Builder.of(PossessedSkeletonEntity::new, MobCategory.MONSTER)
                    .sized(0.6F, 1.99F)
                    .clientTrackingRange(8)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(Occultism.MODID, "possessed_skeleton"))));
    public static final Lazy<EntityType<PossessedEndermanEntity>> POSSESSED_ENDERMAN_TYPE =
            Lazy.of(() -> Builder.of(PossessedEndermanEntity::new, MobCategory.MONSTER)
                    .sized(0.6F, 2.9F)
                    .clientTrackingRange(8)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(Occultism.MODID, "possessed_enderman"))));
    public static final Lazy<EntityType<PossessedGhastEntity>> POSSESSED_GHAST_TYPE =
            Lazy.of(() -> Builder.of(PossessedGhastEntity::new, MobCategory.MONSTER)
                    .fireImmune()
                    .sized(4.0F, 4.0F)
                    .clientTrackingRange(10)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(Occultism.MODID, "possessed_ghast"))));
    public static final Lazy<EntityType<PossessedPhantomEntity>> POSSESSED_PHANTOM_TYPE =
            Lazy.of(() -> Builder.of(PossessedPhantomEntity::new, MobCategory.MONSTER)
                    .fireImmune()
                    .sized(0.9F, 0.5F)
                    .clientTrackingRange(16)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(Occultism.MODID, "possessed_phantom"))));
    public static final Lazy<EntityType<PossessedWeakShulkerEntity>> POSSESSED_WEAK_SHULKER_TYPE =
            Lazy.of(() -> Builder.of(PossessedWeakShulkerEntity::new, MobCategory.MONSTER)
                    .fireImmune()
                    .sized(1F, 1F)
                    .clientTrackingRange(8)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(Occultism.MODID, "possessed_weak_shulker"))));
    public static final Lazy<EntityType<PossessedShulkerEntity>> POSSESSED_SHULKER_TYPE =
            Lazy.of(() -> Builder.of(PossessedShulkerEntity::new, MobCategory.MONSTER)
                    .fireImmune()
                    .sized(1F, 1F)
                    .clientTrackingRange(8)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(Occultism.MODID, "possessed_shulker"))));
    public static final Lazy<EntityType<PossessedElderGuardianEntity>> POSSESSED_ELDER_GUARDIAN_TYPE =
            Lazy.of(() -> Builder.of(PossessedElderGuardianEntity::new, MobCategory.MONSTER)
                    .fireImmune()
                    .sized(2F, 2F)
                    .clientTrackingRange(24)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(Occultism.MODID, "possessed_elder_guardian"))));
    public static final Lazy<EntityType<PossessedWardenEntity>> POSSESSED_WARDEN_TYPE =
            Lazy.of(() -> Builder.of(PossessedWardenEntity::new, MobCategory.MONSTER)
                    .sized(0.9F, 2.9F)
                    .fireImmune()
                    .clientTrackingRange(48)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(Occultism.MODID, "possessed_warden"))));
    public static final Lazy<EntityType<PossessedHoglinEntity>> POSSESSED_HOGLIN_TYPE =
            Lazy.of(() -> Builder.of(PossessedHoglinEntity::new, MobCategory.MONSTER)
                    .sized(1.88F, 1.88F)
                    .fireImmune()
                    .clientTrackingRange(24)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(Occultism.MODID, "possessed_hoglin"))));
    public static final Lazy<EntityType<PossessedWitchEntity>> POSSESSED_WITCH_TYPE =
            Lazy.of(() -> Builder.of(PossessedWitchEntity::new, MobCategory.MONSTER)
                    .sized(0.9F, 1.95F)
                    .fireImmune()
                    .clientTrackingRange(16)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(Occultism.MODID, "possessed_witch"))));
    public static final Lazy<EntityType<PossessedBlazeEntity>> POSSESSED_BLAZE_TYPE =
            Lazy.of(() -> Builder.of(PossessedBlazeEntity::new, MobCategory.MONSTER)
                    .sized(0.6F, 1.8F)
                    .fireImmune()
                    .clientTrackingRange(48)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(Occultism.MODID, "possessed_blaze"))));
    public static final Lazy<EntityType<PossessedZombifiedPiglinEntity>> POSSESSED_ZOMBIFIED_PIGLIN_TYPE =
            Lazy.of(() -> Builder.of(PossessedZombifiedPiglinEntity::new, MobCategory.MONSTER)
                    .sized(0.6F, 1.95F)
                    .fireImmune()
                    .clientTrackingRange(32)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(Occultism.MODID, "possessed_zombified_piglin"))));
    public static final Lazy<EntityType<PossessedGuardianEntity>> POSSESSED_GUARDIAN_TYPE =
            Lazy.of(() -> Builder.of(PossessedGuardianEntity::new, MobCategory.MONSTER)
                    .sized(0.85F, 0.85F)
                    .clientTrackingRange(64)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(Occultism.MODID, "possessed_guardian"))));
    public static final Lazy<EntityType<PossessedBeeEntity>> POSSESSED_BEE_TYPE =
            Lazy.of(() -> Builder.of(PossessedBeeEntity::new, MobCategory.MONSTER)
                    .sized(0.7F, 0.6F)
                    .clientTrackingRange(48)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(Occultism.MODID, "possessed_bee"))));
    public static final Lazy<EntityType<GoatOfMercyEntity>> GOAT_OF_MERCY_TYPE =
            Lazy.of(() -> Builder.of(GoatOfMercyEntity::new, MobCategory.CREATURE)
                    .sized(0.9F, 1.3F)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(Occultism.MODID, "mercy_goat"))));
    public static final Lazy<EntityType<WildHuntSkeletonEntity>> WILD_HUNT_SKELETON_TYPE =
            Lazy.of(() -> Builder.of(WildHuntSkeletonEntity::new, MobCategory.MONSTER)
                    .sized(0.6F, 2.9F)
                    .clientTrackingRange(8)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(Occultism.MODID, "wild_hunt_skeleton"))));
    public static final Lazy<EntityType<WildHuntWitherSkeletonEntity>> WILD_HUNT_WITHER_SKELETON_TYPE =
            Lazy.of(() -> Builder.of(WildHuntWitherSkeletonEntity::new, MobCategory.MONSTER)
                    .sized(0.6F, 2.9F)
                    .clientTrackingRange(8)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(Occultism.MODID, "wild_hunt_wither_skeleton"))));
    public static final Lazy<EntityType<WildHordeHuskEntity>> WILD_HORDE_HUSK_TYPE =
            Lazy.of(() -> Builder.of(WildHordeHuskEntity::new, MobCategory.MONSTER)
                    .sized(0.6F, 1.95F)
                    .clientTrackingRange(8)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(Occultism.MODID, "wild_horde_husk"))));
    public static final Lazy<EntityType<WildHordeParchedEntity>> WILD_HORDE_PARCHED_TYPE =
            Lazy.of(() -> Builder.of(WildHordeParchedEntity::new, MobCategory.MONSTER)
                    .sized(0.6F, 1.99F)
                    .clientTrackingRange(12)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(Occultism.MODID, "wild_horde_parched"))));
    public static final Lazy<EntityType<WildHordeDrownedEntity>> WILD_HORDE_DROWNED_TYPE =
            Lazy.of(() -> Builder.of(WildHordeDrownedEntity::new, MobCategory.MONSTER)
                    .sized(0.6F, 1.95F)
                    .clientTrackingRange(8)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(Occultism.MODID, "wild_horde_drowned"))));
    public static final Lazy<EntityType<WildHordeCreeperEntity>> WILD_HORDE_CREEPER_TYPE =
            Lazy.of(() -> Builder.of(WildHordeCreeperEntity::new, MobCategory.MONSTER)
                    .sized(0.6F, 1.7F)
                    .clientTrackingRange(8)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(Occultism.MODID, "wild_horde_creeper"))));
    public static final Lazy<EntityType<WildHordeSilverfishEntity>> WILD_HORDE_SILVERFISH_TYPE =
            Lazy.of(() -> Builder.of(WildHordeSilverfishEntity::new, MobCategory.MONSTER)
                    .sized(0.4F, 0.3F)
                    .clientTrackingRange(16)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(Occultism.MODID, "wild_horde_silverfish"))));
    public static final Lazy<EntityType<PossessedWeakBreezeEntity>> POSSESSED_WEAK_BREEZE_TYPE =
            Lazy.of(() -> Builder.of(PossessedWeakBreezeEntity::new, MobCategory.MONSTER)
                    .sized(0.6F, 1.77F)
                    .clientTrackingRange(32)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(Occultism.MODID, "possessed_weak_breeze"))));
    public static final Lazy<EntityType<PossessedBreezeEntity>> POSSESSED_BREEZE_TYPE =
            Lazy.of(() -> Builder.of(PossessedBreezeEntity::new, MobCategory.MONSTER)
                    .fireImmune()
                    .sized(0.6F, 1.77F)
                    .clientTrackingRange(32)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(Occultism.MODID, "possessed_breeze"))));
    public static final Lazy<EntityType<PossessedStrongBreezeEntity>> POSSESSED_STRONG_BREEZE_TYPE =
            Lazy.of(() -> Builder.of(PossessedStrongBreezeEntity::new, MobCategory.MONSTER)
                    .fireImmune()
                    .sized(0.6F, 1.77F)
                    .clientTrackingRange(32)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(Occultism.MODID, "possessed_strong_breeze"))));
    public static final Lazy<EntityType<WildZombieEntity>> WILD_ZOMBIE_TYPE =
            Lazy.of(() -> Builder.of(WildZombieEntity::new, MobCategory.MONSTER)
                    .sized(0.6F, 1.95F)
                    .clientTrackingRange(32)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(Occultism.MODID, "wild_zombie"))));
    public static final Lazy<EntityType<WildSkeletonEntity>> WILD_SKELETON_TYPE =
            Lazy.of(() -> Builder.of(WildSkeletonEntity::new, MobCategory.MONSTER)
                    .sized(0.6F, 1.99F)
                    .clientTrackingRange(32)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(Occultism.MODID, "wild_skeleton"))));
    public static final Lazy<EntityType<WildSilverfishEntity>> WILD_SILVERFISH_TYPE =
            Lazy.of(() -> Builder.of(WildSilverfishEntity::new, MobCategory.MONSTER)
                    .sized(0.4F, 0.3F)
                    .clientTrackingRange(32)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(Occultism.MODID, "wild_silverfish"))));
    public static final Lazy<EntityType<WildSpiderEntity>> WILD_SPIDER_TYPE =
            Lazy.of(() -> Builder.of(WildSpiderEntity::new, MobCategory.MONSTER)
                    .sized(0.9F, 1.4F)
                    .clientTrackingRange(32)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(Occultism.MODID, "wild_spider"))));
    public static final Lazy<EntityType<WildBoggedEntity>> WILD_BOGGED_TYPE =
            Lazy.of(() -> Builder.of(WildBoggedEntity::new, MobCategory.MONSTER)
                    .sized(0.6F, 1.99F)
                    .clientTrackingRange(32)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(Occultism.MODID, "wild_bogged"))));
    public static final Lazy<EntityType<WildSlimeEntity>> WILD_SLIME_TYPE =
            Lazy.of(() -> Builder.of(WildSlimeEntity::new, MobCategory.MONSTER)
                    .sized(0.5F, 0.5F)
                    .clientTrackingRange(32)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(Occultism.MODID, "wild_slime"))));
    public static final Lazy<EntityType<WildHuskEntity>> WILD_HUSK_TYPE =
            Lazy.of(() -> Builder.of(WildHuskEntity::new, MobCategory.MONSTER)
                    .sized(0.6F, 1.95F)
                    .clientTrackingRange(32)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(Occultism.MODID, "wild_husk"))));
    public static final Lazy<EntityType<WildStrayEntity>> WILD_STRAY_TYPE =
            Lazy.of(() -> Builder.of(WildStrayEntity::new, MobCategory.MONSTER)
                    .sized(0.6F, 1.99F)
                    .clientTrackingRange(32)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(Occultism.MODID, "wild_stray"))));
    public static final Lazy<EntityType<WildCaveSpiderEntity>> WILD_CAVE_SPIDER_TYPE =
            Lazy.of(() -> Builder.of(WildCaveSpiderEntity::new, MobCategory.MONSTER)
                    .sized(0.5F, 0.7F)
                    .clientTrackingRange(32)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(Occultism.MODID, "wild_cave_spider"))));
    public static final Lazy<EntityType<PossessedEvokerEntity>> POSSESSED_EVOKER_TYPE =
            Lazy.of(() -> Builder.of(PossessedEvokerEntity::new, MobCategory.MONSTER)
                    .sized(0.6F, 1.95F)
                    .clientTrackingRange(32)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(Occultism.MODID, "possessed_evoker"))));
    public static final Lazy<EntityType<GreedyFamiliarEntity>> GREEDY_FAMILIAR_TYPE =
            Lazy.of(() -> Builder.of(GreedyFamiliarEntity::new, MobCategory.CREATURE)
                    .sized(0.5F, 0.9F)
                    .clientTrackingRange(8)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(Occultism.MODID, "greedy_familiar"))));
    public static final Lazy<EntityType<BatFamiliarEntity>> BAT_FAMILIAR_TYPE =
            Lazy.of(() -> Builder.of(BatFamiliarEntity::new, MobCategory.CREATURE)
                    .sized(0.5F, 0.9F)
                    .clientTrackingRange(8)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(Occultism.MODID, "bat_familiar"))));
    public static final Lazy<EntityType<DeerFamiliarEntity>> DEER_FAMILIAR_TYPE =
            Lazy.of(() -> Builder.of(DeerFamiliarEntity::new, MobCategory.CREATURE)
                    .sized(0.6F, 1.0F)
                    .clientTrackingRange(8)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(Occultism.MODID, "deer_familiar"))));
    public static final Lazy<EntityType<CthulhuFamiliarEntity>> CTHULHU_FAMILIAR_TYPE =
            Lazy.of(() -> Builder.of(CthulhuFamiliarEntity::new, MobCategory.CREATURE)
                    .sized(0.6F, 1.0F)
                    .clientTrackingRange(8)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(Occultism.MODID, "cthulhu_familiar"))));
    public static final Lazy<EntityType<DevilFamiliarEntity>> DEVIL_FAMILIAR_TYPE =
            Lazy.of(() -> Builder.of(DevilFamiliarEntity::new, MobCategory.CREATURE)
                    .sized(0.8F, 1.8F)
                    .fireImmune()
                    .clientTrackingRange(8)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(Occultism.MODID, "devil_familiar"))));
    public static final Lazy<EntityType<DragonFamiliarEntity>> DRAGON_FAMILIAR_TYPE =
            Lazy.of(() -> Builder.of(DragonFamiliarEntity::new, MobCategory.CREATURE)
                    .sized(1F, 0.8F)
                    .clientTrackingRange(8)
                    .fireImmune()
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(Occultism.MODID, "dragon_familiar"))));
    public static final Lazy<EntityType<BlacksmithFamiliarEntity>> BLACKSMITH_FAMILIAR_TYPE =
            Lazy.of(() -> Builder.of(BlacksmithFamiliarEntity::new, MobCategory.CREATURE)
                    .sized(0.65F, 1F)
                    .clientTrackingRange(8)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(Occultism.MODID, "blacksmith_familiar"))));
    public static final Lazy<EntityType<GuardianFamiliarEntity>> GUARDIAN_FAMILIAR_TYPE =
            Lazy.of(() -> Builder.of(GuardianFamiliarEntity::new, MobCategory.CREATURE)
                    .sized(0.8F, 1.5F)
                    .clientTrackingRange(8)
                    .fireImmune()
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(Occultism.MODID, "guardian_familiar"))));
    public static final Lazy<EntityType<HeadlessFamiliarEntity>> HEADLESS_FAMILIAR_TYPE =
            Lazy.of(() -> Builder.of(HeadlessFamiliarEntity::new, MobCategory.CREATURE)
                    .sized(0.7F, 1.1F)
                    .clientTrackingRange(8)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(Occultism.MODID, "headless_familiar"))));
    public static final Lazy<EntityType<ChimeraFamiliarEntity>> CHIMERA_FAMILIAR_TYPE =
            Lazy.of(() -> Builder.of(ChimeraFamiliarEntity::new, MobCategory.CREATURE)
                    .sized(0.85F, 1.05F)
                    .clientTrackingRange(8)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(Occultism.MODID, "chimera_familiar"))));
    public static final Lazy<EntityType<GoatFamiliarEntity>> GOAT_FAMILIAR_TYPE =
            Lazy.of(() -> Builder.<GoatFamiliarEntity>of(GoatFamiliarEntity::new, MobCategory.CREATURE)
                    .sized(0.7F, 0.8F)
                    .clientTrackingRange(8)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(Occultism.MODID, "goat_familiar"))));
    public static final Lazy<EntityType<ShubNiggurathFamiliarEntity>> SHUB_NIGGURATH_FAMILIAR_TYPE =
            Lazy.of(() -> Builder.<ShubNiggurathFamiliarEntity>of(ShubNiggurathFamiliarEntity::new, MobCategory.CREATURE)
                    .sized(0.7F, 0.8F)
                    .clientTrackingRange(8)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(Occultism.MODID, "shub_niggurath_familiar"))));
    public static final Lazy<EntityType<BeholderFamiliarEntity>> BEHOLDER_FAMILIAR_TYPE =
            Lazy.of(() -> Builder.of(BeholderFamiliarEntity::new, MobCategory.CREATURE)
                    .sized(0.6F, 1.8F)
                    .clientTrackingRange(8)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(Occultism.MODID, "beholder_familiar"))));
    public static final Lazy<EntityType<FairyFamiliarEntity>> FAIRY_FAMILIAR_TYPE =
            Lazy.of(() -> Builder.of(FairyFamiliarEntity::new, MobCategory.CREATURE)
                    .sized(0.6F, 1F)
                    .clientTrackingRange(8)
                    .fireImmune()
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(Occultism.MODID, "fairy_familiar"))));
    public static final Lazy<EntityType<MummyFamiliarEntity>> MUMMY_FAMILIAR_TYPE =
            Lazy.of(() -> Builder.of(MummyFamiliarEntity::new, MobCategory.CREATURE)
                    .sized(0.6F, 1.2F)
                    .clientTrackingRange(8)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(Occultism.MODID, "mummy_familiar"))));
    public static final Lazy<EntityType<BeaverFamiliarEntity>> BEAVER_FAMILIAR_TYPE =
            Lazy.of(() -> Builder.of(BeaverFamiliarEntity::new, MobCategory.CREATURE)
                    .sized(0.7F, 0.6F)
                    .clientTrackingRange(8)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(Occultism.MODID, "beaver_familiar"))));
    public static final Lazy<EntityType<DrikwingEntity>> DRIKWING_FAMILIAR_TYPE =
            Lazy.of(() -> Builder.of(DrikwingEntity::new, MobCategory.CREATURE)
                    .sized(0.5F, 0.9F)
                    .clientTrackingRange(8)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(Occultism.MODID, "drikwing_familiar"))));
    public static final Lazy<EntityType<WingnisEntity>> WINGNIS_FAMILIAR_TYPE =
            Lazy.of(() -> Builder.<WingnisEntity>of(WingnisEntity::new, MobCategory.CREATURE)
                    .fireImmune()
                    .sized(0.5F, 0.9F)
                    .clientTrackingRange(8)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(Occultism.MODID, "wingnis_familiar"))));
    public static final Lazy<EntityType<ThrownSwordEntity>> THROWN_SWORD_TYPE =
            Lazy.of(() -> Builder.of(ThrownSwordEntity::new, MobCategory.MISC)
                    .sized(0.5F, 0.5F)
                    .clientTrackingRange(8)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(Occultism.MODID, "thrown_sword"))));
    public static final Lazy<EntityType<ShubNiggurathSpawnEntity>> SHUB_NIGGURATH_SPAWN_TYPE =
            Lazy.of(() -> Builder.<ShubNiggurathSpawnEntity>of(ShubNiggurathSpawnEntity::new, MobCategory.CREATURE)
                    .sized(0.6F, 0.6F)
                    .clientTrackingRange(8)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(Occultism.MODID, "shub_niggurath_spawn"))));
    public static final Lazy<EntityType<IesniumGolemEntity>> IESNIUM_GOLEM_TYPE =
            Lazy.of(() -> Builder.of(IesniumGolemEntity::new, MobCategory.MISC)
                    .sized(1.4F, 2.7F)
                    .clientTrackingRange(24)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(Occultism.MODID, "iesnium_golem"))));
    public static final Lazy<EntityType<Boat>> OTHERPLANKS_BOAT_TYPE =
            Lazy.of(() -> Builder.of((EntityType<Boat> entityType, Level level) -> new Boat(entityType, level, () -> OccultismItems.OTHERPLANKS_BOAT.get()), MobCategory.MISC)
                    .noLootTable()
                    .sized(1.375F, 0.5625F)
                    .eyeHeight(0.5625F)
                    .clientTrackingRange(10)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(Occultism.MODID, "otherplanks_boat"))));
    public static final Lazy<EntityType<ChestBoat>> OTHERPLANKS_BOAT_CHEST_TYPE =
            Lazy.of(() -> Builder.of((EntityType<ChestBoat> entityType, Level level) -> new ChestBoat(entityType, level, () -> OccultismItems.OTHERPLANKS_BOAT_CHEST.get()), MobCategory.MISC)
                    .noLootTable()
                    .sized(1.375F, 0.5625F)
                    .eyeHeight(0.5625F)
                    .clientTrackingRange(10)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(Occultism.MODID, "otherplanks_chest_boat"))));
    public static final DeferredHolder<EntityType<?>, EntityType<FoliotEntity>> FOLIOT =
            ENTITIES.register("foliot", FOLIOT_TYPE::get);
    public static final DeferredHolder<EntityType<?>, EntityType<DjinniEntity>> DJINNI =
            ENTITIES.register("djinni", DJINNI_TYPE::get);
    public static final DeferredHolder<EntityType<?>, EntityType<AfritEntity>> AFRIT =
            ENTITIES.register("afrit", AFRIT_TYPE::get);
    public static final DeferredHolder<EntityType<?>, EntityType<AfritUnboundEntity>> AFRIT_UNBOUND =
            ENTITIES.register("afrit_unbound", AFRIT_UNBOUND_TYPE::get);
    public static final DeferredHolder<EntityType<?>, EntityType<MaridEntity>> MARID =
            ENTITIES.register("marid", MARID_TYPE::get);
    public static final DeferredHolder<EntityType<?>, EntityType<MaridUnboundEntity>> MARID_UNBOUND =
            ENTITIES.register("marid_unbound", MARID_UNBOUND_TYPE::get);
    public static final DeferredHolder<EntityType<?>, EntityType<WonderingTraderEntity>> WONDERING_TRADER =
            ENTITIES.register("wondering_trader", WONDERING_TRADER_TYPE::get);
    public static final DeferredHolder<EntityType<?>, EntityType<PossessedEndermiteEntity>> POSSESSED_ENDERMITE =
            ENTITIES.register("possessed_endermite", POSSESSED_ENDERMITE_TYPE::get);
    public static final DeferredHolder<EntityType<?>, EntityType<PossessedSkeletonEntity>> POSSESSED_SKELETON =
            ENTITIES.register("possessed_skeleton", POSSESSED_SKELETON_TYPE::get);
    public static final DeferredHolder<EntityType<?>, EntityType<PossessedEndermanEntity>> POSSESSED_ENDERMAN =
            ENTITIES.register("possessed_enderman", POSSESSED_ENDERMAN_TYPE::get);
    public static final DeferredHolder<EntityType<?>, EntityType<PossessedGhastEntity>> POSSESSED_GHAST =
            ENTITIES.register("possessed_ghast", POSSESSED_GHAST_TYPE::get);
    public static final DeferredHolder<EntityType<?>, EntityType<PossessedPhantomEntity>> POSSESSED_PHANTOM =
            ENTITIES.register("possessed_phantom", POSSESSED_PHANTOM_TYPE::get);
    public static final DeferredHolder<EntityType<?>, EntityType<PossessedWeakShulkerEntity>> POSSESSED_WEAK_SHULKER =
            ENTITIES.register("possessed_weak_shulker", POSSESSED_WEAK_SHULKER_TYPE::get);
    public static final DeferredHolder<EntityType<?>, EntityType<PossessedShulkerEntity>> POSSESSED_SHULKER =
            ENTITIES.register("possessed_shulker", POSSESSED_SHULKER_TYPE::get);
    public static final DeferredHolder<EntityType<?>, EntityType<PossessedElderGuardianEntity>> POSSESSED_ELDER_GUARDIAN =
            ENTITIES.register("possessed_elder_guardian", POSSESSED_ELDER_GUARDIAN_TYPE::get);
    public static final DeferredHolder<EntityType<?>, EntityType<WildHuntSkeletonEntity>> WILD_HUNT_SKELETON =
            ENTITIES.register("wild_hunt_skeleton", WILD_HUNT_SKELETON_TYPE::get);
    public static final DeferredHolder<EntityType<?>, EntityType<PossessedWardenEntity>> POSSESSED_WARDEN =
            ENTITIES.register("possessed_warden", POSSESSED_WARDEN_TYPE::get);
    public static final DeferredHolder<EntityType<?>, EntityType<PossessedHoglinEntity>> POSSESSED_HOGLIN =
            ENTITIES.register("possessed_hoglin", POSSESSED_HOGLIN_TYPE::get);
    public static final DeferredHolder<EntityType<?>, EntityType<PossessedWitchEntity>> POSSESSED_WITCH =
            ENTITIES.register("possessed_witch", POSSESSED_WITCH_TYPE::get);
    public static final DeferredHolder<EntityType<?>, EntityType<PossessedBlazeEntity>> POSSESSED_BLAZE =
            ENTITIES.register("possessed_blaze", POSSESSED_BLAZE_TYPE::get);
    public static final DeferredHolder<EntityType<?>, EntityType<PossessedZombifiedPiglinEntity>> POSSESSED_ZOMBIFIED_PIGLIN =
            ENTITIES.register("possessed_zombified_piglin", POSSESSED_ZOMBIFIED_PIGLIN_TYPE::get);
    public static final DeferredHolder<EntityType<?>, EntityType<PossessedGuardianEntity>> POSSESSED_GUARDIAN =
            ENTITIES.register("possessed_guardian", POSSESSED_GUARDIAN_TYPE::get);
    public static final DeferredHolder<EntityType<?>, EntityType<PossessedBeeEntity>> POSSESSED_BEE =
            ENTITIES.register("possessed_bee", POSSESSED_BEE_TYPE::get);
    public static final DeferredHolder<EntityType<?>, EntityType<GoatOfMercyEntity>> GOAT_OF_MERCY =
            ENTITIES.register("mercy_goat", GOAT_OF_MERCY_TYPE::get);
    public static final DeferredHolder<EntityType<?>, EntityType<WildHuntWitherSkeletonEntity>> WILD_HUNT_WITHER_SKELETON =
            ENTITIES.register("wild_hunt_wither_skeleton", WILD_HUNT_WITHER_SKELETON_TYPE::get);
    public static final DeferredHolder<EntityType<?>, EntityType<WildHordeHuskEntity>> WILD_HORDE_HUSK =
            ENTITIES.register("wild_horde_husk", WILD_HORDE_HUSK_TYPE::get);
    public static final DeferredHolder<EntityType<?>, EntityType<WildHordeParchedEntity>> WILD_HORDE_PARCHED =
            ENTITIES.register("wild_horde_parched", WILD_HORDE_PARCHED_TYPE::get);
    public static final DeferredHolder<EntityType<?>, EntityType<WildHordeDrownedEntity>> WILD_HORDE_DROWNED =
            ENTITIES.register("wild_horde_drowned", WILD_HORDE_DROWNED_TYPE::get);
    public static final DeferredHolder<EntityType<?>, EntityType<WildHordeCreeperEntity>> WILD_HORDE_CREEPER =
            ENTITIES.register("wild_horde_creeper", WILD_HORDE_CREEPER_TYPE::get);
    public static final DeferredHolder<EntityType<?>, EntityType<WildHordeSilverfishEntity>> WILD_HORDE_SILVERFISH =
            ENTITIES.register("wild_horde_silverfish", WILD_HORDE_SILVERFISH_TYPE::get);
    public static final DeferredHolder<EntityType<?>, EntityType<PossessedWeakBreezeEntity>> POSSESSED_WEAK_BREEZE =
            ENTITIES.register("possessed_weak_breeze", POSSESSED_WEAK_BREEZE_TYPE::get);
    public static final DeferredHolder<EntityType<?>, EntityType<PossessedBreezeEntity>> POSSESSED_BREEZE =
            ENTITIES.register("possessed_breeze", POSSESSED_BREEZE_TYPE::get);
    public static final DeferredHolder<EntityType<?>, EntityType<PossessedStrongBreezeEntity>> POSSESSED_STRONG_BREEZE =
            ENTITIES.register("possessed_strong_breeze", POSSESSED_STRONG_BREEZE_TYPE::get);
    public static final DeferredHolder<EntityType<?>, EntityType<WildZombieEntity>> WILD_ZOMBIE =
            ENTITIES.register("wild_zombie", WILD_ZOMBIE_TYPE::get);
    public static final DeferredHolder<EntityType<?>, EntityType<WildSkeletonEntity>> WILD_SKELETON =
            ENTITIES.register("wild_skeleton", WILD_SKELETON_TYPE::get);
    public static final DeferredHolder<EntityType<?>, EntityType<WildSilverfishEntity>> WILD_SILVERFISH =
            ENTITIES.register("wild_silverfish", WILD_SILVERFISH_TYPE::get);
    public static final DeferredHolder<EntityType<?>, EntityType<WildSpiderEntity>> WILD_SPIDER =
            ENTITIES.register("wild_spider", WILD_SPIDER_TYPE::get);
    public static final DeferredHolder<EntityType<?>, EntityType<WildBoggedEntity>> WILD_BOGGED =
            ENTITIES.register("wild_bogged", WILD_BOGGED_TYPE::get);
    public static final DeferredHolder<EntityType<?>, EntityType<WildSlimeEntity>> WILD_SLIME =
            ENTITIES.register("wild_slime", WILD_SLIME_TYPE::get);
    public static final DeferredHolder<EntityType<?>, EntityType<WildHuskEntity>> WILD_HUSK =
            ENTITIES.register("wild_husk", WILD_HUSK_TYPE::get);
    public static final DeferredHolder<EntityType<?>, EntityType<WildStrayEntity>> WILD_STRAY =
            ENTITIES.register("wild_stray", WILD_STRAY_TYPE::get);
    public static final DeferredHolder<EntityType<?>, EntityType<WildCaveSpiderEntity>> WILD_CAVE_SPIDER =
            ENTITIES.register("wild_cave_spider", WILD_CAVE_SPIDER_TYPE::get);
    public static final DeferredHolder<EntityType<?>, EntityType<PossessedEvokerEntity>> POSSESSED_EVOKER =
            ENTITIES.register("possessed_evoker", POSSESSED_EVOKER_TYPE::get);
    public static final DeferredHolder<EntityType<?>, EntityType<GreedyFamiliarEntity>> GREEDY_FAMILIAR =
            ENTITIES.register("greedy_familiar", GREEDY_FAMILIAR_TYPE::get);
    public static final DeferredHolder<EntityType<?>, EntityType<BatFamiliarEntity>> BAT_FAMILIAR =
            ENTITIES.register("bat_familiar", BAT_FAMILIAR_TYPE::get);
    public static final DeferredHolder<EntityType<?>, EntityType<DeerFamiliarEntity>> DEER_FAMILIAR =
            ENTITIES.register("deer_familiar", DEER_FAMILIAR_TYPE::get);
    public static final DeferredHolder<EntityType<?>, EntityType<CthulhuFamiliarEntity>> CTHULHU_FAMILIAR =
            ENTITIES.register("cthulhu_familiar", CTHULHU_FAMILIAR_TYPE::get);
    public static final DeferredHolder<EntityType<?>, EntityType<DevilFamiliarEntity>> DEVIL_FAMILIAR =
            ENTITIES.register("devil_familiar", DEVIL_FAMILIAR_TYPE::get);
    public static final DeferredHolder<EntityType<?>, EntityType<DragonFamiliarEntity>> DRAGON_FAMILIAR =
            ENTITIES.register("dragon_familiar", DRAGON_FAMILIAR_TYPE::get);
    public static final DeferredHolder<EntityType<?>, EntityType<BlacksmithFamiliarEntity>> BLACKSMITH_FAMILIAR =
            ENTITIES.register("blacksmith_familiar", BLACKSMITH_FAMILIAR_TYPE::get);
    public static final DeferredHolder<EntityType<?>, EntityType<GuardianFamiliarEntity>> GUARDIAN_FAMILIAR =
            ENTITIES.register("guardian_familiar", GUARDIAN_FAMILIAR_TYPE::get);
    public static final DeferredHolder<EntityType<?>, EntityType<HeadlessFamiliarEntity>> HEADLESS_FAMILIAR =
            ENTITIES.register("headless_familiar", HEADLESS_FAMILIAR_TYPE::get);
    public static final DeferredHolder<EntityType<?>, EntityType<ChimeraFamiliarEntity>> CHIMERA_FAMILIAR =
            ENTITIES.register("chimera_familiar", CHIMERA_FAMILIAR_TYPE::get);
    public static final DeferredHolder<EntityType<?>, EntityType<GoatFamiliarEntity>> GOAT_FAMILIAR =
            ENTITIES.register("goat_familiar", GOAT_FAMILIAR_TYPE::get);
    public static final DeferredHolder<EntityType<?>, EntityType<ShubNiggurathFamiliarEntity>> SHUB_NIGGURATH_FAMILIAR =
            ENTITIES.register("shub_niggurath_familiar", SHUB_NIGGURATH_FAMILIAR_TYPE::get);
    public static final DeferredHolder<EntityType<?>, EntityType<BeholderFamiliarEntity>> BEHOLDER_FAMILIAR =
            ENTITIES.register("beholder_familiar", BEHOLDER_FAMILIAR_TYPE::get);
    public static final DeferredHolder<EntityType<?>, EntityType<FairyFamiliarEntity>> FAIRY_FAMILIAR =
            ENTITIES.register("fairy_familiar", FAIRY_FAMILIAR_TYPE::get);
    public static final DeferredHolder<EntityType<?>, EntityType<MummyFamiliarEntity>> MUMMY_FAMILIAR =
            ENTITIES.register("mummy_familiar", MUMMY_FAMILIAR_TYPE::get);
    public static final DeferredHolder<EntityType<?>, EntityType<BeaverFamiliarEntity>> BEAVER_FAMILIAR =
            ENTITIES.register("beaver_familiar", BEAVER_FAMILIAR_TYPE::get);
    public static final DeferredHolder<EntityType<?>, EntityType<DrikwingEntity>> DRIKWING_FAMILIAR =
            ENTITIES.register("drikwing", DRIKWING_FAMILIAR_TYPE::get);
    public static final DeferredHolder<EntityType<?>, EntityType<WingnisEntity>> WINGNIS_FAMILIAR =
            ENTITIES.register("wingnis", WINGNIS_FAMILIAR_TYPE::get);
    public static final DeferredHolder<EntityType<?>, EntityType<ThrownSwordEntity>> THROWN_SWORD =
            ENTITIES.register("thrown_sword", THROWN_SWORD_TYPE::get);
    public static final DeferredHolder<EntityType<?>, EntityType<ShubNiggurathSpawnEntity>> SHUB_NIGGURATH_SPAWN =
            ENTITIES.register("shub_niggurath_spawn", SHUB_NIGGURATH_SPAWN_TYPE::get);
    public static final DeferredHolder<EntityType<?>, EntityType<IesniumGolemEntity>> IESNIUM_GOLEM =
            ENTITIES.register("iesnium_golem", IESNIUM_GOLEM_TYPE::get);
    public static final DeferredHolder<EntityType<?>, EntityType<Boat>> OTHERPLANKS_BOAT =
            ENTITIES.register("otherplanks_boat", OTHERPLANKS_BOAT_TYPE::get);
    public static final DeferredHolder<EntityType<?>, EntityType<ChestBoat>> OTHERPLANKS_BOAT_CHEST =
            ENTITIES.register("otherplanks_chest_boat", OTHERPLANKS_BOAT_CHEST_TYPE::get);
    public static final DeferredHolder<EntityType<?>, EntityType<DemonicWife>> DEMONIC_WIFE = ENTITIES.register(DemonicWife.ID.getPath(), DemonicWife.ENTITY_TYPE::get);
    public static final DeferredHolder<EntityType<?>, EntityType<DemonicHusband>> DEMONIC_HUSBAND = ENTITIES.register(DemonicHusband.ID.getPath(), DemonicHusband.ENTITY_TYPE::get);
}
