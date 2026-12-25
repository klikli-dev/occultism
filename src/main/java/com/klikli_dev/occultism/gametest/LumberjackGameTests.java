// SPDX-FileCopyrightText: 2026 klikli-dev
//
// SPDX-License-Identifier: MIT

package com.klikli_dev.occultism.gametest;

import com.klikli_dev.occultism.common.entity.ai.BrainUtil;
import com.klikli_dev.occultism.common.entity.ai.behaviour.FellTreeBehaviour;
import com.klikli_dev.occultism.common.entity.ai.behaviour.ReplantSaplingBehaviour;
import com.klikli_dev.occultism.common.entity.ai.sensor.NearestTreeSensor;
import com.klikli_dev.occultism.common.entity.spirit.FoliotEntity;
import com.klikli_dev.occultism.registry.OccultismEntities;
import com.klikli_dev.occultism.registry.OccultismMemoryTypes;
import com.klikli_dev.occultism.registry.OccultismSpiritJobs;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.ai.behavior.Behavior;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.transfer.item.ItemResource;

import java.util.List;

/**
 * Lumberjacks have to find, fell and replant trees on every soil saplings grow on, not just on dirt, and replant trees
 * with a single trunk as well as 2x2 ones.
 */
public class LumberjackGameTests {

    private static final BlockPos STUMP = new BlockPos(1, 2, 1);
    private static final List<Block> SOILS = List.of(Blocks.DIRT, Blocks.GRASS_BLOCK, Blocks.PODZOL, Blocks.MOSS_BLOCK, Blocks.MUD);
    private static final int MAX_BEHAVIOUR_TICKS = 200;
    private static final int SURPLUS_SAPLINGS = 2;

    public static void replantsSingleTrunk(GameTestHelper helper) {
        for (var soil : SOILS) {
            fellAndReplant(helper, soil, List.of(STUMP));
        }
        helper.succeed();
    }

    public static void replantsTwoByTwoTrunk(GameTestHelper helper) {
        for (var soil : SOILS) {
            fellAndReplant(helper, soil, List.of(STUMP, STUMP.east(), STUMP.south(), STUMP.east().south()));
        }
        helper.succeed();
    }

    private static void fellAndReplant(GameTestHelper helper, Block soil, List<BlockPos> stumps) {
        var level = helper.getLevel();
        for (var stump : stumps) {
            helper.setBlock(stump.below(), soil);
            helper.setBlock(stump, Blocks.SPRUCE_LOG);
            helper.assertTrue(NearestTreeSensor.isTreeSoil(level, helper.absolutePos(stump.below())), soil + " is not tree soil");
        }

        FoliotEntity spirit = OccultismEntities.FOLIOT.get().create(level, EntitySpawnReason.SPAWN_ITEM_USE);
        spirit.setPos(Vec3.atBottomCenterOf(helper.absolutePos(STUMP)));
        var job = OccultismSpiritJobs.LUMBERJACK.get().create(spirit);
        job.init();
        spirit.setJob(job);
        int seededSaplings = stumps.size() + SURPLUS_SAPLINGS;
        spirit.inventory.set(0, ItemResource.of(Items.SPRUCE_SAPLING), seededSaplings);

        BrainUtil.setMemory(spirit, OccultismMemoryTypes.NEAREST_TREE.get(), helper.absolutePos(STUMP));
        run(helper, new FellTreeBehaviour<>(), spirit);
        for (var stump : stumps) {
            helper.assertBlockPresent(Blocks.AIR, stump);
        }

        //the behaviour plants one sapling per run
        for (int i = 0; i < stumps.size(); i++) {
            run(helper, new ReplantSaplingBehaviour<>(), spirit);
        }
        for (var stump : stumps) {
            helper.assertTrue(helper.getBlockState(stump).is(Blocks.SPRUCE_SAPLING), "No sapling replanted at " + stump + " on " + soil);
        }
        int expectedRemaining = seededSaplings - stumps.size();
        int remaining = countItems(spirit);
        helper.assertTrue(remaining == expectedRemaining, "Expected " + expectedRemaining + " saplings left after planting " + stumps.size() + " stumps on " + soil + " but inventory holds " + remaining);
        helper.assertFalse(BrainUtil.hasMemory(spirit, OccultismMemoryTypes.LAST_FELLED_TREE.get()), "Stumps left over after replanting on " + soil);

        for (var stump : stumps) {
            helper.setBlock(stump, Blocks.AIR);
        }
    }

    private static int countItems(FoliotEntity spirit) {
        int count = 0;
        for (int i = 0; i < spirit.inventory.size(); i++) {
            count += spirit.inventory.getAmountAsInt(i);
        }
        return count;
    }

    private static void run(GameTestHelper helper, Behavior<FoliotEntity> behaviour, FoliotEntity spirit) {
        var level = helper.getLevel();
        long time = level.getGameTime();
        if (!behaviour.tryStart(level, spirit, time)) {
            return;
        }
        for (int i = 0; i < MAX_BEHAVIOUR_TICKS && behaviour.getStatus() == Behavior.Status.RUNNING; i++) {
            behaviour.tickOrStop(level, spirit, time);
        }
    }
}
