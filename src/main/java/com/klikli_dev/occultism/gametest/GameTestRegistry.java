// SPDX-FileCopyrightText: 2026 klikli-dev
//
// SPDX-License-Identifier: MIT

package com.klikli_dev.occultism.gametest;

import com.klikli_dev.occultism.Occultism;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.gametest.framework.FunctionGameTestInstance;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.gametest.framework.TestData;
import net.minecraft.gametest.framework.TestEnvironmentDefinition;
import net.minecraft.resources.Identifier;
import net.neoforged.neoforge.event.RegisterGameTestsEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Consumer;

public class GameTestRegistry {

    public static final DeferredRegister<Consumer<GameTestHelper>> TEST_FUNCTIONS =
            DeferredRegister.create(BuiltInRegistries.TEST_FUNCTION, Occultism.MODID);

    public static final DeferredHolder<Consumer<GameTestHelper>, Consumer<GameTestHelper>> MAP_ITEM_RESOURCE_HANDLER_ABORTED_PROBES =
            TEST_FUNCTIONS.register("map_item_resource_handler_aborted_probes", () -> MapItemResourceHandlerGameTests::abortedProbesDoNotChangeState);

    public static final DeferredHolder<Consumer<GameTestHelper>, Consumer<GameTestHelper>> MAP_ITEM_RESOURCE_HANDLER_COMMITTED_EXTRACTION =
            TEST_FUNCTIONS.register("map_item_resource_handler_committed_extraction", () -> MapItemResourceHandlerGameTests::committedExtractionPersists);

    public static final DeferredHolder<Consumer<GameTestHelper>, Consumer<GameTestHelper>> MAP_ITEM_RESOURCE_HANDLER_NESTED_ABORT =
            TEST_FUNCTIONS.register("map_item_resource_handler_nested_abort", () -> MapItemResourceHandlerGameTests::nestedCommitThenRootAbortRollsBack);

    public static final DeferredHolder<Consumer<GameTestHelper>, Consumer<GameTestHelper>> MAP_ITEM_RESOURCE_HANDLER_NESTED_COMMIT =
            TEST_FUNCTIONS.register("map_item_resource_handler_nested_commit", () -> MapItemResourceHandlerGameTests::nestedCommitThenRootCommitPersists);

    public static final DeferredHolder<Consumer<GameTestHelper>, Consumer<GameTestHelper>> MAP_ITEM_RESOURCE_HANDLER_SLOT_REUSE_ROLLBACK =
            TEST_FUNCTIONS.register("map_item_resource_handler_slot_reuse_rollback", () -> MapItemResourceHandlerGameTests::abortedSlotReuseRestoresSlotAssignments);

    public static final DeferredHolder<Consumer<GameTestHelper>, Consumer<GameTestHelper>> MAP_ITEM_RESOURCE_HANDLER_UNDO_JOURNAL_DRAINS =
            TEST_FUNCTIONS.register("map_item_resource_handler_undo_journal_drains", () -> MapItemResourceHandlerGameTests::undoJournalDrainsAfterClosedTransactions);

    public static final DeferredHolder<Consumer<GameTestHelper>, Consumer<GameTestHelper>> MAP_ITEM_RESOURCE_HANDLER_RECURSIVE_COMMIT_NOTIFICATION =
            TEST_FUNCTIONS.register("map_item_resource_handler_recursive_commit_notification", () -> MapItemResourceHandlerGameTests::commitNotificationsCoverChangesTriggeredByNotifications);

    public static final DeferredHolder<Consumer<GameTestHelper>, Consumer<GameTestHelper>> MAP_ITEM_RESOURCE_HANDLER_LEGACY_SHARES_INSTANCES =
            TEST_FUNCTIONS.register("map_item_resource_handler_legacy_shares_instances", () -> MapItemResourceHandlerNbtGameTests::legacyFormatSharesResourceInstances);

    public static final DeferredHolder<Consumer<GameTestHelper>, Consumer<GameTestHelper>> MAP_ITEM_RESOURCE_HANDLER_LEGACY_KEEPS_VARIANTS =
            TEST_FUNCTIONS.register("map_item_resource_handler_legacy_keeps_variants", () -> MapItemResourceHandlerNbtGameTests::legacyFormatKeepsVariantsSeparate);

    public static final DeferredHolder<Consumer<GameTestHelper>, Consumer<GameTestHelper>> MAP_ITEM_RESOURCE_HANDLER_LEGACY_UPGRADES =
            TEST_FUNCTIONS.register("map_item_resource_handler_legacy_upgrades", () -> MapItemResourceHandlerNbtGameTests::legacySaveUpgradesToCurrentFormat);

