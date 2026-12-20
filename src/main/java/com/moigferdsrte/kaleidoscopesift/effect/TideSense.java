package com.moigferdsrte.kaleidoscopesift.effect;

import com.moigferdsrte.kaleidoscopesift.init.KSAttachment;
import mielon.thesift.world.SiftTides;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.clock.ClockInstance;
import net.minecraft.world.clock.ClockManager;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import org.jspecify.annotations.NonNull;

import java.util.Locale;

public class TideSense extends MobEffect {
    private static final ResourceKey<Level> SIFT = ResourceKey.create(Registries.DIMENSION, SiftTides.CLOCK_ID);
    private static final String[] TIDES = {"thrive", "flow", "endure"};

    public TideSense() {
        super(MobEffectCategory.BENEFICIAL, 0x60D5C8);
    }

    public static int phase(ServerLevel level) {
        return level.dimension() == SIFT ? SiftTides.tide(level.getDefaultClockTime()).ordinal() : -1;
    }

    private static Component name(int index) {
        return Component.translatable("time_marker.the_sift." + TIDES[index] + "_tide");
    }

    private static int remaining(long ticks) {
        return SiftTides.TIDE_TICKS - Math.floorMod(ticks, SiftTides.TIDE_TICKS);
    }

    private static ClockInstance clock(ServerLevel level) {
        ClockManager clocks = level.clockManager();
        return level.registryAccess().lookupOrThrow(Registries.WORLD_CLOCK)
                .get(SiftTides.CLOCK_ID).map(clocks::getInstance).orElse(null);
    }

    public static Component describe(ServerPlayer player) {
        return describe(player.level(), clock(player.level()));
    }

    private static Component describe(ServerLevel level, ClockInstance clock) {
        if (clock == null) {
            return Component.translatable("message.kaleidoscope_sift.no_tide");
        }
        long ticks = clock.totalTicks();
        int current = SiftTides.tide(ticks).ordinal();
        int seconds = (remaining(ticks) + 19) / 20;
        String time = String.format(Locale.ROOT, "%02d:%02d", seconds / 60, seconds % 60);
        String key = level.dimension() == SIFT ? "message.kaleidoscope_sift.tide" : "message.kaleidoscope_sift.distant_tide";
        return Component.translatable(key, name(current), name((current + 1) % TIDES.length), time);
    }

    @Override
    public void onEffectStarted(@NonNull LivingEntity entity, int amplifier) {
        if (entity instanceof ServerPlayer player) {
            player.removeAttached(KSAttachment.TIDE_WINDOW);
            update(player);
        }
    }

    @Override
    public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
        return duration % 20 == 0;
    }

    @Override
    public boolean applyEffectTick(@NonNull ServerLevel level, @NonNull LivingEntity entity, int amplifier) {
        if (entity instanceof ServerPlayer player) {
            update(player);
        }
        return true;
    }

    private static void update(ServerPlayer player) {
        ClockInstance clock = clock(player.level());
        long ticks = clock == null ? 0 : clock.totalTicks();
        boolean warning = remaining(ticks) <= 30 * 20;

        int window = clock == null ? -1 : SiftTides.tide(ticks).ordinal() * 2 + (warning ? 1 : 0);
        if (player.level().dimension() != SIFT && window >= 0) {
            window += 6;
        }
        if (player.getAttachedOrElse(KSAttachment.TIDE_WINDOW, -2) == window) {
            return;
        }
        player.setAttached(KSAttachment.TIDE_WINDOW, window);
        player.sendOverlayMessage(describe(player.level(), clock));
        if (warning) {
            player.connection.send(new ClientboundSoundPacket(SoundEvents.NOTE_BLOCK_CHIME, SoundSource.PLAYERS,
                    player.getX(), player.getY(), player.getZ(), 0.45F, 1.2F, player.getRandom().nextLong()));
        }
    }
}
