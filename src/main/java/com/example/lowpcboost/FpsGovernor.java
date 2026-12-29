package com.example.lowpcboost;

import net.minecraft.client.Minecraft;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.common.NeoForge;

/**
 * Каждые несколько секунд смотрит на FPS и подстраивает дальность прорисовки.
 * Меняет только дальность, поэтому картинка остаётся такой же, просто дальше видно меньше.
 */
public final class FpsGovernor {
    private static final int CHECK_INTERVAL_TICKS = 100; // 5 секунд
    private static final int COOLDOWN_TICKS = 200;       // после изменения ждём 10 секунд

    private static int tickCounter = 0;
    private static int cooldown = 0;

    public static void register() {
        NeoForge.EVENT_BUS.addListener(FpsGovernor::onClientTick);
    }

    private static void onClientTick(ClientTickEvent.Post event) {
        if (!BoostConfig.AUTO_RENDER_DISTANCE.get()) {
            return;
        }

        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.level == null || mc.options == null) {
            return;
        }

        if (cooldown > 0) {
            cooldown--;
            return;
        }

        if (++tickCounter < CHECK_INTERVAL_TICKS) {
            return;
        }
        tickCounter = 0;

        int fps = mc.getFps();
        int target = BoostConfig.TARGET_FPS.get();
        int min = BoostConfig.MIN_RENDER_DISTANCE.get();
        int max = BoostConfig.MAX_RENDER_DISTANCE.get();
        int current = mc.options.renderDistance().get();

        if (fps < target - 5 && current > min) {
            mc.options.renderDistance().set(current - 1);
            cooldown = COOLDOWN_TICKS;
        } else if (fps > target + 20 && current < max) {
            mc.options.renderDistance().set(current + 1);
            cooldown = COOLDOWN_TICKS;
        }
    }

    private FpsGovernor() {}
}
