package net.zestyblaze.cutehermitcrabs.event;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.zestyblaze.cutehermitcrabs.CuteHermitCrabs;
import net.zestyblaze.cutehermitcrabs.config.CHCConfig;
import net.zestyblaze.cutehermitcrabs.registry.CHCItemsRegistry;

@EventBusSubscriber(modid = CuteHermitCrabs.MOD_ID)
public final class CHCEvents {
    private CHCEvents() {
    }

    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level() instanceof ServerLevel
                && player.getItemBySlot(EquipmentSlot.HEAD).is(CHCItemsRegistry.HERMIT_CRAB_SHELL.get())
                && player.isShiftKeyDown()) {
            player.addEffect(new MobEffectInstance(MobEffects.RESISTANCE, 10, CHCConfig.resistanceLevel - 1, false, false, true));
        }
    }
}
