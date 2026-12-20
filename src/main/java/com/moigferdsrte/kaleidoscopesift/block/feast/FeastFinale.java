package com.moigferdsrte.kaleidoscopesift.block.feast;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayDeque;

public record FeastFinale(ResourceKey<Level> dimension, BlockPos pos, Direction front, int startTick) {
    private static final ArrayDeque<FeastFinale> ACTIVE = new ArrayDeque<>(8);
    private static final DustParticleOptions LIGHT = new DustParticleOptions(0xFFE7A3, 0.65F);

    private static final double[] INLAYS = {5.5, 3.5, 2.5, 0.5, -0.5, -2.5, -3.5, -5.5};

    public static void register() {
        ServerTickEvents.END_SERVER_TICK.register(FeastFinale::tick);
        ServerLifecycleEvents.SERVER_STOPPED.register(server -> ACTIVE.clear());
    }

    static void start(ServerLevel level, BlockPos pos, Direction front) {
        MinecraftServer server = level.getServer();
        FeastFinale finale = new FeastFinale(level.dimension(), pos.immutable(), front, server.getTickCount());
        finale.flash(server, 0);
        ACTIVE.addLast(finale);
    }

    private static void tick(MinecraftServer server) {
        for (int pending = ACTIVE.size(); pending > 0; pending--) {
            FeastFinale finale = ACTIVE.removeFirst();
            int elapsed = server.getTickCount() - finale.startTick;
            if (elapsed > 0 && elapsed % 2 == 0) {
                finale.flash(server, elapsed / 2);
            }
            if (elapsed < (INLAYS.length - 1) * 2) {
                ACTIVE.addLast(finale);
            }
        }
    }

    private void flash(MinecraftServer server, int index) {
        ServerLevel level = server.getLevel(dimension);
        if (level == null || !level.isLoaded(pos)) {
            return;
        }
        Vec3 point = Vec3.atBottomCenterOf(pos).relative(front, 5.5 / 16)
                .relative(front.getClockWise(), INLAYS[index] / 16).add(0, 0.275, 0);
        FeastMusic.spark(level, point, LIGHT);
    }
}
