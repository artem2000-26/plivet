package com.example.lowpcboost;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;

@Mod(LowPcBoost.MOD_ID)
public class LowPcBoost {
    public static final String MOD_ID = "lowpcboost";

    public LowPcBoost(IEventBus modBus, ModContainer container) {
        container.registerConfig(ModConfig.Type.CLIENT, BoostConfig.SPEC);
        modBus.addListener(this::onClientSetup);
    }

    private void onClientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(FpsGovernor::register);
    }
}
