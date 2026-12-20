package com.moigferdsrte.kaleidoscopesift.effect;

import com.moigferdsrte.kaleidoscopesift.SiftProgress;
import com.moigferdsrte.kaleidoscopesift.init.KSAttachment;
import com.moigferdsrte.kaleidoscopesift.init.KSBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.GlobalPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.NonNull;

public class HearthEcho extends MobEffect {
    private static final String[] DIRECTIONS = {"east", "se", "south", "sw", "west", "nw", "north", "ne"};
    private static final String PREFIX = "message.kaleidoscope_sift.";

    public HearthEcho() {
        super(MobEffectCategory.BENEFICIAL, 0xF3A662);
    }

    public static void toggle(ServerPlayer player, BlockPos pos) {
        GlobalPos target = GlobalPos.of(player.level().dimension(), pos.immutable());
        if (target.equals(player.getAttached(KSAttachment.HEARTH))) {
            player.removeAttached(KSAttachment.HEARTH);
            player.sendOverlayMessage(Component.translatable(PREFIX + "unmarked"));
        } else {
            player.setAttached(KSAttachment.HEARTH, target);
            player.sendOverlayMessage(Component.translatable(PREFIX + "marked"));
            SiftProgress.grant(player, "mark_hearth");
        }
        player.setAttached(KSAttachment.NEXT_HEARTH_PING, player.level().getGameTime() + 40);
    }

    @Override
    public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
        return duration % 5 == 0;
    }

    @Override
    public boolean applyEffectTick(@NonNull ServerLevel level, @NonNull LivingEntity entity, int amplifier) {
        if (entity instanceof ServerPlayer player && player.isShiftKeyDown()
                && level.getGameTime() >= player.getAttachedOrElse(KSAttachment.NEXT_HEARTH_PING, 0L)) {
            player.setAttached(KSAttachment.NEXT_HEARTH_PING, level.getGameTime() + 40);
            locate(player, level);
        }
        return true;
    }

    private static void locate(ServerPlayer player, ServerLevel level) {
        GlobalPos hearth = player.getAttached(KSAttachment.HEARTH);
        if (hearth == null) {
            player.sendOverlayMessage(Component.translatable(PREFIX + "no_hearth"));
            return;
        }
        if (hearth.dimension() != level.dimension()) {
            String key = hearth.dimension() == Level.OVERWORLD || hearth.dimension() == Level.NETHER
                    || hearth.dimension() == Level.END ? PREFIX + hearth.dimension().identifier().getPath()
                    : hearth.dimension().identifier().toLanguageKey("dimension");
            Component dimension = Component.translatableWithFallback(key, hearth.dimension().identifier().toString());
            player.sendOverlayMessage(Component.translatable(PREFIX + "elsewhere", dimension));
            return;
        }
        BlockPos pos = hearth.pos();
        boolean loaded = level.isLoaded(pos);
        if (loaded && !level.getBlockState(pos).is(KSBlock.SIFT_STOVE)) {
            player.removeAttached(KSAttachment.HEARTH);
            player.sendOverlayMessage(Component.translatable(PREFIX + "gone"));
            return;
        }
        Vec3 offset = Vec3.atCenterOf(pos).subtract(player.position());
        double distance = offset.length();
        if (distance <= 6) {
            player.sendOverlayMessage(Component.translatable(PREFIX + "arrived"));
            for (int i = 0; i < 12; i++) {
                double angle = i * Math.PI / 6;
                spark(player, Math.cos(angle), Math.sin(angle));
            }
            return;
        }
        double angle = Math.atan2(offset.z, offset.x);
        int index = (int) Math.round(angle * 4 / Math.PI) & 7;
        String height = offset.y > 4 ? " ↑" : offset.y < -4 ? " ↓" : "";
        Component bearing = Component.translatable(PREFIX + DIRECTIONS[index]).append(height);
        player.sendOverlayMessage(Component.translatable(PREFIX + (loaded ? "near" : "remembered"),
                bearing, Math.round(distance)));
        for (int i = 1; i <= 3; i++) {
            for (int j = -1; j <= 1; j++) {
                double direction = angle + j * 0.17;
                spark(player, Math.cos(direction) * i * 0.7, Math.sin(direction) * i * 0.7);
            }
        }
    }

    private static void spark(ServerPlayer player, double x, double z) {
        player.level().sendParticles(player, ParticleTypes.WAX_ON, false, false,
                player.getX() + x, player.getY() + 0.15, player.getZ() + z, 1, 0, 0, 0, 0);
    }
}
