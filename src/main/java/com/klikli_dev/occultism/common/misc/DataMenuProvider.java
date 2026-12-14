/*
 * SPDX-FileCopyrightText: 2026 klikli-dev
 *
 * SPDX-License-Identifier: MIT
 */

package com.klikli_dev.occultism.common.misc;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuConstructor;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.neoforged.neoforge.common.extensions.IMenuProviderExtension;

import java.util.function.Consumer;

public class DataMenuProvider implements MenuProvider, IMenuProviderExtension {
    private final MenuConstructor menuConstructor;
    private final Component title;
    private final Consumer<RegistryFriendlyByteBuf> dataWriter;

    public DataMenuProvider(MenuConstructor menuConstructor, Component title, Consumer<RegistryFriendlyByteBuf> dataWriter) {
        this.menuConstructor = menuConstructor;
        this.title = title;
        this.dataWriter = dataWriter;
    }

    @Override
    public Component getDisplayName() {
        return this.title;
    }

    @Override
    public AbstractContainerMenu createMenu(int containerId, Inventory inventory, Player player) {
        return this.menuConstructor.createMenu(containerId, inventory, player);
    }

    @Override
    public void writeClientSideData(AbstractContainerMenu menu, RegistryFriendlyByteBuf buffer) {
        this.dataWriter.accept(buffer);
    }
}
