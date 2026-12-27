package net.scpfoundation.mod.client.model;

import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.model.SinglePartEntityModel;
import net.minecraft.util.math.MathHelper;
import net.scpfoundation.mod.entity.Scp049Entity;

public class Scp049Model extends SinglePartEntityModel<Scp049Entity> {
    private final ModelPart root;
    private final ModelPart head;
    private final ModelPart body;
    private final ModelPart right_arm;
    private final ModelPart left_arm;
    private final ModelPart right_leg;
    private final ModelPart left_leg;

    public Scp049Model(ModelPart root) {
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
                        .uv(0, 0).cuboid(-4.2f, -7.5f, -3.5f, 8.4f, 8.0f, 8.0f)
                        .uv(77, 31).cuboid(-3.5f, -6.0f, 4.0f, 7.0f, 6.0f, 2.0f)
                        .uv(58, 31).cuboid(-3.2f, -6.5f, -4.3f, 6.4f, 6.5f, 1.5f)
                        .uv(102, 42).cuboid(-1.8f, -3.5f, -6.8f, 3.6f, 2.8f, 3.0f)
                        .uv(0, 51).cuboid(-1.3f, -2.6f, -9.2f, 2.6f, 2.2f, 2.8f)
                        .uv(13, 51).cuboid(-0.9f, -1.5f, -10.8f, 1.8f, 1.8f, 2.2f),
                ModelTransform.pivot(0.0f, 0.0f, 0.0f));

        ModelPartData body = root.addChild("body",
                ModelPartBuilder.create()
                        .uv(40, 17).cuboid(-5.5f, 0.0f, -3.2f, 11.0f, 5.0f, 6.8f)
                        .uv(0, 31).cuboid(-4.5f, -0.5f, -3.6f, 9.0f, 2.0f, 7.2f)
                        .uv(35, 0).cuboid(-4.2f, 4.0f, -2.6f, 8.4f, 8.0f, 5.2f)
                        .uv(96, 31).cuboid(-4.5f, 10.5f, -2.9f, 9.0f, 1.6f, 5.8f)
                        .uv(77, 17).cuboid(-4.6f, 12.0f, -3.0f, 9.2f, 6.0f, 6.0f)
                        .uv(66, 0).cuboid(-5.2f, 17.5f, -3.4f, 10.4f, 5.5f, 6.8f)
                        .uv(35, 51).cuboid(-1.0f, 10.6f, -3.1f, 2.0f, 1.4f, 0.6f),
                ModelTransform.pivot(0.0f, 0.0f, 0.0f));

        ModelPartData right_arm = root.addChild("right_arm",
                ModelPartBuilder.create()
                        .uv(103, 0).cuboid(-3.2f, -0.5f, -1.8f, 3.5f, 9.0f, 3.8f)
                        .uv(38, 42).cuboid(-3.4f, 8.2f, -2.0f, 3.9f, 1.6f, 4.2f)
                        .uv(57, 42).cuboid(-2.9f, 9.8f, -1.5f, 2.9f, 3.2f, 3.0f),
                ModelTransform.of(-5.5f, 1.5f, 0.0f, -0.200f, 0.000f, 0.080f));

        ModelPartData left_arm = root.addChild("left_arm",
                ModelPartBuilder.create()
                        .uv(0, 17).cuboid(-0.3f, -0.5f, -1.8f, 3.5f, 9.0f, 3.8f)
                        .uv(70, 42).cuboid(-0.5f, 8.2f, -2.0f, 3.9f, 1.6f, 4.2f)
                        .uv(89, 42).cuboid(0.0f, 9.8f, -1.5f, 2.9f, 3.2f, 3.0f)
                        .uv(24, 51).cuboid(0.7f, 12.2f, -1.2f, 1.5f, 1.2f, 2.4f)
                        .uv(17, 17).cuboid(-0.2f, 13.4f, -3.2f, 3.2f, 5.2f, 6.4f)
                        .uv(35, 31).cuboid(-0.4f, 13.3f, -3.4f, 3.6f, 2.2f, 6.8f)
                        .uv(42, 51).cuboid(1.0f, 15.1f, -3.5f, 1.0f, 1.0f, 0.4f),
                ModelTransform.of(5.5f, 1.5f, 0.0f, -0.350f, 0.000f, -0.060f));

        ModelPartData right_leg = root.addChild("right_leg",
                ModelPartBuilder.create()
                        .uv(0, 42).cuboid(-1.8f, 2.0f, -2.4f, 3.6f, 3.0f, 4.8f),
                ModelTransform.pivot(-2.0f, 19.0f, 0.0f));

        ModelPartData left_leg = root.addChild("left_leg",
                ModelPartBuilder.create()
                        .uv(19, 42).cuboid(-1.8f, 2.0f, -2.4f, 3.6f, 3.0f, 4.8f),
                ModelTransform.pivot(2.0f, 19.0f, 0.0f));
        return TexturedModelData.of(data, 128, 128);
    }

    @Override
    public void setAngles(Scp049Entity entity, float limbAngle, float limbDistance, float animationProgress, float headYaw, float headPitch) {
        float walk = MathHelper.cos(limbAngle * 0.6f) * 0.75f * limbDistance;
        this.head.yaw = headYaw * ((float) Math.PI / 180.0f);
        this.head.pitch = headPitch * ((float) Math.PI / 180.0f);
        this.right_arm.pitch = -0.2f + walk * 0.6f;
        this.left_arm.pitch = -0.35f - walk * 0.25f;
        this.right_leg.pitch = -walk * 0.5f;
        this.left_leg.pitch = walk * 0.5f;
    }

    @Override
    public ModelPart getPart() {
        return this.root;
    }
}
