/*
 * SPDX-FileCopyrightText: 2026 klikli-dev
 *
 * SPDX-License-Identifier: MIT
 */

package com.klikli_dev.occultism.common.misc;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.SimpleMenuProvider;
import net.neoforged.neoforge.common.extensions.IMenuProviderExtension;

import java.util.function.Consumer;

public class DataMenuProvider extends SimpleMenuProvider implements IMenuProviderExtension {
    private final Consumer<RegistryFriendlyByteBuf> dataWriter;

    public DataMenuProvider(MenuType.MenuSupplier supplier, Component title, Consumer<RegistryFriendlyByteBuf> dataWriter) {
        super(supplier, title);
        this.dataWriter = dataWriter;
    }

    @Override
    public void writeClientSideData(AbstractContainerMenu menu, RegistryFriendlyByteBuf buffer) {
        this.dataWriter.accept(buffer);
    }
}
