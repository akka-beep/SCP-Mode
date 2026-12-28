package net.scpfoundation.mod.client.model;

import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.model.SinglePartEntityModel;
import net.minecraft.util.math.MathHelper;
import net.scpfoundation.mod.entity.Scp1471Entity;

public class Scp1471Model extends SinglePartEntityModel<Scp1471Entity> {
    private final ModelPart root;
    private final ModelPart head;
    private final ModelPart body;
    private final ModelPart right_arm;
    private final ModelPart left_arm;
    private final ModelPart right_leg;
    private final ModelPart left_leg;

    public Scp1471Model(ModelPart root) {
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
                        .uv(60, 0).cuboid(-3.6f, -6.8f, -3.4f, 7.2f, 6.2f, 6.8f)
                        .uv(27, 18).cuboid(-2.2f, -4.0f, -8.6f, 4.4f, 3.2f, 5.6f)
                        .uv(110, 18).cuboid(-3.6f, -11.0f, -0.5f, 2.0f, 4.5f, 2.2f)
                        .uv(0, 31).cuboid(1.6f, -11.0f, -0.5f, 2.0f, 4.5f, 2.2f)
                        .uv(50, 18).cuboid(-4.2f, -5.5f, 2.4f, 8.4f, 6.5f, 2.6f),
                ModelTransform.of(0.0f, -4.0f, 0.0f, 0.080f, 0.000f, 0.060f));

        ModelPartData body = root.addChild("body",
                ModelPartBuilder.create()
                        .uv(91, 0).cuboid(-4.5f, 0.0f, -2.5f, 9.0f, 7.5f, 5.0f)
                        .uv(75, 18).cuboid(-5.2f, -0.5f, -2.8f, 10.4f, 3.2f, 5.6f)
                        .uv(0, 18).cuboid(-3.8f, 7.0f, -2.1f, 7.6f, 6.5f, 4.2f),
                ModelTransform.pivot(0.0f, -3.5f, 0.0f));

        ModelPartData right_arm = root.addChild("right_arm",
                ModelPartBuilder.create()
                        .uv(0, 0).cuboid(-2.4f, 0.0f, -1.3f, 2.6f, 14.0f, 2.6f)
                        .uv(49, 31).cuboid(-2.3f, 14.0f, -1.8f, 2.4f, 2.2f, 3.0f),
                ModelTransform.of(-4.6f, -2.5f, 0.0f, -0.080f, 0.000f, 0.080f));

        ModelPartData left_arm = root.addChild("left_arm",
                ModelPartBuilder.create()
                        .uv(13, 0).cuboid(-0.2f, 0.0f, -1.3f, 2.6f, 14.0f, 2.6f)
                        .uv(62, 31).cuboid(-0.1f, 14.0f, -1.8f, 2.4f, 2.2f, 3.0f),
                ModelTransform.of(4.6f, -2.5f, 0.0f, -0.080f, 0.000f, -0.080f));

        ModelPartData right_leg = root.addChild("right_leg",
                ModelPartBuilder.create()
                        .uv(26, 0).cuboid(-1.6f, 0.0f, -1.6f, 3.2f, 12.8f, 3.2f)
                        .uv(11, 31).cuboid(-1.7f, 12.8f, -2.6f, 3.4f, 1.7f, 4.4f),
                ModelTransform.pivot(-2.1f, 9.5f, 0.0f));

        ModelPartData left_leg = root.addChild("left_leg",
                ModelPartBuilder.create()
                        .uv(43, 0).cuboid(-1.6f, 0.0f, -1.6f, 3.2f, 12.8f, 3.2f)
                        .uv(30, 31).cuboid(-1.7f, 12.8f, -2.6f, 3.4f, 1.7f, 4.4f),
                ModelTransform.pivot(2.1f, 9.5f, 0.0f));
        return TexturedModelData.of(data, 128, 128);
    }

    @Override
    public void setAngles(Scp1471Entity entity, float limbAngle, float limbDistance, float animationProgress, float headYaw, float headPitch) {
        float stalk = MathHelper.cos(limbAngle * 0.6f) * 0.8f * limbDistance;
        this.head.yaw = headYaw * ((float) Math.PI / 180.0f) * 0.8f;
        this.head.roll = 0.06f + MathHelper.sin(animationProgress * 0.05f) * 0.04f;
        this.right_arm.pitch = -0.08f + stalk * 0.7f;
        this.left_arm.pitch = -0.08f - stalk * 0.7f;
        this.right_leg.pitch = -stalk * 0.85f;
        this.left_leg.pitch = stalk * 0.85f;
    }

    @Override
    public ModelPart getPart() {
        return this.root;
    }
}
