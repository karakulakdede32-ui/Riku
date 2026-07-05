package com.riku.riku;

import com.riku.riku.block.RikuBlocks;
import com.riku.riku.item.RikuCreativeTab;
import com.riku.riku.item.RikuItems;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(RikuMod.MOD_ID)
public class RikuMod {
    public static final String MOD_ID = "riku";

    public RikuMod(IEventBus modEventBus) {
        RikuItems.ITEMS.register(modEventBus);
        RikuBlocks.BLOCKS.register(modEventBus);
        RikuBlocks.BLOCK_ITEMS.register(modEventBus);
        RikuCreativeTab.TABS.register(modEventBus);
    }

    public static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
    }
}
