package com.riku.riku.block;

import com.riku.riku.RikuMod;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.FurnaceBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class RikuBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(RikuMod.MOD_ID);
    public static final DeferredRegister.Items BLOCK_ITEMS = DeferredRegister.createItems(RikuMod.MOD_ID);

    // ====== STONE AGE ======
    public static final DeferredBlock<Block> CAMPFIRE_FURNACE = register("campfire_furnace",
            () -> new FurnaceBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.FURNACE).lightLevel(state -> 13)));
    public static final DeferredBlock<Block> CRUSHED_STONE = register("crushed_stone",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.COBBLESTONE)));

    // ====== STEAM AGE ======
    public static final DeferredBlock<Block> BRONZE_BLOCK = register("bronze_block",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.COPPER_BLOCK)));
    public static final DeferredBlock<Block> BOILER = register("boiler",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK)));
    public static final DeferredBlock<Block> STEAM_FURNACE = register("steam_furnace",
            () -> new FurnaceBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.FURNACE).lightLevel(state -> 13)));

    // ====== ELECTRICITY AGE ======
    public static final DeferredBlock<Block> GENERATOR = register("generator",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).lightLevel(state -> 13)));
    public static final DeferredBlock<Block> SOLAR_PANEL = register("solar_panel",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.SMOOTH_STONE)));
    public static final DeferredBlock<Block> CABLE = register("cable",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BARS)));
    public static final DeferredBlock<Block> ELECTRIC_FURNACE = register("electric_furnace",
            () -> new FurnaceBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.FURNACE).lightLevel(state -> 15)));

    // ====== NUCLEAR AGE ======
    public static final DeferredBlock<Block> URANIUM_ORE = register("uranium_ore",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_DIAMOND_ORE)
                    .lightLevel(state -> 2).strength(5.0F, 6.0F)));
    public static final DeferredBlock<Block> NUCLEAR_REACTOR = register("nuclear_reactor",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK)
                    .lightLevel(state -> 8).strength(6.0F, 10.0F)));
    public static final DeferredBlock<Block> REINFORCED_GLASS = register("reinforced_glass",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).strength(3.0F)));
    public static final DeferredBlock<Block> RADIOACTIVE_WASTE = register("radioactive_waste",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.MAGMA_BLOCK)
                    .lightLevel(state -> 4).strength(1.5F)));

    private static <T extends Block> DeferredBlock<T> register(String name, Supplier<T> block) {
        DeferredBlock<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> DeferredItem<Item> registerBlockItem(String name, DeferredBlock<T> block) {
        return BLOCK_ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }
}
