package net.scpfoundation.mod.client.model;

import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.model.SinglePartEntityModel;
import net.minecraft.util.math.MathHelper;
import net.scpfoundation.mod.entity.Scp008Entity;

public class Scp008Model extends SinglePartEntityModel<Scp008Entity> {
    private final ModelPart root;
    private final ModelPart head;
    private final ModelPart body;
    private final ModelPart right_arm;
    private final ModelPart left_arm;
    private final ModelPart right_leg;
    private final ModelPart left_leg;

    public Scp008Model(ModelPart root) {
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
                        .uv(29, 0).cuboid(-3.5f, -7.5f, -3.5f, 7.0f, 7.5f, 7.0f)
                        .uv(96, 17).cuboid(-3.0f, -1.5f, -4.2f, 6.0f, 2.0f, 2.0f),
                ModelTransform.pivot(0.0f, 3.0f, -1.0f));

        ModelPartData body = root.addChild("body",
                ModelPartBuilder.create()
                        .uv(0, 0).cuboid(-4.2f, -10.5f, -2.4f, 8.4f, 10.5f, 4.8f)
                        .uv(64, 17).cuboid(-2.4f, -8.5f, -2.7f, 4.8f, 4.2f, 0.5f)
                        .uv(77, 17).cuboid(-2.5f, -11.2f, -2.0f, 5.0f, 1.2f, 4.0f),
                ModelTransform.pivot(0.0f, 13.0f, 0.0f));

        ModelPartData right_arm = root.addChild("right_arm",
                ModelPartBuilder.create()
                        .uv(92, 0).cuboid(-2.0f, -0.5f, -1.8f, 3.2f, 6.5f, 3.6f)
                        .uv(0, 17).cuboid(-1.8f, 5.8f, -1.5f, 2.8f, 6.4f, 3.0f),
                ModelTransform.of(-5.5f, 4.0f, 0.0f, -0.350f, 0.000f, 0.080f));

        ModelPartData left_arm = root.addChild("left_arm",
                ModelPartBuilder.create()
                        .uv(109, 0).cuboid(-1.2f, -0.5f, -1.8f, 3.2f, 6.5f, 3.6f)
                        .uv(13, 17).cuboid(-1.0f, 5.8f, -1.5f, 2.8f, 6.4f, 3.0f),
                ModelTransform.of(5.5f, 4.0f, 0.0f, -0.280f, 0.000f, -0.080f));

        ModelPartData right_leg = root.addChild("right_leg",
                ModelPartBuilder.create()
                        .uv(58, 0).cuboid(-1.8f, 0.0f, -1.9f, 3.6f, 8.5f, 3.8f)
                        .uv(26, 17).cuboid(-1.9f, 8.4f, -2.1f, 3.8f, 2.6f, 4.2f),
                ModelTransform.pivot(-2.1f, 13.0f, 0.0f));

        ModelPartData left_leg = root.addChild("left_leg",
                ModelPartBuilder.create()
                        .uv(75, 0).cuboid(-1.8f, 0.0f, -1.9f, 3.6f, 8.5f, 3.8f)
                        .uv(45, 17).cuboid(-1.9f, 8.4f, -2.1f, 3.8f, 2.6f, 4.2f),
                ModelTransform.pivot(2.1f, 13.0f, 0.0f));
        return TexturedModelData.of(data, 128, 128);
    }

    @Override
    public void setAngles(Scp008Entity entity, float limbAngle, float limbDistance, float animationProgress, float headYaw, float headPitch) {
        this.head.yaw = headYaw * ((float) Math.PI / 180.0f);
        this.head.pitch = headPitch * ((float) Math.PI / 180.0f);
        this.right_arm.pitch = -0.55f + MathHelper.cos(limbAngle * 0.66f) * 0.35f * limbDistance;
        this.left_arm.pitch = -0.45f - MathHelper.cos(limbAngle * 0.66f) * 0.35f * limbDistance;
        this.right_leg.pitch = -MathHelper.cos(limbAngle * 0.66f) * 1.1f * limbDistance;
        this.left_leg.pitch = MathHelper.cos(limbAngle * 0.66f) * 1.1f * limbDistance;
    }

    @Override
    public ModelPart getPart() {
        return this.root;
    }
}
