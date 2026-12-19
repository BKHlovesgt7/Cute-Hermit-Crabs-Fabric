package net.zestyblaze.cutehermitcrabs.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.zestyblaze.cutehermitcrabs.CuteHermitCrabs;

public class CHCCreativeTabRegistry {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, CuteHermitCrabs.MOD_ID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> CUTE_HERMIT_CRABS_TAB = CREATIVE_MODE_TABS.register(
            "cute_hermit_crabs_tab",
            () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(CHCItemsRegistry.HERMIT_CRAB_SHELL_PIECE.get()))
                    .title(Component.translatable("itemGroup.cutehermitcrabs.cute_hermit_crabs_tab"))
                    .displayItems((params, output) -> {
                        output.accept(CHCItemsRegistry.HERMIT_CRAB_SHELL_PIECE.get());
                        output.accept(CHCItemsRegistry.HERMIT_CRAB_SHELL.get());
                        output.accept(CHCItemsRegistry.HERMIT_CRAB_SPAWN_EGG.get());
                        output.accept(CHCItemsRegistry.BUCKET_OF_HERMIT_CRAB.get());
                        output.accept(CHCItemsRegistry.RAW_HERMIT_CRAB.get());
                        output.accept(CHCItemsRegistry.COOKED_HERMIT_CRAB.get());
                    })
                    .build()
    );
}
