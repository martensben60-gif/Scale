package dev.pvpscale;

import net.fabricmc.api.ClientModInitializer;

public final class PvpItemScaleClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ScaleConfig.load();
    }
}
