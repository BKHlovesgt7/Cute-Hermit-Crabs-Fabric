package net.zestyblaze.cutehermitcrabs.registry;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundEvent;
import net.zestyblaze.cutehermitcrabs.CuteHermitCrabs;

public class CHCSoundRegistry {
    public static final SoundEvent HERMIT_CRAB_HURT = SoundEvent.createVariableRangeEvent(CuteHermitCrabs.id("hermit_crab_hurt"));

    public static void registerSounds() {
        Registry.register(BuiltInRegistries.SOUND_EVENT, CuteHermitCrabs.id("hermit_crab_hurt"), HERMIT_CRAB_HURT);
    }
}
