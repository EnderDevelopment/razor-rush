package com.example.momentummod;

import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

public final class ModEvents {
    private static final double MAX_SPEED = 1.5;
    private static final double SPEED_INCREMENT = 0.01;

    private ModEvents() {
    }

    public static void init() {
        PlayerBlockBreakEvents.AFTER.register((world, player, pos, state, blockEntity) -> {
            handlePlayerMovement(player);
        });
    }

    private static void handlePlayerMovement(Player player) {
        Vec3 motion = player.getDeltaMovement();
        double currentSpeed = motion.length();

        if (currentSpeed < MAX_SPEED) {
            double newSpeed = Math.min(currentSpeed + SPEED_INCREMENT, MAX_SPEED);
            Vec3 newMotion = motion.normalize().scale(newSpeed);
            player.setDeltaMovement(newMotion);
        }
    }
}