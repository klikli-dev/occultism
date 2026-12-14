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
import com.klikli_dev.occultism.api.common.data.OtherworldBlockTier;
import com.klikli_dev.occultism.common.entity.familiar.IFamiliar;
import com.klikli_dev.occultism.registry.*;
import com.klikli_dev.occultism.registry.OccultismTags.Entities;
import com.klikli_dev.occultism.integration.curios.CuriosUtil;
import com.klikli_dev.occultism.util.FamiliarUtil;
import com.klikli_dev.occultism.util.ItemNBTUtil;
import com.klikli_dev.occultism.util.OtherworldUtil;
import com.klikli_dev.occultism.util.RandomUtil;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.util.TriState;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.ResolvableProfile;
import net.minecraft.world.item.component.TypedEntityData;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import net.neoforged.neoforge.event.entity.living.LivingDropsEvent;
import net.neoforged.neoforge.event.entity.living.LivingExperienceDropEvent;
import net.neoforged.neoforge.event.entity.player.ItemEntityPickupEvent.Pre;
import net.neoforged.neoforge.event.level.block.BreakBlockEvent;

@EventBusSubscriber(modid = Occultism.MODID)
public class LootEventHandler {

    private static final int BLACKSMITH_REPAIR_PER_CHARGE = 2;
    private static final long NO_REPAIR_TARGET = -1;

    @SubscribeEvent
    public static void onExpDrop(LivingExperienceDropEvent event) {
        if (event.getDroppedExperience() == 0)
            return;

        Player attackingPlayer = event.getAttackingPlayer();
        if (attackingPlayer != null) {
            MobEffectInstance greed = attackingPlayer.getEffect(OccultismEffects.DRAGON_GREED);
            if (greed == null)
                return;
            event.setDroppedExperience((event.getDroppedExperience() * (greed.getAmplifier() + 1)));
        }
    }

    @SubscribeEvent
    public static void giveStoneToBlacksmith(Pre event) {
        double chargesPerStone = Occultism.SERVER_CONFIG.familiar.blacksmithFamiliarRepairChance.get();
        if (chargesPerStone <= 0)
            return;

        ItemEntity entity = event.getItemEntity();
        ItemStack stack = entity.getItem();
        if (!(stack.is(Tags.BlockItems.COBBLESTONES.item()) || stack.is(Tags.BlockItems.STONES.item())))
            return;

        var pickup = event.canPickup();
        if (pickup.isFalse() || (pickup.isDefault() && entity.hasPickUpDelay()))
            return;

        Player player = event.getPlayer();
        var target = entity.getTarget();
        if (target != null && !target.equals(player.getUUID()))
            return; // stack meant for other player

        var blacksmith = OccultismEntities.BLACKSMITH_FAMILIAR.get();
        if (!FamiliarUtil.isFamiliarEnabled(player, blacksmith) || !FamiliarUtil.hasFamiliar(player, blacksmith))
            return;

        long charges = (long) RandomUtil.stochasticRound(stack.getCount() * chargesPerStone, player.getRandom());
        long repairBudget = Math.min(charges, Long.MAX_VALUE / BLACKSMITH_REPAIR_PER_CHARGE)
                * BLACKSMITH_REPAIR_PER_CHARGE;
        long remainingRepair = repairEquipment(player, repairBudget);
        if (remainingRepair == NO_REPAIR_TARGET)
            return;

        long chargesUsed = Math.ceilDiv(repairBudget - remainingRepair, BLACKSMITH_REPAIR_PER_CHARGE);
        // An eligible repair attempt consumes the offered stones even if the roll grants no charges.
        int stonesUsed = repairBudget == 0 ? stack.getCount()
                : (int) Math.min(stack.getCount(), Math.ceil(chargesUsed / chargesPerStone));

        stack.shrink(stonesUsed);
        if (stack.isEmpty()) {
            event.setCanPickup(TriState.FALSE);
            entity.discard();
        }
    }

