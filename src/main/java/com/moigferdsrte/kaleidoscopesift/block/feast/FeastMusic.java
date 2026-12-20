package com.moigferdsrte.kaleidoscopesift.block.feast;

import com.moigferdsrte.kaleidoscopesift.effect.TideSense;
import com.moigferdsrte.kaleidoscopesift.init.KSSound;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.phys.Vec3;

public class FeastMusic {
    private static final int[] MELODY = {0, 2, 6, 5, 4, 1, 3, 7};
    private static final float[] PITCH = {0.707107F, 0.840896F, 0.943874F, 1F, 0.890899F, 1.259921F, 1.189207F, 1.334840F};
    private static final int[] COLORS = {0x60D5A5, 0xFF869D, 0x8FCFFF};
    private static final double[] LATERAL = {4.5, 0.5, -4.0};

    private FeastMusic() {
    }

    static void play(ServerLevel level, BlockPos pos, Direction front, int course, int bite) {
        float pitch = PITCH[MELODY[bite]];
        level.playSound(null, pos, KSSound.bite(bite), SoundSource.BLOCKS, 0.8F, pitch);

        Direction left = front.getClockWise();
        Vec3 center = Vec3.atBottomCenterOf(pos).relative(left, LATERAL[course] / 16.0).add(0, 0.31, 0);
        level.sendParticles(ParticleTypes.GLOW, center.x, center.y, center.z, 2, 0.02, 0.01, 0.02, 0.01);
        if (TideSense.phase(level) == course) {
            level.playSound(null, center.x, center.y, center.z, KSSound.ECHO, SoundSource.BLOCKS, 0.45F, pitch * 0.75F);
            showCourse(level, center, left, course);
        }
        if (bite == MELODY.length - 1) {
            FeastFinale.start(level, pos, front);
        }
    }

    static void playGlass(ServerPlayer diner, BlockPos pos, int bite) {
        diner.connection.send(new ClientboundSoundPacket(KSSound.GLASS, SoundSource.PLAYERS,
                pos.getX() + 0.5, pos.getY() + 0.25, pos.getZ() + 0.5,
                0.55F, PITCH[MELODY[bite]], diner.getRandom().nextLong()));
    }

    private static void showCourse(ServerLevel level, Vec3 center, Direction left, int course) {
        DustParticleOptions dust = new DustParticleOptions(COLORS[course], course == 1 ? 0.65F : 0.4F);
        for (int i = -1; i <= 1; i++) {
            switch (course) {
                case 0 -> {
                    if (i != 0) {
                        spark(level, center.relative(left, i * 0.05).add(0, 0.05, 0), dust);
                        spark(level, center.relative(left, i * 0.10).add(0, 0.12, 0), dust);
                    }
                }
                case 1 -> spark(level, center.relative(left, i * 0.09).add(0, i == 0 ? 0.15 : 0.06, 0), dust);
                case 2 -> {
                    Vec3 origin = center.relative(left, i * 0.1);
                    spark(level, origin, dust);
                    spark(level, origin.relative(left, 0.045).add(0, 0.08, 0), dust);
                    spark(level, origin.add(0, 0.16, 0), dust);
                }
            }
        }
    }

    static void spark(ServerLevel level, Vec3 point, DustParticleOptions dust) {
        level.sendParticles(dust, point.x, point.y, point.z, 1, 0, 0, 0, 0);
    }
}
