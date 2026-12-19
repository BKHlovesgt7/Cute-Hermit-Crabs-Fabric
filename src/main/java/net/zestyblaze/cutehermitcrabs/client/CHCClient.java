package net.zestyblaze.cutehermitcrabs.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.zestyblaze.cutehermitcrabs.client.model.HermitCrabModel;
import net.zestyblaze.cutehermitcrabs.client.renderer.HermitCrabRenderer;
import net.zestyblaze.cutehermitcrabs.registry.CHCEntityRegistry;

@Environment(EnvType.CLIENT)
public class CHCClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER, CHCEntityRegistry.HERMIT_CRAB, HermitCrabRenderer::new);
        ModelLayerRegistry.registerModelLayer(HermitCrabModel.LAYER_LOCATION, HermitCrabModel::createBodyLayer);
    }
}
