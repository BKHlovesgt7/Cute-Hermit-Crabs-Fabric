package net.zestyblaze.cutehermitcrabs.client;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;
import net.zestyblaze.cutehermitcrabs.CuteHermitCrabs;
import net.zestyblaze.cutehermitcrabs.client.model.HermitCrabModel;
import net.zestyblaze.cutehermitcrabs.client.renderer.HermitCrabRenderer;
import net.zestyblaze.cutehermitcrabs.registry.CHCEntityRegistry;

@Mod(value = CuteHermitCrabs.MOD_ID, dist = Dist.CLIENT)
public class CHCClient {
    private static final DependentDeferredRegister.EntityRenderers ENTITY_RENDERERS =
            DependentDeferredRegister.createEntityRenderers(CuteHermitCrabs.MOD_ID);

    public CHCClient(IEventBus modEventBus) {
        ENTITY_RENDERERS.register(modEventBus);
        ENTITY_RENDERERS.registerRenderer(CHCEntityRegistry.HERMIT_CRAB, HermitCrabRenderer::new);
        modEventBus.addListener(CHCClient::registerLayerDefinitions);
    }

    private static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(HermitCrabModel.LAYER_LOCATION, HermitCrabModel::createBodyLayer);
    }
}
