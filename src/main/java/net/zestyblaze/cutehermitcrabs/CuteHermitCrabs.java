package net.zestyblaze.cutehermitcrabs;

import eu.midnightdust.lib.config.MidnightConfig;
import net.minecraft.resources.Identifier;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.zestyblaze.cutehermitcrabs.config.CHCConfig;
import net.zestyblaze.cutehermitcrabs.registry.CHCCreativeTabRegistry;
import net.zestyblaze.cutehermitcrabs.registry.CHCEntityRegistry;
import net.zestyblaze.cutehermitcrabs.registry.CHCItemsRegistry;
import net.zestyblaze.cutehermitcrabs.registry.CHCSoundRegistry;

@Mod(CuteHermitCrabs.MOD_ID)
public class CuteHermitCrabs {
    public static final String MOD_ID = "cutehermitcrabs";

    public CuteHermitCrabs(IEventBus modEventBus) {
        MidnightConfig.register(MOD_ID, CHCConfig.class);

        CHCSoundRegistry.SOUND_EVENTS.register(modEventBus);
        CHCEntityRegistry.ENTITY_TYPES.register(modEventBus);
        CHCItemsRegistry.ITEMS.register(modEventBus);
        CHCCreativeTabRegistry.CREATIVE_MODE_TABS.register(modEventBus);

        modEventBus.addListener(CHCEntityRegistry::registerAttributes);
        modEventBus.addListener(CHCEntityRegistry::registerSpawnPlacements);
    }

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }
}
