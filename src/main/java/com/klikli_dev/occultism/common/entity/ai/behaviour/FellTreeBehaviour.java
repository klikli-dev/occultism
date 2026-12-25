package com.klikli_dev.occultism.common.entity.ai.behaviour;

import com.klikli_dev.occultism.Occultism;
import com.klikli_dev.occultism.common.entity.ai.BrainUtil;
import com.klikli_dev.occultism.common.entity.ai.sensor.NearestTreeSensor;
import com.klikli_dev.occultism.common.entity.spirit.SpiritEntity;
import com.klikli_dev.occultism.registry.OccultismMemoryTypes;
import com.mojang.datafixers.util.Pair;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Direction.Plane;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.component.SwingAnimation;
import net.minecraft.world.entity.ai.behavior.BlockPosTracker;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.entity.ai.memory.MemoryStatus;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

import java.util.*;

public class FellTreeBehaviour<E extends SpiritEntity> extends ExtendedBehaviour<E> {
    public static final double FELL_TREE_RANGE_SQUARE = Math.pow(3.5, 2); //we're comparing to square distance

    private static final List<Pair<MemoryModuleType<?>, MemoryStatus>> MEMORY_REQUIREMENTS = ObjectArrayList.of(
            Pair.of(OccultismMemoryTypes.NEAREST_TREE.get(), MemoryStatus.VALUE_PRESENT));

    protected int breakingTime;
    protected int previousBreakProgress;
    protected BlockPos breakProgressPos;

    public FellTreeBehaviour() {
        super(MEMORY_REQUIREMENTS, 200);
    }

    @Override
    protected boolean checkExtraStartConditions(ServerLevel level, E entity) {
        var treePos = BrainUtil.getMemory(entity, OccultismMemoryTypes.NEAREST_TREE.get());
        var dist = entity.distanceToSqr(Vec3.atCenterOf(treePos));
        return dist <= FellTreeBehaviour.FELL_TREE_RANGE_SQUARE;
    }


    protected boolean shouldKeepRunning(E entity) {
        return BrainUtil.hasMemory(entity, OccultismMemoryTypes.NEAREST_TREE.get());
    }

    @Override
    protected void tick(E entity) {
        var treePos = BrainUtil.getMemory(entity, OccultismMemoryTypes.NEAREST_TREE.get());
        if (NearestTreeSensor.isLog(entity.level(), treePos)) {
            BrainUtil.setMemory(entity, MemoryModuleType.LOOK_TARGET, new BlockPosTracker(treePos));
            this.breakingTime++;
            entity.swing(InteractionHand.MAIN_HAND, SwingAnimation.DEFAULT, true);
            int i = (int) ((float) this.breakingTime / 160.0F * 10.0F);
            if (this.breakingTime % 20 == 0) {
                SoundEvents.WOOD.hitSound().ifPresent(sound -> entity.playSound(sound, 1, 1));
                entity.playSound(SoundEvents.PLAYER_ATTACK_SWEEP, 1, 0.5F);
            }
            if (i != this.previousBreakProgress) {
                entity.level().destroyBlockProgress(entity.getId(), treePos, i);
                this.previousBreakProgress = i;
                this.breakProgressPos = treePos;
            }
            if (this.breakingTime == 160) {
                SoundEvents.WOOD.breakSound().ifPresent(sound -> entity.playSound(sound, 1, 1));
                List<BlockPos> stump = new ArrayList<>(List.of());
                this.addAllStump(treePos, entity.level(), stump);
                this.fellTree(entity, treePos);
                var felled = BrainUtil.getMemory(entity, OccultismMemoryTypes.LAST_FELLED_TREE.get());
                if (felled != null) {
                    felled.addAll(stump);
                } else {
                    felled = stump;
                }
                BrainUtil.setMemory(entity, OccultismMemoryTypes.LAST_FELLED_TREE.get(), felled);
                this.doStop((ServerLevel) entity.level(), entity, entity.level().getGameTime());
                //we stop here (even though the above condition would save us) because sensor might reset last felled tree meanwhile
            }

        } else {
            //if the tree is gone, just stop and reset.
            this.doStop((ServerLevel) entity.level(), entity, entity.level().getGameTime());
        }
    }

    protected void start(E entity) {
        this.breakingTime = 0;
        this.previousBreakProgress = -1;
    }

    protected void stop(E entity) {
        BrainUtil.clearMemory(entity, OccultismMemoryTypes.NEAREST_TREE.get());
        if (this.breakProgressPos != null) {
            entity.level().destroyBlockProgress(entity.getId(), this.breakProgressPos, -1);
            this.breakProgressPos = null;
        }
    }

    private static boolean isWithinFellArea(BlockPos origin, BlockPos pos) {
        int dx = pos.getX() - origin.getX();
        int dz = pos.getZ() - origin.getZ();
        int maxDistance = Occultism.SERVER_CONFIG.lumberjack.maxFellHorizontalDistance.getAsInt();
        return dx * dx + dz * dz <= maxDistance * maxDistance;
    }

    private void fellTree(E entity, BlockPos treePos) {
        Level level = entity.level();
        BlockPos base = treePos;
        Queue<BlockPos> blocks = new ArrayDeque<>();
        Set<BlockPos> visited = new HashSet<>();
        blocks.add(base);
        int felled = 0;
        int maxFelledBlocks = Occultism.SERVER_CONFIG.lumberjack.maxFelledBlocks.getAsInt();

        while (!blocks.isEmpty() && felled < maxFelledBlocks) {

            BlockPos pos = blocks.remove();
            if (!visited.add(pos)) {
                continue;
            }

            if (!level.hasChunkAt(pos) || !isWithinFellArea(treePos, pos)) {
                continue;
            }

            if (!NearestTreeSensor.isLog(level, pos)) {
                continue;
            }

            for (Direction facing : Plane.HORIZONTAL) {
                BlockPos pos2 = pos.relative(facing);
                if (!visited.contains(pos2)) {
                    blocks.add(pos2);
                }
            }

            for (int x = 0; x < 3; x++) {
                for (int z = 0; z < 3; z++) {
                    BlockPos pos2 = pos.offset(-1 + x, 1, -1 + z);
                    if (!visited.contains(pos2)) {
                        blocks.add(pos2);
                    }
                }
            }

            level.destroyBlock(pos, true);
            felled++;
        }

    }

    private void addAllStump(BlockPos pos, Level level, List<BlockPos> list) {
        Deque<BlockPos> toVisit = new ArrayDeque<>();
        Set<BlockPos> visited = new HashSet<>();
        toVisit.add(pos);
        //the trunk we chopped is a stump too, otherwise trees with a single trunk are never replanted
        visited.add(pos);
        list.add(pos);

        int maxFelledBlocks = Occultism.SERVER_CONFIG.lumberjack.maxFelledBlocks.getAsInt();

        while (!toVisit.isEmpty() && list.size() < maxFelledBlocks) {
            BlockPos current = toVisit.remove();
            for (Direction facing : Plane.HORIZONTAL) {
                BlockPos posR = current.relative(facing);
                if (visited.add(posR)
                        && level.hasChunkAt(posR)
                        && isWithinFellArea(pos, posR)
                        && NearestTreeSensor.isLog(level, posR)
                        && NearestTreeSensor.isTreeSoil(level, posR.below())) {
                    list.add(posR);
                    toVisit.add(posR);
                }
            }
        }
    }

}
