/*
 * SPDX-FileCopyrightText: 2026 klikli-dev
 *
 * SPDX-License-Identifier: MIT
 */

package com.klikli_dev.occultism.registry;

import com.klikli_dev.occultism.Occultism;
import com.klikli_dev.occultism.common.misc.FireballDispenseBehavior;
import com.klikli_dev.occultism.common.misc.NaturePasteDispenseBehavior;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.core.registries.BuiltInRegistries;
import net.neoforged.neoforge.registries.DeferredRegister;

public class OccultismDispenseBehaviors {
    public static final DeferredRegister<MapCodec<? extends DispenseBehavior>> TYPES =
            DeferredRegister.create(BuiltInRegistries.DISPENSE_BEHAVIOR_TYPE, Occultism.MODID);

    static {
        TYPES.register("fireball", () -> FireballDispenseBehavior.MAP_CODEC);
        TYPES.register("nature_paste", () -> NaturePasteDispenseBehavior.MAP_CODEC);
    }
}
