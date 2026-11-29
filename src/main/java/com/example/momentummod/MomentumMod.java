package com.example.momentummod;

import net.fabricmc.api.ModInitializer;

public class MomentumMod implements ModInitializer {
    public static final String MOD_ID = "momentummod";

    @Override
    public void onInitialize() {
        ModEvents.init();
    }
}