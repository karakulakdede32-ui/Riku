package com.riku.riku.item;

import com.riku.riku.RikuMod;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.SimpleTier;

public class RikuTiers {
    public static final Tier BRONZE = new SimpleTier(
            BlockTags.INCORRECT_FOR_IRON_TOOL,
            350, 5.5F, 1.5F, 12,
            () -> Ingredient.of(RikuItems.BRONZE_INGOT.get())
    );

    public static final Tier ELECTRIC = new SimpleTier(
            BlockTags.INCORRECT_FOR_DIAMOND_TOOL,
            800, 8.0F, 2.5F, 16,
            () -> Ingredient.of(RikuItems.COPPER_COIL.get())
    );

    public static final Tier NUCLEAR = new SimpleTier(
            BlockTags.INCORRECT_FOR_NETHERITE_TOOL,
            2500, 10.0F, 4.0F, 20,
            () -> Ingredient.of(RikuItems.URANIUM_INGOT.get())
    );
}
