package net.zestyblaze.cutehermitcrabs.client.renderer;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.Identifier;
import net.zestyblaze.cutehermitcrabs.CuteHermitCrabs;
import net.zestyblaze.cutehermitcrabs.client.model.HermitCrabModel;
import net.zestyblaze.cutehermitcrabs.entity.HermitCrabEntity;

@Environment(EnvType.CLIENT)
public class HermitCrabRenderer extends MobRenderer<HermitCrabEntity, LivingEntityRenderState, HermitCrabModel> {
    private static final Identifier TEXTURE = CuteHermitCrabs.id("textures/entity/hermit_crab.png");

    public HermitCrabRenderer(EntityRendererProvider.Context context) {
        super(context, new HermitCrabModel(context.bakeLayer(HermitCrabModel.LAYER_LOCATION)), 0.3F);
    }

    @Override
    public LivingEntityRenderState createRenderState() {
        return new LivingEntityRenderState();
    }

    @Override
    public Identifier getTextureLocation(LivingEntityRenderState state) {
        return TEXTURE;
    }
}
