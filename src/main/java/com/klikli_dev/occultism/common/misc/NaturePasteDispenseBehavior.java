/*
 * SPDX-FileCopyrightText: 2026 klikli-dev
 *
 * SPDX-License-Identifier: MIT
 */

package com.klikli_dev.occultism.common.misc;

import com.klikli_dev.occultism.Occultism;
import com.klikli_dev.occultism.common.item.tool.NaturePasteItem;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.dispenser.BlockSource;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.DispenserBlock;

import java.util.List;

public class NaturePasteDispenseBehavior implements DispenseBehavior {
    public static final ResourceKey<List<DispenseBehavior>> KEY = ResourceKey.create(
            Registries.DISPENSE_BEHAVIOR, Identifier.fromNamespaceAndPath(Occultism.MODID, "nature_paste"));
    public static final NaturePasteDispenseBehavior INSTANCE = new NaturePasteDispenseBehavior();
    public static final MapCodec<NaturePasteDispenseBehavior> MAP_CODEC = MapCodec.unit(INSTANCE);

    private NaturePasteDispenseBehavior() {
    }

    @Override
    public MapCodec<NaturePasteDispenseBehavior> codec() {
        return MAP_CODEC;
    }

    @Override
    public DispenseResult execute(BlockSource source, ItemStack dispensed) {
        ServerLevel level = source.level();
        BlockPos target = source.pos().relative(source.state().getValue(DispenserBlock.FACING));
        if (!NaturePasteItem.growCustom(dispensed, level, target)
                && !NaturePasteItem.applyBonemeal(dispensed, level, target, null)
                && !NaturePasteItem.growWaterPlant(dispensed, level, target, null)) {
            return DispenseResult.failure();
        }

        if (!level.isClientSide()) {
            dispensed.hurtAndBreak(1, level, null, (item) -> {});
            level.levelEvent(1505, target, 15);
        }

        return DispenseResult.success(dispensed);
    }
}
