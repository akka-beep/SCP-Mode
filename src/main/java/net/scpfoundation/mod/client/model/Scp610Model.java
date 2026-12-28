package net.scpfoundation.mod.client.model;

import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.model.SinglePartEntityModel;
import net.minecraft.util.math.MathHelper;
import net.scpfoundation.mod.entity.Scp610Entity;

public class Scp610Model extends SinglePartEntityModel<Scp610Entity> {
    private final ModelPart root;
    private final ModelPart head;
    private final ModelPart body;
    private final ModelPart right_arm;
    private final ModelPart left_arm;
    private final ModelPart right_leg;
    private final ModelPart left_leg;

    public Scp610Model(ModelPart root) {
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
                        .uv(39, 0).cuboid(-4.0f, -6.5f, -3.8f, 8.0f, 6.5f, 7.2f)
                        .uv(0, 34).cuboid(1.5f, -8.2f, -2.0f, 3.6f, 3.2f, 3.6f)
                        .uv(46, 34).cuboid(-3.2f, -8.5f, 0.2f, 1.4f, 3.0f, 1.4f),
                ModelTransform.of(0.5f, 2.0f, -1.5f, 0.160f, 0.000f, -0.140f));

        ModelPartData body = root.addChild("body",
                ModelPartBuilder.create()
                        .uv(0, 0).cuboid(-5.4f, -1.0f, -3.6f, 10.8f, 10.5f, 7.4f)
                        .uv(44, 20).cuboid(2.2f, -3.2f, -1.5f, 4.5f, 6.0f, 5.5f)
                        .uv(67, 20).cuboid(-4.2f, 8.5f, -3.0f, 8.8f, 4.5f, 6.2f)
                        .uv(17, 34).cuboid(-1.5f, -3.8f, 2.8f, 1.4f, 4.0f, 1.6f)
                        .uv(26, 34).cuboid(1.8f, 2.5f, 3.4f, 1.2f, 2.8f, 2.4f),
                ModelTransform.pivot(0.0f, 3.0f, 0.0f));

        ModelPartData right_arm = root.addChild("right_arm",
                ModelPartBuilder.create()
                        .uv(0, 20).cuboid(-4.2f, -0.5f, -2.2f, 4.4f, 7.5f, 4.4f)
                        .uv(21, 20).cuboid(-4.8f, 6.8f, -2.6f, 5.2f, 8.0f, 5.0f)
                        .uv(37, 34).cuboid(-3.0f, 14.2f, -1.0f, 1.6f, 3.2f, 1.6f),
                ModelTransform.of(-5.4f, 3.5f, 0.0f, -0.280f, 0.000f, 0.140f));

        ModelPartData left_arm = root.addChild("left_arm",
                ModelPartBuilder.create()
                        .uv(100, 20).cuboid(-0.2f, 0.0f, -1.4f, 2.8f, 9.0f, 2.8f)
                        .uv(113, 20).cuboid(0.2f, 8.8f, -1.0f, 2.2f, 6.5f, 2.2f),
                ModelTransform.of(5.4f, 3.5f, 0.0f, -0.180f, 0.000f, -0.100f));

        ModelPartData right_leg = root.addChild("right_leg",
                ModelPartBuilder.create()
                        .uv(72, 0).cuboid(-2.4f, 0.0f, -2.4f, 4.8f, 10.0f, 4.8f),
                ModelTransform.pivot(-2.8f, 14.0f, 0.0f));

        ModelPartData left_leg = root.addChild("left_leg",
                ModelPartBuilder.create()
                        .uv(93, 0).cuboid(-2.0f, 0.0f, -2.0f, 4.0f, 10.0f, 4.2f),
                ModelTransform.pivot(2.8f, 14.0f, 0.0f));
        return TexturedModelData.of(data, 128, 128);
    }

    @Override
    public void setAngles(Scp610Entity entity, float limbAngle, float limbDistance, float animationProgress, float headYaw, float headPitch) {
        float lurch = MathHelper.cos(limbAngle * 0.52f) * 0.75f * limbDistance;
        this.head.yaw = headYaw * ((float) Math.PI / 180.0f) * 0.6f;
        this.head.roll = -0.14f + MathHelper.sin(animationProgress * 0.14f) * 0.06f;
        this.body.xScale = 1.0f + MathHelper.sin(animationProgress * 0.18f) * 0.04f;
        this.right_arm.pitch = -0.28f + lurch * 0.85f;
        this.left_arm.pitch = -0.18f - lurch * 0.7f;
        this.right_leg.pitch = -lurch * 0.6f;
        this.left_leg.pitch = lurch * 0.6f;
    }

    @Override
    public ModelPart getPart() {
        return this.root;
    }
}
