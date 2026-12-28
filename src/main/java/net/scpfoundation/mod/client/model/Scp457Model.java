package net.scpfoundation.mod.client.model;

import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.model.SinglePartEntityModel;
import net.minecraft.util.math.MathHelper;
import net.scpfoundation.mod.entity.Scp457Entity;

public class Scp457Model extends SinglePartEntityModel<Scp457Entity> {
    private final ModelPart root;
    private final ModelPart head;
    private final ModelPart body;
    private final ModelPart right_arm;
    private final ModelPart left_arm;
    private final ModelPart right_leg;
    private final ModelPart left_leg;

    public Scp457Model(ModelPart root) {
        this.root = root;
        this.head = root.getChild("head");
        this.body = root.getChild("body");
        this.right_arm = root.getChild("right_arm");
        this.left_arm = root.getChild("left_arm");
        this.right_leg = root.getChild("right_leg");
        this.left_leg = root.getChild("left_leg");
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData data = new ModelData();
        ModelPartData root = data.getRoot();
        ModelPartData head = root.addChild("head",
                ModelPartBuilder.create()
                        .uv(82, 20).cuboid(-3.2f, -7.2f, -3.2f, 6.4f, 7.0f, 6.4f)
                        .uv(0, 20).cuboid(-4.0f, -8.0f, -4.0f, 8.0f, 8.0f, 8.0f)
                        .uv(13, 37).cuboid(-2.2f, -11.5f, -2.2f, 4.4f, 3.8f, 4.4f),
                ModelTransform.pivot(0.0f, 0.0f, 0.0f));

        ModelPartData body = root.addChild("body",
                ModelPartBuilder.create()
                        .uv(33, 20).cuboid(-3.5f, 0.0f, -2.0f, 7.0f, 11.5f, 4.0f)
                        .uv(0, 0).cuboid(-4.5f, -0.5f, -2.8f, 9.0f, 12.5f, 5.6f),
                ModelTransform.pivot(0.0f, 0.0f, 0.0f));

        ModelPartData right_arm = root.addChild("right_arm",
                ModelPartBuilder.create()
                        .uv(111, 20).cuboid(-2.5f, 0.0f, -1.5f, 2.8f, 11.0f, 3.0f)
                        .uv(31, 0).cuboid(-3.1f, -0.4f, -2.1f, 4.0f, 12.0f, 4.2f),
                ModelTransform.of(-4.5f, 1.0f, 0.0f, -0.180f, 0.000f, 0.120f));

        ModelPartData left_arm = root.addChild("left_arm",
                ModelPartBuilder.create()
                        .uv(0, 37).cuboid(-0.3f, 0.0f, -1.5f, 2.8f, 11.0f, 3.0f)
                        .uv(50, 0).cuboid(-0.9f, -0.4f, -2.1f, 4.0f, 12.0f, 4.2f),
                ModelTransform.of(4.5f, 1.0f, 0.0f, -0.180f, 0.000f, -0.120f));

        ModelPartData right_leg = root.addChild("right_leg",
                ModelPartBuilder.create()
                        .uv(56, 20).cuboid(-1.5f, 0.0f, -1.5f, 3.0f, 12.0f, 3.0f)
                        .uv(69, 0).cuboid(-2.1f, 0.0f, -2.1f, 4.2f, 12.0f, 4.2f),
                ModelTransform.pivot(-2.1f, 12.0f, 0.0f));

        ModelPartData left_leg = root.addChild("left_leg",
                ModelPartBuilder.create()
                        .uv(69, 20).cuboid(-1.5f, 0.0f, -1.5f, 3.0f, 12.0f, 3.0f)
                        .uv(90, 0).cuboid(-2.1f, 0.0f, -2.1f, 4.2f, 12.0f, 4.2f),
                ModelTransform.pivot(2.1f, 12.0f, 0.0f));
        return TexturedModelData.of(data, 128, 128);
    }

    @Override
    public void setAngles(Scp457Entity entity, float limbAngle, float limbDistance, float animationProgress, float headYaw, float headPitch) {
        float stride = MathHelper.cos(limbAngle * 0.68f) * 0.8f * limbDistance;
        this.head.yaw = headYaw * ((float) Math.PI / 180.0f) * 0.8f;
        this.body.yScale = 1.0f + MathHelper.sin(animationProgress * 0.35f) * 0.04f;
        this.right_arm.pitch = -0.18f + stride * 0.85f;
        this.left_arm.pitch = -0.18f - stride * 0.85f;
        this.right_leg.pitch = -stride * 0.75f;
        this.left_leg.pitch = stride * 0.75f;
    }

    @Override
    public ModelPart getPart() {
        return this.root;
    }
}
