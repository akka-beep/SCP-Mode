package net.scpfoundation.mod.client.model;

import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.model.SinglePartEntityModel;
import net.minecraft.util.math.MathHelper;
import net.scpfoundation.mod.entity.Scp035Entity;

public class Scp035Model extends SinglePartEntityModel<Scp035Entity> {
    private final ModelPart root;
    private final ModelPart head;
    private final ModelPart body;
    private final ModelPart right_arm;
    private final ModelPart left_arm;
    private final ModelPart right_leg;
    private final ModelPart left_leg;

    public Scp035Model(ModelPart root) {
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
                        .uv(0, 0).cuboid(-3.8f, -7.5f, -3.5f, 7.6f, 7.5f, 7.2f)
                        .uv(37, 17).cuboid(-3.4f, -7.2f, -4.4f, 6.8f, 7.2f, 1.3f)
                        .uv(52, 30).cuboid(-3.1f, -7.5f, -4.6f, 6.2f, 1.0f, 0.6f)
                        .uv(42, 30).cuboid(-2.2f, -0.2f, -4.5f, 0.9f, 2.8f, 0.6f)
                        .uv(37, 30).cuboid(1.3f, -0.2f, -4.5f, 0.9f, 3.5f, 0.6f)
                        .uv(47, 30).cuboid(-0.5f, -0.1f, -4.4f, 0.9f, 2.2f, 0.5f),
                ModelTransform.of(0.0f, 0.0f, 0.0f, 0.060f, 0.000f, 0.080f));

        ModelPartData body = root.addChild("body",
                ModelPartBuilder.create()
                        .uv(0, 17).cuboid(-5.2f, -0.2f, -3.2f, 10.4f, 4.5f, 6.4f)
                        .uv(66, 0).cuboid(-4.2f, 3.8f, -2.5f, 8.4f, 8.5f, 5.0f)
                        .uv(56, 17).cuboid(-4.5f, 11.2f, -2.8f, 9.0f, 1.6f, 5.6f)
                        .uv(33, 0).cuboid(-4.8f, 12.6f, -3.0f, 9.6f, 8.4f, 6.0f)
                        .uv(0, 30).cuboid(-1.6f, 0.5f, -3.3f, 3.2f, 5.5f, 0.5f),
                ModelTransform.pivot(0.0f, 0.0f, 0.0f));

        ModelPartData right_arm = root.addChild("right_arm",
                ModelPartBuilder.create()
                        .uv(95, 0).cuboid(-2.8f, -0.4f, -1.6f, 3.0f, 8.5f, 3.2f)
                        .uv(11, 30).cuboid(-2.4f, 8.0f, -1.3f, 2.3f, 3.8f, 2.4f),
                ModelTransform.of(-5.2f, 1.5f, 0.0f, -0.220f, 0.000f, 0.100f));

        ModelPartData left_arm = root.addChild("left_arm",
                ModelPartBuilder.create()
                        .uv(110, 0).cuboid(-0.2f, -0.4f, -1.6f, 3.0f, 8.5f, 3.2f)
                        .uv(24, 30).cuboid(0.1f, 8.0f, -1.3f, 2.3f, 3.8f, 2.4f),
                ModelTransform.of(5.2f, 1.5f, 0.0f, -0.320f, 0.000f, -0.080f));

        ModelPartData right_leg = root.addChild("right_leg",
                ModelPartBuilder.create()
                        .uv(87, 17).cuboid(-1.7f, 2.0f, -2.2f, 3.4f, 3.0f, 4.5f),
                ModelTransform.pivot(-2.0f, 19.0f, 0.0f));

        ModelPartData left_leg = root.addChild("left_leg",
                ModelPartBuilder.create()
                        .uv(106, 17).cuboid(-1.7f, 2.0f, -2.2f, 3.4f, 3.0f, 4.5f),
                ModelTransform.pivot(2.0f, 19.0f, 0.0f));
        return TexturedModelData.of(data, 128, 128);
    }

    @Override
    public void setAngles(Scp035Entity entity, float limbAngle, float limbDistance, float animationProgress, float headYaw, float headPitch) {
        float drift = MathHelper.cos(limbAngle * 0.52f) * 0.65f * limbDistance;
        this.head.yaw = headYaw * ((float) Math.PI / 180.0f) * 0.8f;
        this.head.pitch = 0.06f + MathHelper.sin(animationProgress * 0.08f) * 0.05f;
        this.head.roll = 0.08f + MathHelper.sin(animationProgress * 0.06f) * 0.06f;
        this.right_arm.pitch = -0.22f + drift * 0.5f;
        this.left_arm.pitch = -0.32f - drift * 0.45f;
        this.right_leg.pitch = -drift * 0.45f;
        this.left_leg.pitch = drift * 0.45f;
    }

    @Override
    public ModelPart getPart() {
        return this.root;
    }
}