    public static final DeferredHolder<Consumer<GameTestHelper>, Consumer<GameTestHelper>> MAP_ITEM_RESOURCE_HANDLER_NBT_ROUND_TRIP =
            TEST_FUNCTIONS.register("map_item_resource_handler_nbt_round_trip", () -> MapItemResourceHandlerNbtGameTests::roundTripPreservesSlotsAndCounts);

    public static final DeferredHolder<Consumer<GameTestHelper>, Consumer<GameTestHelper>> STORAGE_CONTROLLER_SLOT_EXTRACTION_VARIANT =
            TEST_FUNCTIONS.register("storage_controller_slot_extraction_variant", () -> StorageControllerGameTests::slotExtractionReturnsExactVariant);

    public static final DeferredHolder<Consumer<GameTestHelper>, Consumer<GameTestHelper>> STORAGE_CONTROLLER_SLOT_EXTRACTION_EMPTY =
            TEST_FUNCTIONS.register("storage_controller_slot_extraction_empty", () -> StorageControllerGameTests::emptySlotExtractionDoesNotBorrowOtherVariant);

    public static final DeferredHolder<Consumer<GameTestHelper>, Consumer<GameTestHelper>> STORAGE_CONTROLLER_SERIALIZED_SLOTS =
            TEST_FUNCTIONS.register("storage_controller_serialized_slots", () -> StorageControllerGameTests::serializedContentsKeepSlotsForExtraction);

    public static final DeferredHolder<Consumer<GameTestHelper>, Consumer<GameTestHelper>> MESSAGE_UPDATE_STACKS_ROUND_TRIP =
            TEST_FUNCTIONS.register("message_update_stacks_round_trip", () -> MessageUpdateStacksGameTests::roundTripPreservesCountsAndSlots);

    public static final DeferredHolder<Consumer<GameTestHelper>, Consumer<GameTestHelper>> MESSAGE_UPDATE_STACKS_NO_SLOTS =
            TEST_FUNCTIONS.register("message_update_stacks_no_slots", () -> MessageUpdateStacksGameTests::roundTripWithoutSlotsUsesUnknownMarker);

    public static final DeferredHolder<Consumer<GameTestHelper>, Consumer<GameTestHelper>> CURIOS_UTIL_STORAGE_REMOTE_FIRST_SLOT =
            TEST_FUNCTIONS.register("curios_util_storage_remote_first_slot", () -> CuriosUtilGameTests::storageRemoteInFirstInventorySlotIsFound);

    public static final DeferredHolder<Consumer<GameTestHelper>, Consumer<GameTestHelper>> OTHERWORLD_BLOCK_DROPS_COVERED =
            TEST_FUNCTIONS.register("otherworld_block_drops_covered", () -> OtherworldBlockGameTests::naturalBlockDropsCoveredWithoutSight);

    public static final DeferredHolder<Consumer<GameTestHelper>, Consumer<GameTestHelper>> OTHERWORLD_BLOCK_DROPS_UNCOVERED =
            TEST_FUNCTIONS.register("otherworld_block_drops_uncovered", () -> OtherworldBlockGameTests::naturalBlockDropsUncoveredWithThirdEye);

    public static final DeferredHolder<Consumer<GameTestHelper>, Consumer<GameTestHelper>> OTHERWORLD_BLOCK_DROPS_STAFF =
            TEST_FUNCTIONS.register("otherworld_block_drops_staff", () -> OtherworldBlockGameTests::naturalBlockDropsUncoveredWithStaff);

    public static final DeferredHolder<Consumer<GameTestHelper>, Consumer<GameTestHelper>> IESNIUM_DROPS_STAFF =
            TEST_FUNCTIONS.register("iesnium_drops_staff", () -> OtherworldBlockGameTests::iesniumDropsUncoveredWithStaff);

    public static final DeferredHolder<Consumer<GameTestHelper>, Consumer<GameTestHelper>> IESNIUM_DROPS_OCCUPIED_INFUSED_PICK =
            TEST_FUNCTIONS.register("iesnium_drops_occupied_infused_pick", () -> OtherworldBlockGameTests::iesniumDropsUncoveredWithOccupiedInfusedPick);

    public static final DeferredHolder<Consumer<GameTestHelper>, Consumer<GameTestHelper>> IESNIUM_DROPS_UNOCCUPIED_INFUSED_PICK =
            TEST_FUNCTIONS.register("iesnium_drops_unoccupied_infused_pick", () -> OtherworldBlockGameTests::iesniumDropsCoveredWithUnoccupiedInfusedPick);

