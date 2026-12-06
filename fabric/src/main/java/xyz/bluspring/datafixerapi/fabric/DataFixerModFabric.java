package xyz.bluspring.datafixerapi.fabric;

import xyz.bluspring.datafixerapi.DataFixerMod;

import net.fabricmc.api.ModInitializer;

public class DataFixerModFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        DataFixerMod.init();
    }
}