    private static long repairEquipment(Player player, long remainingRepair) {
        boolean hasRepairTarget = false;
        for (ItemStack stack : player.getInventory().getNonEquipmentItems()) {
            if (!stack.isDamaged())
                continue;

            hasRepairTarget = true;
            int damage = stack.getDamageValue();
            int repair = (int) Math.min(damage, remainingRepair);
            if (repair > 0)
                stack.setDamageValue(damage - repair);
            remainingRepair -= repair;
            if (remainingRepair == 0)
                break;
        }
        return hasRepairTarget ? remainingRepair : NO_REPAIR_TARGET;
    }

    @SubscribeEvent
    public static void breakSpecialBlocks(BreakBlockEvent event) {
        Player player = event.getPlayer();
        if (player.isCreative())
            return;

        if (event.getState().is(OccultismTags.Blocks.OTHERWORLD_COLLECTS)) {
            OtherworldBlockTier toolTier = OtherworldUtil.getToolLevel(
                    player.getItemInHand(player.getUsedItemHand()));
            OtherworldBlockTier staffTier = CuriosUtil.hasStaff(player) ?
                    OtherworldBlockTier.TWO : OtherworldBlockTier.NONE;

            if (OtherworldBlockTier.max(toolTier, staffTier) != OtherworldBlockTier.NONE) {
                Level level = (Level) event.getLevel();
                BlockPos pos = event.getPos();
                ItemEntity itementity = new ItemEntity(level, pos.getX(), pos.getY(), pos.getZ(),
                        new ItemStack(event.getState().getBlock()));
                level.addFreshEntity(itementity);
                level.setBlock(pos, Blocks.AIR.defaultBlockState(), 1);
                event.setCanceled(true);
            }
        }
    }


    @SubscribeEvent
    public static void playerHead(LivingDeathEvent event) {
        if (event.getEntity() instanceof Player player
                && event.getSource().getWeaponItem() != null
                && event.getSource().getWeaponItem().is(OccultismTags.Items.TOOLS_KNIFE_IESNIUM)
                && !event.isCanceled()) {

            ItemStack head = new ItemStack(Items.PLAYER_HEAD);
            ResolvableProfile resolvable = ResolvableProfile.createResolved(player.getGameProfile());
            head.set(DataComponents.PROFILE, resolvable);
            ItemEntity itemEntity = new ItemEntity(
                    player.level(),
                    player.getX(), player.getY(), player.getZ(),
                    head
            );
            player.level().addFreshEntity(itemEntity);
        }
    }

    @SubscribeEvent
    public static void handleCapturing(LivingDropsEvent event) {
        Entity killer = event.getSource().getEntity();
        LivingEntity killed = event.getEntity();

        if (killer instanceof LivingEntity living) {
            int level = living.getWeaponItem().getEnchantmentLevel(killed.level().holderOrThrow(OccultismEnchantments.FRACTURE_SOUL));
            if (level == 0 || killed.getType().builtInRegistryHolder().is(Entities.SOUL_SHATTERED_DENY_LIST) || killed instanceof IFamiliar || killed instanceof Player) {
                return;
            }

            if (killed.level().getRandom().nextFloat() < (float) (level * Occultism.SERVER_CONFIG.itemSettings.shatteredSoulChance.get())) {
                var shard = new ItemStack(OccultismItems.SOUL_SHATTERED_ITEM.get());
                var health = killed.getHealth();
                killed.setHealth(killed.getMaxHealth()); //simulate a healthy mob to avoid death on respawn
                var entityData = new CompoundTag();
                var id = killed.getEncodeId();
                if (id != null)
                    entityData.putString("id", id);
                // 26.1: saveWithoutId now takes ValueOutput instead of CompoundTag
                var output = ItemNBTUtil.getReducedTagValueOutput(killed.registryAccess());
                killed.saveWithoutId(output);
                entityData = output.buildResult();
                shard.set(DataComponents.ENTITY_DATA, TypedEntityData.of(killed.getType(), entityData));
                shard.set(OccultismDataComponents.SOUL_VALUE, (int) killed.getMaxHealth());
                killed.setHealth(health); //stop healthy simulation to mob die
                event.getDrops().add(new ItemEntity(killed.level(), killed.getX(), killed.getY(), killed.getZ(), shard));
            }
        }
    }
}
