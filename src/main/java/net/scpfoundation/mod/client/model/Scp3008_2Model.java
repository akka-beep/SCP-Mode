package net.scpfoundation.mod.client.model;

import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.model.SinglePartEntityModel;
import net.minecraft.util.math.MathHelper;
import net.scpfoundation.mod.entity.Scp3008_2Entity;

public class Scp3008_2Model extends SinglePartEntityModel<Scp3008_2Entity> {
    private final ModelPart root;
    private final ModelPart head;
    private final ModelPart body;
    private final ModelPart right_arm;
    private final ModelPart left_arm;
    private final ModelPart right_leg;
    private final ModelPart left_leg;

    public Scp3008_2Model(ModelPart root) {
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
                        .uv(95, 0).cuboid(-3.2f, -8.0f, -3.2f, 6.4f, 6.8f, 6.4f)
                        .uv(100, 20).cuboid(-2.0f, -1.2f, -2.0f, 4.0f, 2.2f, 4.0f),
                ModelTransform.pivot(0.0f, -12.0f, 0.0f));

        ModelPartData body = root.addChild("body",
                ModelPartBuilder.create()
                        .uv(60, 0).cuboid(-5.5f, 0.0f, -3.0f, 11.0f, 11.0f, 6.0f)
                        .uv(0, 20).cuboid(-4.8f, 10.5f, -2.6f, 9.6f, 5.5f, 5.2f)
                        .uv(67, 20).cuboid(-4.8f, 16.0f, -2.6f, 9.6f, 3.0f, 5.2f),
                ModelTransform.pivot(0.0f, -11.0f, 0.0f));

        ModelPartData right_arm = root.addChild("right_arm",
                ModelPartBuilder.create()
                        .uv(33, 20).cuboid(-3.2f, 0.0f, -1.6f, 3.2f, 5.5f, 3.2f)
                        .uv(34, 0).cuboid(-2.9f, 5.5f, -1.3f, 2.6f, 15.0f, 2.6f)
                        .uv(0, 33).cuboid(-3.1f, 20.5f, -1.5f, 3.0f, 3.5f, 2.8f),
                ModelTransform.of(-5.5f, -10.5f, 0.0f, -0.060f, 0.000f, 0.050f));

        ModelPartData left_arm = root.addChild("left_arm",
                ModelPartBuilder.create()
                        .uv(50, 20).cuboid(0.0f, 0.0f, -1.6f, 3.2f, 5.5f, 3.2f)
                        .uv(47, 0).cuboid(0.3f, 5.5f, -1.3f, 2.6f, 15.0f, 2.6f)
                        .uv(13, 33).cuboid(0.1f, 20.5f, -1.5f, 3.0f, 3.5f, 2.8f),
                ModelTransform.of(5.5f, -10.5f, 0.0f, -0.060f, 0.000f, -0.050f));

        ModelPartData right_leg = root.addChild("right_leg",
                ModelPartBuilder.create()
                        .uv(0, 0).cuboid(-1.9f, 0.0f, -1.9f, 3.8f, 15.0f, 3.8f)
                        .uv(26, 33).cuboid(-2.0f, 15.0f, -2.6f, 4.0f, 2.0f, 4.8f),
                ModelTransform.pivot(-2.5f, 7.0f, 0.0f));

        ModelPartData left_leg = root.addChild("left_leg",
                ModelPartBuilder.create()
                        .uv(17, 0).cuboid(-1.9f, 0.0f, -1.9f, 3.8f, 15.0f, 3.8f)
                        .uv(45, 33).cuboid(-2.0f, 15.0f, -2.6f, 4.0f, 2.0f, 4.8f),
                ModelTransform.pivot(2.5f, 7.0f, 0.0f));
        return TexturedModelData.of(data, 128, 128);
    }

    @Override
    public void setAngles(Scp3008_2Entity entity, float limbAngle, float limbDistance, float animationProgress, float headYaw, float headPitch) {
        float march = MathHelper.cos(limbAngle * 0.58f) * 0.85f * limbDistance;
        this.head.yaw = headYaw * ((float) Math.PI / 180.0f) * 0.7f;
        this.head.pitch = headPitch * ((float) Math.PI / 180.0f) * 0.5f;
        this.right_arm.pitch = -0.06f + march * 0.9f;
        this.left_arm.pitch = -0.06f - march * 0.9f;
        this.right_leg.pitch = -march * 0.7f;
        this.left_leg.pitch = march * 0.7f;
    }

    @Override
    public ModelPart getPart() {
        return this.root;
    }
}
