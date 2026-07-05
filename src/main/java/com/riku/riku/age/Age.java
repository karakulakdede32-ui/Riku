package com.riku.riku.age;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;

public enum Age {
    STONE(0, "stone", ChatFormatting.GRAY),
    STEAM(1, "steam", ChatFormatting.GOLD),
    ELECTRICITY(2, "electricity", ChatFormatting.AQUA),
    NUCLEAR(3, "nuclear", ChatFormatting.GREEN);

    private final int tier;
    private final String name;
    private final ChatFormatting color;

    Age(int tier, String name, ChatFormatting color) {
        this.tier = tier;
        this.name = name;
        this.color = color;
    }

    public int getTier() {
        return tier;
    }

    public String getName() {
        return name;
    }

    public ChatFormatting getColor() {
        return color;
    }

    public MutableComponent displayName() {
        return Component.translatable("age.riku." + name).withStyle(color);
    }

    public static Age byTier(int tier) {
        for (Age age : values()) {
            if (age.tier == tier) return age;
        }
        return STONE;
    }

    public Age next() {
        int nextTier = Math.min(tier + 1, values().length - 1);
        return byTier(nextTier);
    }
}
