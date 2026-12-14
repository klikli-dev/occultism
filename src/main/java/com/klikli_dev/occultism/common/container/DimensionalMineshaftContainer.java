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

package com.klikli_dev.occultism.common.container;

import com.klikli_dev.occultism.common.blockentity.DimensionalMineshaftBlockEntity;
import com.klikli_dev.occultism.registry.OccultismContainers;
import com.klikli_dev.occultism.registry.OccultismRecipes;
import com.klikli_dev.occultism.util.RecipeUtil;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.transfer.item.ItemStacksResourceHandler;
import net.neoforged.neoforge.transfer.item.ResourceHandlerSlot;

public class DimensionalMineshaftContainer extends AbstractContainerMenu {

    public ItemStacksResourceHandler inputHandler;
    public ItemStacksResourceHandler outputHandler;
    public DimensionalMineshaftBlockEntity otherworldMiner;
    public Inventory playerInventory;

    public DimensionalMineshaftContainer(int id, Inventory playerInventory,
                                         DimensionalMineshaftBlockEntity otherworldMiner) {
        super(OccultismContainers.OTHERWORLD_MINER.get(), id);
        this.playerInventory = playerInventory;
        this.otherworldMiner = otherworldMiner;
        this.inputHandler = otherworldMiner.inputHandler;
        this.outputHandler = otherworldMiner.outputHandler;

        this.setupMinerInventory();
        this.setupPlayerInventorySlots(playerInventory.player);
        this.setupPlayerHotbar(playerInventory.player);
    }

    @Override
    public boolean stillValid(Player player) {
        return !this.otherworldMiner.isRemoved()
                && this.otherworldMiner.getLevel() != null
                && this.otherworldMiner.getLevel().getBlockEntity(this.otherworldMiner.getBlockPos()) == this.otherworldMiner
                && player.distanceToSqr(this.otherworldMiner.getBlockPos().getX() + 0.5D,
                this.otherworldMiner.getBlockPos().getY() + 0.5D,
                this.otherworldMiner.getBlockPos().getZ() + 0.5D) <= 64.0D;
    }

    @Override
    public ItemStack quickMoveStack(Player playerIn, int index) {
        ItemStack itemstack = ItemStack.EMPTY;
        Slot slot = this.slots.get(index);
        if (slot != null && slot.hasItem()) {
            ItemStack itemstack1 = slot.getItem();
            itemstack = itemstack1.copy();
            if (index < this.outputHandler.size()) {
                //+1 because we have the input handler slot after the output hander slots
                if (!this.moveItemStackTo(itemstack1, this.outputHandler.size() + 1, this.slots.size(), true)) {
                    return ItemStack.EMPTY;
                }
            }
            //input handler slot is exactly at last output handler slot + 1
            else if (index == this.outputHandler.size()) {
                if (!this.moveItemStackTo(itemstack1, this.outputHandler.size() + 1, this.slots.size(), true)) {
                    return ItemStack.EMPTY;
                }
            }
            //only the input handler slot accepts player items, output slots must never be merged into
            else if (!this.moveItemStackTo(itemstack1, this.outputHandler.size(), this.outputHandler.size() + 1, false)) {
                return ItemStack.EMPTY;
            }

            if (itemstack1.isEmpty()) {
                slot.set(ItemStack.EMPTY);
            } else {
                slot.setChanged();
            }
        }

        return itemstack;
    }

    protected void setupPlayerInventorySlots(Player player) {
        int playerInventoryTop = 109;
        int playerInventoryLeft = 8;

        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 9; j++)
                this.addSlot(new Slot(player.getInventory(), j + i * 9 + 9, playerInventoryLeft + j * 18,
                        playerInventoryTop + i * 18, Slot.Section.INVENTORY));
    }

    protected void setupPlayerHotbar(Player player) {
        int hotbarTop = 167;
        int hotbarLeft = 8;
        for (int i = 0; i < 9; i++)
            this.addSlot(new Slot(player.getInventory(), i, hotbarLeft + i * 18, hotbarTop, Slot.Section.HOTBAR));
    }

    protected void setupMinerInventory() {
        int outputGridTop = 32;
        int outputGridLeft = 98;
        int index = 0;

        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 3; ++j) {
                this.addSlot(
                        new OutputSlot(this.otherworldMiner.outputHandler, index++, outputGridLeft + j * 18, outputGridTop + i * 18));
            }
        }

        this.addSlot(new InputSlot(this.otherworldMiner.inputHandler, 0, 26, 50));
    }

    public class InputSlot extends ResourceHandlerSlot {

        public InputSlot(ItemStacksResourceHandler itemHandler, int index, int xPosition, int yPosition) {
            super(itemHandler, itemHandler::set, index, xPosition, yPosition, Slot.Section.INPUT);
        }

        public boolean mayPlace(ItemStack stack) {
            return RecipeUtil.isValidIngredient(DimensionalMineshaftContainer.this.otherworldMiner.getLevel(), OccultismRecipes.MINER_TYPE.get(), stack);
        }

    }

    public class OutputSlot extends ResourceHandlerSlot {

        public OutputSlot(ItemStacksResourceHandler itemHandler, int index, int xPosition, int yPosition) {
            super(itemHandler, itemHandler::set, index, xPosition, yPosition, Slot.Section.RESULT);
        }

        public boolean mayPlace(ItemStack stack) {
            return false;
        }

    }
}