    public static final DeferredHolder<Consumer<GameTestHelper>, Consumer<GameTestHelper>> FAMILIAR_RING_CAPTURES_FAMILIAR =
            TEST_FUNCTIONS.register("familiar_ring_captures_familiar", () -> FamiliarRingGameTests::ringCapturesFamiliar);

    public static final DeferredHolder<Consumer<GameTestHelper>, Consumer<GameTestHelper>> FAMILIAR_RING_RELEASES_FAMILIAR =
            TEST_FUNCTIONS.register("familiar_ring_releases_familiar", () -> FamiliarRingGameTests::ringReleasesFamiliar);

    public static final DeferredHolder<Consumer<GameTestHelper>, Consumer<GameTestHelper>> WORLDGEN_PLACED_FEATURES_GATED_BY_CONFIG =
            TEST_FUNCTIONS.register("worldgen_placed_features_gated_by_config", () -> WorldGenConfigGameTests::placedFeaturesAreGatedByConfig);

    public static final DeferredHolder<Consumer<GameTestHelper>, Consumer<GameTestHelper>> WORLDGEN_CONFIG_FILTER_RESPECTS_SETTINGS =
            TEST_FUNCTIONS.register("worldgen_config_filter_respects_settings", () -> WorldGenConfigGameTests::configFilterRespectsSettings);

    public static final DeferredHolder<Consumer<GameTestHelper>, Consumer<GameTestHelper>> WORLDGEN_GROVE_TREES_IGNORE_SURFACE_TREE_SETTING =
            TEST_FUNCTIONS.register("worldgen_grove_trees_ignore_surface_tree_setting", () -> WorldGenConfigGameTests::groveTreesIgnoreSurfaceTreeSetting);

    public static final DeferredHolder<Consumer<GameTestHelper>, Consumer<GameTestHelper>> UNDERGROUND_GROVE_BELOW_OCEAN_FLOOR =
            TEST_FUNCTIONS.register("underground_grove_below_ocean_floor", () -> UndergroundGroveGameTests::groveDirectlyBelowOceanFloorIsRejected);

    public static final DeferredHolder<Consumer<GameTestHelper>, Consumer<GameTestHelper>> UNDERGROUND_GROVE_MIN_GROUND_THICKNESS =
            TEST_FUNCTIONS.register("underground_grove_min_ground_thickness", () -> UndergroundGroveGameTests::groveBelowOceanRespectsMinimumGroundThickness);

    public static final DeferredHolder<Consumer<GameTestHelper>, Consumer<GameTestHelper>> UNDERGROUND_GROVE_AT_COAST =
            TEST_FUNCTIONS.register("underground_grove_at_coast", () -> UndergroundGroveGameTests::groveAtCoastIsRejected);

    public static final DeferredHolder<Consumer<GameTestHelper>, Consumer<GameTestHelper>> UNDERGROUND_GROVE_BELOW_LAND =
            TEST_FUNCTIONS.register("underground_grove_below_land", () -> UndergroundGroveGameTests::groveBelowLandIsAllowed);

    public static final DeferredHolder<Consumer<GameTestHelper>, Consumer<GameTestHelper>> CAVE_WATER_CHECK_CACHE_NEIGHBOURING_CHUNKS =
            TEST_FUNCTIONS.register("cave_water_check_cache_neighbouring_chunks", () -> CaveWaterCheckCacheGameTests::neighbouringChunksReuseWaterAndDryDecisions);

    public static final DeferredHolder<Consumer<GameTestHelper>, Consumer<GameTestHelper>> CAVE_WATER_CHECK_CACHE_SEPARATES_KEYS =
            TEST_FUNCTIONS.register("cave_water_check_cache_separates_keys", () -> CaveWaterCheckCacheGameTests::separatesNoiseStateGeneratorRootRadiusAndHeightBounds);

    public static final DeferredHolder<Consumer<GameTestHelper>, Consumer<GameTestHelper>> CAVE_WATER_CHECK_CACHE_OVERRIDDEN_UPPER_LIMIT =
            TEST_FUNCTIONS.register("cave_water_check_cache_overridden_upper_limit", () -> CaveWaterCheckCacheGameTests::separatesAnOverriddenUpperLimitFromNominalHeight);

    public static final DeferredHolder<Consumer<GameTestHelper>, Consumer<GameTestHelper>> CAVE_WATER_CHECK_CACHE_CONCURRENT =
            TEST_FUNCTIONS.register("cave_water_check_cache_concurrent", () -> CaveWaterCheckCacheGameTests::concurrentChunkWorkersCalculateOneRootOnlyOnce);

