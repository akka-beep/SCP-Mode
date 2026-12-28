package net.scpfoundation.mod.client.model;

import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.model.SinglePartEntityModel;
import net.minecraft.util.math.MathHelper;
import net.scpfoundation.mod.entity.Scp3199Entity;

public class Scp3199Model extends SinglePartEntityModel<Scp3199Entity> {
    private final ModelPart root;
    private final ModelPart head;
    private final ModelPart body;
    private final ModelPart right_arm;
    private final ModelPart left_arm;
    private final ModelPart right_leg;
    private final ModelPart left_leg;

    public Scp3199Model(ModelPart root) {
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
                        .uv(34, 16).cuboid(-1.8f, -3.5f, -1.8f, 3.6f, 5.0f, 3.6f)
                        .uv(55, 0).cuboid(-3.0f, -8.2f, -3.5f, 6.0f, 5.2f, 6.2f)
                        .uv(77, 16).cuboid(-1.6f, -5.6f, -6.2f, 3.2f, 2.2f, 3.2f),
                ModelTransform.of(0.0f, -1.0f, -2.5f, 0.160f, 0.000f, 0.000f));

        ModelPartData body = root.addChild("body",
                ModelPartBuilder.create()
                        .uv(0, 0).cuboid(-3.8f, -1.0f, -2.8f, 7.6f, 8.5f, 5.8f)
                        .uv(82, 0).cuboid(-4.2f, 6.5f, -3.2f, 8.4f, 6.0f, 6.4f),
                ModelTransform.of(0.0f, 1.0f, 0.0f, 0.220f, 0.000f, 0.000f));

        ModelPartData right_arm = root.addChild("right_arm",
                ModelPartBuilder.create()
                        .uv(29, 0).cuboid(-2.0f, 0.0f, -1.2f, 2.2f, 11.0f, 2.2f)
                        .uv(0, 27).cuboid(-2.2f, 11.0f, -2.2f, 2.4f, 2.2f, 3.0f),
                ModelTransform.of(-4.0f, 2.0f, -0.5f, -0.420f, 0.000f, 0.140f));

        ModelPartData left_arm = root.addChild("left_arm",
                ModelPartBuilder.create()
                        .uv(42, 0).cuboid(-0.2f, 0.0f, -1.2f, 2.2f, 11.0f, 2.2f)
                        .uv(13, 27).cuboid(-0.2f, 11.0f, -2.2f, 2.4f, 2.2f, 3.0f),
                ModelTransform.of(4.0f, 2.0f, -0.5f, -0.420f, 0.000f, -0.140f));

        ModelPartData right_leg = root.addChild("right_leg",
                ModelPartBuilder.create()
                        .uv(0, 16).cuboid(-1.6f, 0.0f, -1.8f, 3.2f, 5.5f, 3.6f)
                        .uv(51, 16).cuboid(-1.1f, 5.5f, -0.8f, 2.2f, 5.0f, 2.2f)
                        .uv(94, 16).cuboid(-1.5f, 10.5f, -3.0f, 3.0f, 1.5f, 4.6f),
                ModelTransform.pivot(-2.4f, 12.0f, 0.5f));

        ModelPartData left_leg = root.addChild("left_leg",
                ModelPartBuilder.create()
                        .uv(17, 16).cuboid(-1.6f, 0.0f, -1.8f, 3.2f, 5.5f, 3.6f)
                        .uv(64, 16).cuboid(-1.1f, 5.5f, -0.8f, 2.2f, 5.0f, 2.2f)
                        .uv(111, 16).cuboid(-1.5f, 10.5f, -3.0f, 3.0f, 1.5f, 4.6f),
                ModelTransform.pivot(2.4f, 12.0f, 0.5f));
        return TexturedModelData.of(data, 128, 128);
    }

    @Override
    public void setAngles(Scp3199Entity entity, float limbAngle, float limbDistance, float animationProgress, float headYaw, float headPitch) {
        float hop = MathHelper.cos(limbAngle * 0.85f) * 0.95f * limbDistance;
        this.head.yaw = headYaw * ((float) Math.PI / 180.0f) * 0.85f;
        this.head.pitch = 0.16f + MathHelper.sin(animationProgress * 0.2f) * 0.08f;
        this.right_arm.pitch = -0.42f + hop * 0.55f;
        this.left_arm.pitch = -0.42f - hop * 0.55f;
        this.right_leg.pitch = -hop * 0.85f;
        this.left_leg.pitch = hop * 0.85f;
    }

    @Override
    public ModelPart getPart() {
        return this.root;
    }
}
