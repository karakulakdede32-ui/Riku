package com.riku.riku.age;

import com.riku.riku.RikuMod;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@EventBusSubscriber(modid = RikuMod.MOD_ID)
public class AgeManager {
    private static final Map<UUID, Age> playerAges = new HashMap<>();

    public static Age getAge(Player player) {
        return playerAges.getOrDefault(player.getUUID(), Age.STONE);
    }

    public static boolean setAge(Player player, Age age) {
        Age current = getAge(player);
        if (age.getTier() > current.getTier()) {
            playerAges.put(player.getUUID(), age);
            if (player instanceof ServerPlayer serverPlayer) {
                serverPlayer.sendSystemMessage(age.displayName()
                        .copy().withStyle(style -> style.withBold(true)), true);
            }
            return true;
        }
        return false;
    }

    public static boolean advanceAge(Player player) {
        Age current = getAge(player);
        return setAge(player, current.next());
    }

    public static boolean hasAge(Player player, Age required) {
        return getAge(player).getTier() >= required.getTier();
    }

    @SubscribeEvent
    public static void onPlayerClone(PlayerEvent.Clone event) {
        if (event.isWasDeath()) {
            UUID uuid = event.getOriginal().getUUID();
            if (playerAges.containsKey(uuid)) {
                playerAges.put(event.getEntity().getUUID(), playerAges.get(uuid));
            }
        }
    }

    @SubscribeEvent
    public static void onPlayerRespawn(PlayerEvent.PlayerRespawnEvent event) {
        // Age persists via onPlayerClone
    }
}
