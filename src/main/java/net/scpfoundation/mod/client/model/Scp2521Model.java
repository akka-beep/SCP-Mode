package net.scpfoundation.mod.client.model;

import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.model.SinglePartEntityModel;
import net.minecraft.util.math.MathHelper;
import net.scpfoundation.mod.entity.Scp2521Entity;

public class Scp2521Model extends SinglePartEntityModel<Scp2521Entity> {
    private final ModelPart root;
    private final ModelPart head;
    private final ModelPart body;
    private final ModelPart right_arm;
    private final ModelPart left_arm;
    private final ModelPart right_leg;
    private final ModelPart left_leg;

    public Scp2521Model(ModelPart root) {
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
                        .uv(90, 0).cuboid(-3.2f, -7.0f, -3.0f, 6.4f, 6.8f, 6.0f)
                        .uv(0, 22).cuboid(-4.2f, -5.5f, 2.2f, 1.4f, 8.5f, 0.8f)
                        .uv(117, 0).cuboid(2.8f, -6.0f, 2.2f, 1.4f, 9.5f, 0.8f)
                        .uv(21, 22).cuboid(-1.0f, -10.0f, -0.5f, 2.0f, 2.0f, 0.8f),
                ModelTransform.pivot(0.0f, -10.0f, 0.0f));

        ModelPartData body = root.addChild("body",
                ModelPartBuilder.create()
                        .uv(26, 0).cuboid(-3.8f, 0.0f, -2.0f, 7.6f, 15.5f, 4.0f)
                        .uv(76, 0).cuboid(-4.6f, 12.0f, -2.4f, 1.6f, 14.0f, 1.0f)
                        .uv(69, 0).cuboid(3.0f, 12.0f, 1.6f, 1.6f, 15.0f, 1.0f)
                        .uv(83, 0).cuboid(-0.8f, 14.0f, 2.2f, 1.6f, 12.5f, 0.8f),
                ModelTransform.pivot(0.0f, -9.5f, 0.0f));

        ModelPartData right_arm = root.addChild("right_arm",
                ModelPartBuilder.create()
                        .uv(51, 0).cuboid(-1.6f, 0.0f, -0.8f, 1.8f, 18.0f, 1.6f)
                        .uv(7, 22).cuboid(-2.4f, 17.5f, -1.2f, 1.4f, 6.5f, 1.0f),
                ModelTransform.of(-4.0f, -8.5f, 0.0f, -0.150f, 0.000f, 0.140f));

        ModelPartData left_arm = root.addChild("left_arm",
                ModelPartBuilder.create()
                        .uv(60, 0).cuboid(-0.2f, 0.0f, -0.8f, 1.8f, 18.0f, 1.6f)
                        .uv(14, 22).cuboid(1.0f, 17.5f, -1.2f, 1.4f, 6.5f, 1.0f),
                ModelTransform.of(4.0f, -8.5f, 0.0f, -0.150f, 0.000f, -0.140f));

        ModelPartData right_leg = root.addChild("right_leg",
                ModelPartBuilder.create()
                        .uv(0, 0).cuboid(-1.1f, 0.0f, -1.1f, 2.2f, 18.0f, 2.2f),
                ModelTransform.pivot(-2.0f, 6.0f, 0.0f));

        ModelPartData left_leg = root.addChild("left_leg",
                ModelPartBuilder.create()
                        .uv(13, 0).cuboid(-1.1f, 0.0f, -1.1f, 2.2f, 18.0f, 2.2f),
                ModelTransform.pivot(2.0f, 6.0f, 0.0f));
        return TexturedModelData.of(data, 128, 128);
    }

    @Override
    public void setAngles(Scp2521Entity entity, float limbAngle, float limbDistance, float animationProgress, float headYaw, float headPitch) {
        float drift = MathHelper.sin(animationProgress * 0.1f);
        this.head.yaw = headYaw * ((float) Math.PI / 180.0f) * 0.75f;
        this.head.roll = drift * 0.08f;
        this.right_arm.pitch = -0.15f + drift * 0.18f;
        this.left_arm.pitch = -0.15f - drift * 0.18f;
        this.right_leg.pitch = -MathHelper.cos(limbAngle * 0.5f) * 0.5f * limbDistance;
        this.left_leg.pitch = MathHelper.cos(limbAngle * 0.5f) * 0.5f * limbDistance;
    }

    @Override
    public ModelPart getPart() {
        return this.root;
    }
}
