package net.zestyblaze.cutehermitcrabs;

import eu.midnightdust.lib.config.MidnightConfig;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.zestyblaze.cutehermitcrabs.config.CHCConfig;
import net.zestyblaze.cutehermitcrabs.registry.CHCEntityRegistry;
import net.zestyblaze.cutehermitcrabs.registry.CHCItemsRegistry;
import net.zestyblaze.cutehermitcrabs.registry.CHCSoundRegistry;
import net.zestyblaze.cutehermitcrabs.registry.CHCWorldRegistry;

public class CuteHermitCrabs implements ModInitializer {
	public static final String MOD_ID = "cutehermitcrabs";
	public static final CreativeModeTab TAB = FabricCreativeModeTab.builder()
			.icon(() -> new ItemStack(CHCItemsRegistry.HERMIT_CRAB_SHELL_PIECE))
			.title(Component.translatable("itemGroup.cutehermitcrabs.cute_hermit_crabs_tab"))
			.displayItems((params, output) -> {
				output.accept(CHCItemsRegistry.HERMIT_CRAB_SHELL_PIECE);
				output.accept(CHCItemsRegistry.HERMIT_CRAB_SHELL);
				output.accept(CHCItemsRegistry.HERMIT_CRAB_SPAWN_EGG);
				output.accept(CHCItemsRegistry.BUCKET_OF_HERMIT_CRAB);
				output.accept(CHCItemsRegistry.RAW_HERMIT_CRAB);
				output.accept(CHCItemsRegistry.COOKED_HERMIT_CRAB);
			})
			.build();

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}

	@Override
	public void onInitialize() {
		MidnightConfig.init(MOD_ID, CHCConfig.class);
		CHCSoundRegistry.registerSounds();
		CHCEntityRegistry.registerEntities();
		CHCItemsRegistry.registerItems();
		CHCWorldRegistry.registerSpawns();
		Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, id("cute_hermit_crabs_tab"), TAB);
	}
}