    public static final DeferredHolder<Consumer<GameTestHelper>, Consumer<GameTestHelper>> CAVE_WATER_CHECK_CACHE_FAILED_CALCULATION =
            TEST_FUNCTIONS.register("cave_water_check_cache_failed_calculation", () -> CaveWaterCheckCacheGameTests::failedCalculationIsNotCachedOrWrapped);

    public static final DeferredHolder<Consumer<GameTestHelper>, Consumer<GameTestHelper>> CAVE_WATER_CHECK_CACHE_EVICTION =
            TEST_FUNCTIONS.register("cave_water_check_cache_eviction", () -> CaveWaterCheckCacheGameTests::evictedRootsAreRecomputedWithoutChangingTheResult);
    public static final DeferredHolder<Consumer<GameTestHelper>, Consumer<GameTestHelper>> LUMBERJACK_REPLANTS_SINGLE_TRUNK =
            TEST_FUNCTIONS.register("lumberjack_replants_single_trunk", () -> LumberjackGameTests::replantsSingleTrunk);
    public static final DeferredHolder<Consumer<GameTestHelper>, Consumer<GameTestHelper>> LUMBERJACK_REPLANTS_TWO_BY_TWO_TRUNK =
            TEST_FUNCTIONS.register("lumberjack_replants_two_by_two_trunk", () -> LumberjackGameTests::replantsTwoByTwoTrunk);

