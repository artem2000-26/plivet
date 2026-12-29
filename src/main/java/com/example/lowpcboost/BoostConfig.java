package com.example.lowpcboost;

import net.neoforged.neoforge.common.ModConfigSpec;

public final class BoostConfig {
    public static final ModConfigSpec SPEC;

    public static final ModConfigSpec.BooleanValue AUTO_RENDER_DISTANCE;
    public static final ModConfigSpec.IntValue TARGET_FPS;
    public static final ModConfigSpec.IntValue MIN_RENDER_DISTANCE;
    public static final ModConfigSpec.IntValue MAX_RENDER_DISTANCE;

    static {
        ModConfigSpec.Builder b = new ModConfigSpec.Builder();

        b.push("auto_render_distance");
        AUTO_RENDER_DISTANCE = b
                .comment("Автоматически менять дальность прорисовки под FPS")
                .define("enabled", true);
        TARGET_FPS = b
                .comment("Желаемый FPS. Ниже этого значения дальность уменьшается")
                .defineInRange("target_fps", 40, 10, 260);
        MIN_RENDER_DISTANCE = b
                .comment("Минимальная дальность прорисовки (чанков)")
                .defineInRange("min_render_distance", 4, 2, 32);
        MAX_RENDER_DISTANCE = b
                .comment("Максимальная дальность прорисовки (чанков). Выше этого не поднимается")
                .defineInRange("max_render_distance", 12, 2, 32);
        b.pop();

        SPEC = b.build();
    }

    private BoostConfig() {}
}
