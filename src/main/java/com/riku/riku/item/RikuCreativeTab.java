package com.riku.riku.item;

import com.riku.riku.RikuMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class RikuCreativeTab {
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, RikuMod.MOD_ID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> RIKU_TAB = TABS.register("riku_tab",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("creativetab.riku"))
                    .icon(() -> new ItemStack(RikuItems.GEAR.get()))
                    .displayItems((params, output) -> {
                        RikuItems.ITEMS.getEntries().forEach(entry -> output.accept(entry.get()));
                    })
                    .build());
}
