package net.zestyblaze.cutehermitcrabs.client.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.util.Mth;
import net.zestyblaze.cutehermitcrabs.CuteHermitCrabs;

@Environment(EnvType.CLIENT)
public class HermitCrabModel extends EntityModel<LivingEntityRenderState> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(CuteHermitCrabs.id("hermit_crab"), "main");

    private static final float BABY_HEAD_SCALE = 0.75F;
    private static final float BABY_HEAD_Y_OFFSET = 7.125F;
    private static final float BABY_HEAD_Z_OFFSET = 0.75F;
    private static final float BABY_BODY_SCALE = 0.5F;
    private static final float BABY_BODY_Y_OFFSET = 12.0F;

    private final ModelPart headGroup;
    private final ModelPart bodyGroup;
    private final ModelPart shell;
    private final ModelPart left_back_leg;
    private final ModelPart left_middle_leg;
    private final ModelPart left_front_leg;
    private final ModelPart right_back_leg;
    private final ModelPart right_middle_leg;
    private final ModelPart right_front_leg;
    private final ModelPart left_claw;
    private final ModelPart right_claw;
    private final ModelPart body;
    private final ModelPart left_eye;
    private final ModelPart right_eye;

    public HermitCrabModel(ModelPart root) {
        super(root);
        this.headGroup = root.getChild("head_group");
        this.bodyGroup = root.getChild("body_group");
        this.shell = this.bodyGroup.getChild("shell");
        this.left_back_leg = this.bodyGroup.getChild("left_back_leg");
        this.left_middle_leg = this.bodyGroup.getChild("left_middle_leg");
        this.left_front_leg = this.bodyGroup.getChild("left_front_leg");
        this.right_back_leg = this.bodyGroup.getChild("right_back_leg");
        this.right_middle_leg = this.bodyGroup.getChild("right_middle_leg");
        this.right_front_leg = this.bodyGroup.getChild("right_front_leg");
        this.left_claw = this.bodyGroup.getChild("left_claw");
        this.right_claw = this.bodyGroup.getChild("right_claw");
        this.body = this.bodyGroup.getChild("body");
        this.left_eye = this.headGroup.getChild("left_eye");
        this.right_eye = this.headGroup.getChild("right_eye");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        PartDefinition headGroup = partdefinition.addOrReplaceChild("head_group", CubeListBuilder.create(), PartPose.ZERO);
        PartDefinition bodyGroup = partdefinition.addOrReplaceChild("body_group", CubeListBuilder.create(), PartPose.ZERO);

        bodyGroup.addOrReplaceChild("shell", CubeListBuilder.create().texOffs(0, 0).addBox(-3.5F, -5.0F, -3.5F, 7.0F, 7.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 20.5F, 2.0F));
        bodyGroup.addOrReplaceChild("left_back_leg", CubeListBuilder.create().texOffs(18, 14).mirror().addBox(0.0F, -0.5F, -0.5F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(2.5F, 22.5F, 2.5F, 0.0F, 0.0F, 0.0F));
        bodyGroup.addOrReplaceChild("left_middle_leg", CubeListBuilder.create().texOffs(18, 14).mirror().addBox(0.0F, -0.5F, -0.5F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(2.5F, 22.5F, 0.5F));
        bodyGroup.addOrReplaceChild("left_front_leg", CubeListBuilder.create().texOffs(18, 14).mirror().addBox(0.0F, -0.5F, -0.5F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(2.5F, 22.5F, -1.5F));
        bodyGroup.addOrReplaceChild("right_back_leg", CubeListBuilder.create().texOffs(18, 14).addBox(-4.0F, -0.5F, -0.5F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.5F, 22.5F, 2.5F));
        bodyGroup.addOrReplaceChild("right_middle_leg", CubeListBuilder.create().texOffs(18, 14).addBox(-4.0F, -0.5F, -0.5F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.5F, 22.5F, 0.5F));
        bodyGroup.addOrReplaceChild("right_front_leg", CubeListBuilder.create().texOffs(18, 14).addBox(-4.0F, -0.5F, -0.5F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.5F, 22.5F, -1.5F));
        bodyGroup.addOrReplaceChild("left_claw", CubeListBuilder.create(), PartPose.offset(2.0F, 22.0F, -4.0F));
        bodyGroup.getChild("left_claw").addOrReplaceChild("left_claw_r1", CubeListBuilder.create().texOffs(21, 0).mirror().addBox(-1.0F, -1.0F, -1.5F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.0F, -1.5F, 0.0F, 0.0F, 0.0F));
        bodyGroup.addOrReplaceChild("right_claw", CubeListBuilder.create().texOffs(21, 0).addBox(-1.0F, -1.0F, -3.0F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.0F, 22.0F, -4.0F));
        bodyGroup.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 14).addBox(-2.5F, -1.5F, -4.0F, 5.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 22.0F, 0.0F));
        headGroup.addOrReplaceChild("left_eye", CubeListBuilder.create().texOffs(0, 14).addBox(-0.5F, -4.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(1.0F, 20.5F, -3.0F));
        headGroup.addOrReplaceChild("right_eye", CubeListBuilder.create().texOffs(0, 14).mirror().addBox(-0.5F, -4.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(-1.0F, 20.5F, -3.0F));

        return LayerDefinition.create(meshdefinition, 64, 64);
    }

    @Override
    public void setupAnim(LivingEntityRenderState state) {
        super.setupAnim(state);

        if (state.isBaby) {
            this.headGroup.x = 0.0F;
            this.headGroup.y = BABY_HEAD_Y_OFFSET;
            this.headGroup.z = BABY_HEAD_Z_OFFSET;
            this.headGroup.xScale = BABY_HEAD_SCALE;
            this.headGroup.yScale = BABY_HEAD_SCALE;
            this.headGroup.zScale = BABY_HEAD_SCALE;

            this.bodyGroup.x = 0.0F;
            this.bodyGroup.y = BABY_BODY_Y_OFFSET;
            this.bodyGroup.z = 0.0F;
            this.bodyGroup.xScale = BABY_BODY_SCALE;
            this.bodyGroup.yScale = BABY_BODY_SCALE;
            this.bodyGroup.zScale = BABY_BODY_SCALE;
            this.shell.visible = false;
        } else {
            this.headGroup.x = 0.0F;
            this.headGroup.y = 0.0F;
            this.headGroup.z = 0.0F;
            this.headGroup.xScale = 1.0F;
            this.headGroup.yScale = 1.0F;
            this.headGroup.zScale = 1.0F;

            this.bodyGroup.x = 0.0F;
            this.bodyGroup.y = 0.0F;
            this.bodyGroup.z = 0.0F;
            this.bodyGroup.xScale = 1.0F;
            this.bodyGroup.yScale = 1.0F;
            this.bodyGroup.zScale = 1.0F;
            this.shell.visible = true;
        }

        this.shell.xRot = -0.10F;
        this.right_eye.zRot = -0.15F;
        this.left_eye.zRot = 0.15F;
        this.left_claw.xRot = -0.10F;
        this.left_claw.yRot = -0.15F;
        this.right_claw.xRot = -0.10F;
        this.right_claw.yRot = 0.15F;
        this.left_front_leg.yRot = 0.45F;
        this.left_front_leg.zRot = 0.30F;
        this.left_middle_leg.yRot = 0.0F;
        this.left_middle_leg.zRot = 0.30F;
        this.left_back_leg.yRot = -0.45F;
        this.left_back_leg.zRot = 0.30F;
        this.right_front_leg.yRot = -0.45F;
        this.right_front_leg.zRot = -0.30F;
        this.right_middle_leg.yRot = 0.0F;
        this.right_middle_leg.zRot = -0.30F;
        this.right_back_leg.yRot = 0.45F;
        this.right_back_leg.zRot = -0.30F;
        this.right_front_leg.z = -0.5F;
        this.right_back_leg.z = 1.5F;
        this.left_front_leg.z = -0.5F;
        this.left_back_leg.z = 1.5F;

        float lookMultiplier = 0.5F;
        float degreesToRadians = (float) Math.PI / 180.0F;

        this.right_eye.xRot = lookMultiplier * 0.5F * state.xRot * degreesToRadians;
        this.left_eye.xRot = lookMultiplier * 0.5F * state.xRot * degreesToRadians;
        this.right_eye.yRot = lookMultiplier * state.yRot * degreesToRadians;
        this.left_eye.yRot = lookMultiplier * state.yRot * degreesToRadians;

        float height = 0.5F;
        float speed = 5.0F;
        float walkPos = state.walkAnimationPos;
        float walkSpeed = state.walkAnimationSpeed;
        float f1 = Mth.cos(speed * walkPos) * (walkSpeed * height);
        float f2 = Mth.cos((speed * walkPos) + 1.0F) * (walkSpeed * height);
        float f3 = Mth.cos((speed * walkPos) + 2.0F) * (walkSpeed * height);
        this.left_front_leg.zRot += f1;
        this.left_middle_leg.zRot += f2;
        this.left_back_leg.zRot += f3;
        this.right_front_leg.zRot += f1;
        this.right_middle_leg.zRot += f2;
        this.right_back_leg.zRot += f3;

        float f4 = Mth.sin(speed * walkPos) * (walkSpeed * height);
        float f5 = Mth.sin((speed * walkPos) + 1.0F) * (walkSpeed * height);
        float f6 = Mth.sin((speed * walkPos) + 2.0F) * (walkSpeed * height);
        this.left_front_leg.yRot += f4;
        this.left_middle_leg.yRot += f5;
        this.left_back_leg.yRot += f6;
        this.right_front_leg.yRot += f4;
        this.right_middle_leg.yRot += f5;
        this.right_back_leg.yRot += f6;
    }
}