    public static void onRegisterGameTests(RegisterGameTestsEvent event) {
        var environment = event.registerEnvironment(Identifier.fromNamespaceAndPath(Occultism.MODID, "map_item_resource_handler"));
        var curiosEnvironment = event.registerEnvironment(Identifier.fromNamespaceAndPath(Occultism.MODID, "curios_util"));
        var otherworldEnvironment = event.registerEnvironment(Identifier.fromNamespaceAndPath(Occultism.MODID, "otherworld_blocks"));
        var worldGenEnvironment = event.registerEnvironment(Identifier.fromNamespaceAndPath(Occultism.MODID, "worldgen_config"));

        var groveEnvironment = event.registerEnvironment(Identifier.fromNamespaceAndPath(Occultism.MODID, "underground_grove"));
        var structure = Identifier.fromNamespaceAndPath(Occultism.MODID, "map_item_resource_handler_test");

        registerTest(event, MAP_ITEM_RESOURCE_HANDLER_ABORTED_PROBES, environment, structure, 40, 0);
        registerTest(event, MAP_ITEM_RESOURCE_HANDLER_COMMITTED_EXTRACTION, environment, structure, 40, 0);
        registerTest(event, MAP_ITEM_RESOURCE_HANDLER_NESTED_ABORT, environment, structure, 40, 0);
        registerTest(event, MAP_ITEM_RESOURCE_HANDLER_NESTED_COMMIT, environment, structure, 40, 0);
        registerTest(event, MAP_ITEM_RESOURCE_HANDLER_SLOT_REUSE_ROLLBACK, environment, structure, 40, 0);
        registerTest(event, MAP_ITEM_RESOURCE_HANDLER_UNDO_JOURNAL_DRAINS, environment, structure, 40, 0);
        registerTest(event, MAP_ITEM_RESOURCE_HANDLER_RECURSIVE_COMMIT_NOTIFICATION, environment, structure, 40, 0);
        registerTest(event, MAP_ITEM_RESOURCE_HANDLER_LEGACY_SHARES_INSTANCES, environment, structure, 40, 0);
        registerTest(event, MAP_ITEM_RESOURCE_HANDLER_LEGACY_KEEPS_VARIANTS, environment, structure, 40, 0);
        registerTest(event, MAP_ITEM_RESOURCE_HANDLER_LEGACY_UPGRADES, environment, structure, 40, 0);
        registerTest(event, MAP_ITEM_RESOURCE_HANDLER_NBT_ROUND_TRIP, environment, structure, 40, 0);
        registerTest(event, STORAGE_CONTROLLER_SLOT_EXTRACTION_VARIANT, environment, structure, 40, 0);
        registerTest(event, STORAGE_CONTROLLER_SLOT_EXTRACTION_EMPTY, environment, structure, 40, 0);
        registerTest(event, STORAGE_CONTROLLER_SERIALIZED_SLOTS, environment, structure, 40, 0);
        registerTest(event, MESSAGE_UPDATE_STACKS_ROUND_TRIP, environment, structure, 40, 0);
        registerTest(event, MESSAGE_UPDATE_STACKS_NO_SLOTS, environment, structure, 40, 0);
        registerTest(event, CURIOS_UTIL_STORAGE_REMOTE_FIRST_SLOT, curiosEnvironment, structure, 40, 0);
        registerTest(event, OTHERWORLD_BLOCK_DROPS_COVERED, otherworldEnvironment, structure, 40, 0);
        registerTest(event, OTHERWORLD_BLOCK_DROPS_UNCOVERED, otherworldEnvironment, structure, 40, 0);
        registerTest(event, OTHERWORLD_BLOCK_DROPS_STAFF, otherworldEnvironment, structure, 40, 0);
        registerTest(event, IESNIUM_DROPS_STAFF, otherworldEnvironment, structure, 40, 0);
        registerTest(event, IESNIUM_DROPS_OCCUPIED_INFUSED_PICK, otherworldEnvironment, structure, 40, 0);
        registerTest(event, IESNIUM_DROPS_UNOCCUPIED_INFUSED_PICK, otherworldEnvironment, structure, 40, 0);

        var familiarEnvironment = event.registerEnvironment(Identifier.fromNamespaceAndPath(Occultism.MODID, "familiar_ring"));
        registerTest(event, FAMILIAR_RING_CAPTURES_FAMILIAR, familiarEnvironment, structure, 40, 0);
        registerTest(event, FAMILIAR_RING_RELEASES_FAMILIAR, familiarEnvironment, structure, 40, 0);

        registerTest(event, WORLDGEN_PLACED_FEATURES_GATED_BY_CONFIG, worldGenEnvironment, structure, 40, 0);
        registerTest(event, WORLDGEN_CONFIG_FILTER_RESPECTS_SETTINGS, worldGenEnvironment, structure, 40, 0);
        registerTest(event, WORLDGEN_GROVE_TREES_IGNORE_SURFACE_TREE_SETTING, worldGenEnvironment, structure, 40, 0);

        registerTest(event, UNDERGROUND_GROVE_BELOW_OCEAN_FLOOR, groveEnvironment, structure, 40, 0);
        registerTest(event, UNDERGROUND_GROVE_MIN_GROUND_THICKNESS, groveEnvironment, structure, 40, 0);
        registerTest(event, UNDERGROUND_GROVE_AT_COAST, groveEnvironment, structure, 40, 0);
        registerTest(event, UNDERGROUND_GROVE_BELOW_LAND, groveEnvironment, structure, 40, 0);

        var caveWaterCheckCacheEnvironment = event.registerEnvironment(Identifier.fromNamespaceAndPath(Occultism.MODID, "cave_water_check_cache"));
        registerTest(event, CAVE_WATER_CHECK_CACHE_NEIGHBOURING_CHUNKS, caveWaterCheckCacheEnvironment, structure, 40, 0);
        registerTest(event, CAVE_WATER_CHECK_CACHE_SEPARATES_KEYS, caveWaterCheckCacheEnvironment, structure, 40, 0);
        registerTest(event, CAVE_WATER_CHECK_CACHE_OVERRIDDEN_UPPER_LIMIT, caveWaterCheckCacheEnvironment, structure, 40, 0);
        registerTest(event, CAVE_WATER_CHECK_CACHE_CONCURRENT, caveWaterCheckCacheEnvironment, structure, 40, 0);
        registerTest(event, CAVE_WATER_CHECK_CACHE_FAILED_CALCULATION, caveWaterCheckCacheEnvironment, structure, 40, 0);
        registerTest(event, CAVE_WATER_CHECK_CACHE_EVICTION, caveWaterCheckCacheEnvironment, structure, 40, 0);

        var lumberjackEnvironment = event.registerEnvironment(Identifier.fromNamespaceAndPath(Occultism.MODID, "lumberjack"));
        registerTest(event, LUMBERJACK_REPLANTS_SINGLE_TRUNK, lumberjackEnvironment, structure, 40, 0);
        registerTest(event, LUMBERJACK_REPLANTS_TWO_BY_TWO_TRUNK, lumberjackEnvironment, structure, 40, 0);
    }

    private static void registerTest(
            RegisterGameTestsEvent event,
            DeferredHolder<Consumer<GameTestHelper>, Consumer<GameTestHelper>> test,
            Holder<TestEnvironmentDefinition<?>> environment,
            Identifier structure,
            int maxTicks,
            int setupTicks
    ) {
        var testData = new TestData<>(environment, structure, maxTicks, setupTicks, true);
        event.registerTest(test.getId(), new FunctionGameTestInstance(test.key(), testData));
    }
}
