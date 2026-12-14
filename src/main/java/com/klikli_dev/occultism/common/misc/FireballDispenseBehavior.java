package com.klikli_dev.occultism.common.misc;

import com.klikli_dev.occultism.Occultism;
import com.klikli_dev.occultism.common.item.tool.FlamingPasteItem;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.Position;
import net.minecraft.core.dispenser.BlockSource;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.common.util.FakePlayer;
import net.neoforged.neoforge.common.util.FakePlayerFactory;

import java.util.List;

public class FireballDispenseBehavior implements DispenseBehavior {
    public static final ResourceKey<List<DispenseBehavior>> KEY = ResourceKey.create(
            Registries.DISPENSE_BEHAVIOR, Identifier.fromNamespaceAndPath(Occultism.MODID, "fireball"));
    public static final FireballDispenseBehavior INSTANCE = new FireballDispenseBehavior();
    public static final MapCodec<FireballDispenseBehavior> MAP_CODEC = MapCodec.unit(INSTANCE);

    private FireballDispenseBehavior() {
    }

    @Override
    public MapCodec<FireballDispenseBehavior> codec() {
        return MAP_CODEC;
    }

    @Override
    public DispenseResult execute(BlockSource source, ItemStack dispensed) {
        if (!(dispensed.getItem() instanceof FlamingPasteItem flamingPasteItem)) {
            return DispenseResult.failure();
        }

        ServerLevel level = source.level();
        Position position = DispenserBlock.getDispensePosition(source, 1.0, Vec3.ZERO);
        FakePlayer fakePlayer = FakePlayerFactory.getMinecraft(level);
        fakePlayer.setPos(position.x(), position.y(), position.z());
        int random = level.getRandom().nextInt(3) + 1;
        var direction = source.state().getValue(DispenserBlock.FACING);
        Projectile.spawnProjectileUsingShoot(flamingPasteItem.asBigProjectile(level, fakePlayer, dispensed, direction, random),
                level, dispensed, direction.getStepX(), direction.getStepY(), direction.getStepZ(),
                1.0F, 0.5F * 0.1F);
        dispensed.hurtAndBreak(random, level, (LivingEntity) null, (item) -> {});
        fakePlayer.remove(Entity.RemovalReason.DISCARDED);
        return DispenseResult.success(dispensed);
    }

    @Override
    public void playSuccessSound(BlockSource source) {
        source.level().levelEvent(1018, source.pos(), 0);
    }
}
