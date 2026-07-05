package com.riku.riku.item;

import com.riku.riku.RikuMod;
import com.riku.riku.age.Age;
import net.minecraft.world.item.*;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class RikuItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(RikuMod.MOD_ID);

    // ====== STONE AGE ======
    public static final DeferredItem<Item> PLANT_FIBER = register("plant_fiber", Age.STONE);
    public static final DeferredItem<Item> STONE_CORE = register("stone_core", Age.STONE);
    public static final DeferredItem<Item> CRUDE_PICKAXE = register("crude_pickaxe",
            () -> new PickaxeItem(Tiers.STONE, new Item.Properties().attributes(PickaxeItem.createAttributes(Tiers.STONE, 1, -2.8F))));
    public static final DeferredItem<Item> FLINT_HATCHET = register("flint_hatchet",
            () -> new AxeItem(Tiers.STONE, new Item.Properties().attributes(AxeItem.createAttributes(Tiers.STONE, 6, -3.2F))));
    public static final DeferredItem<Item> STONE_BLADE = register("stone_blade",
            () -> new SwordItem(Tiers.STONE, new Item.Properties().attributes(SwordItem.createAttributes(Tiers.STONE, 3, -2.4F))));

    // ====== STEAM AGE ======
    public static final DeferredItem<Item> BRONZE_INGOT = register("bronze_ingot", Age.STEAM);
    public static final DeferredItem<Item> STEAM_CORE = register("steam_core", Age.STEAM);
    public static final DeferredItem<Item> BRONZE_PICKAXE = register("bronze_pickaxe",
            () -> new PickaxeItem(RikuTiers.BRONZE, new Item.Properties().attributes(PickaxeItem.createAttributes(RikuTiers.BRONZE, 2, -2.8F))));
    public static final DeferredItem<Item> BRONZE_AXE = register("bronze_axe",
            () -> new AxeItem(RikuTiers.BRONZE, new Item.Properties().attributes(AxeItem.createAttributes(RikuTiers.BRONZE, 7, -3.1F))));
    public static final DeferredItem<Item> BRONZE_SWORD = register("bronze_sword",
            () -> new SwordItem(RikuTiers.BRONZE, new Item.Properties().attributes(SwordItem.createAttributes(RikuTiers.BRONZE, 4, -2.4F))));
    public static final DeferredItem<Item> GEAR = register("gear", Age.STEAM);

    // ====== ELECTRICITY AGE ======
    public static final DeferredItem<Item> COPPER_COIL = register("copper_coil", Age.ELECTRICITY);
    public static final DeferredItem<Item> CIRCUIT_BOARD = register("circuit_board", Age.ELECTRICITY);
    public static final DeferredItem<Item> BATTERY = register("battery", Age.ELECTRICITY);
    public static final DeferredItem<Item> MOTOR = register("motor", Age.ELECTRICITY);
    public static final DeferredItem<Item> ELECTRIC_PICKAXE = register("electric_pickaxe",
            () -> new PickaxeItem(RikuTiers.ELECTRIC, new Item.Properties()
                    .attributes(PickaxeItem.createAttributes(RikuTiers.ELECTRIC, 3, -2.6F))
                    .durability(RikuTiers.ELECTRIC.getUses())));

    // ====== NUCLEAR AGE ======
    public static final DeferredItem<Item> URANIUM_INGOT = register("uranium_ingot", Age.NUCLEAR);
    public static final DeferredItem<Item> PLUTONIUM_INGOT = register("plutonium_ingot", Age.NUCLEAR);
    public static final DeferredItem<Item> NUCLEAR_CORE = register("nuclear_core", Age.NUCLEAR);
    public static final DeferredItem<Item> FUEL_ROD = register("fuel_rod", Age.NUCLEAR);
    public static final DeferredItem<Item> NUCLEAR_PICKAXE = register("nuclear_pickaxe",
            () -> new PickaxeItem(RikuTiers.NUCLEAR, new Item.Properties()
                    .attributes(PickaxeItem.createAttributes(RikuTiers.NUCLEAR, 5, -2.4F))
                    .durability(RikuTiers.NUCLEAR.getUses())));

    private static DeferredItem<Item> register(String name, Age age) {
        return ITEMS.register(name, () -> new Item(new Item.Properties()));
    }

    private static DeferredItem<Item> register(String name, Supplier<Item> supplier) {
        return ITEMS.register(name, supplier);
    }
}
