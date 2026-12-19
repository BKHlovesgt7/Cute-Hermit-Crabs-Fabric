package net.zestyblaze.cutehermitcrabs.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.zestyblaze.cutehermitcrabs.CuteHermitCrabs;

public class CHCSoundRegistry {
    public static final DeferredRegister<SoundEvent> SOUND_EVENTS = DeferredRegister.create(Registries.SOUND_EVENT, CuteHermitCrabs.MOD_ID);

    public static final DeferredHolder<SoundEvent, SoundEvent> HERMIT_CRAB_HURT = SOUND_EVENTS.register(
            "hermit_crab_hurt",
            () -> SoundEvent.createVariableRangeEvent(CuteHermitCrabs.id("hermit_crab_hurt"))
    );
}
