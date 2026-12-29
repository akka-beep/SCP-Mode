package net.scpfoundation.mod.client.model;

import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.model.SinglePartEntityModel;
import net.minecraft.util.math.MathHelper;
import net.scpfoundation.mod.entity.Scp966Entity;

public class Scp966Model extends SinglePartEntityModel<Scp966Entity> {
    private final ModelPart root;
    private final ModelPart head;
    private final ModelPart body;
    private final ModelPart right_arm;
    private final ModelPart left_arm;
    private final ModelPart right_leg;
    private final ModelPart left_leg;

    public Scp966Model(ModelPart root) {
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
                        .uv(52, 0).cuboid(-2.8f, -7.0f, -3.0f, 5.6f, 7.0f, 6.0f)
                        .uv(7, 16).cuboid(-2.2f, -1.8f, -3.4f, 4.4f, 1.8f, 1.4f),
                ModelTransform.pivot(0.0f, 3.0f, -1.2f));

        ModelPartData body = root.addChild("body",
                ModelPartBuilder.create()
                        .uv(77, 0).cuboid(-3.2f, -10.2f, -1.8f, 6.4f, 7.2f, 3.6f)
                        .uv(100, 0).cuboid(-2.2f, -3.2f, -1.4f, 4.4f, 3.2f, 2.8f),
                ModelTransform.pivot(0.0f, 13.0f, 0.0f));

        ModelPartData right_arm = root.addChild("right_arm",
                ModelPartBuilder.create()
                        .uv(0, 0).cuboid(-1.1f, 0.0f, -1.1f, 2.2f, 11.4f, 2.2f)
                        .uv(117, 0).cuboid(-0.9f, 11.2f, -1.8f, 1.8f, 3.8f, 1.0f),
                ModelTransform.of(-4.2f, 4.0f, 0.0f, -0.250f, 0.000f, 0.080f));

        ModelPartData left_arm = root.addChild("left_arm",
                ModelPartBuilder.create()
                        .uv(13, 0).cuboid(-1.1f, 0.0f, -1.1f, 2.2f, 11.4f, 2.2f)
                        .uv(0, 16).cuboid(-0.9f, 11.2f, -1.8f, 1.8f, 3.8f, 1.0f),
                ModelTransform.of(4.2f, 4.0f, 0.0f, -0.250f, 0.000f, -0.080f));

        ModelPartData right_leg = root.addChild("right_leg",
                ModelPartBuilder.create()
                        .uv(26, 0).cuboid(-1.2f, 0.0f, -1.2f, 2.4f, 11.0f, 2.4f),
                ModelTransform.pivot(-1.8f, 13.0f, 0.0f));

        ModelPartData left_leg = root.addChild("left_leg",
                ModelPartBuilder.create()
                        .uv(39, 0).cuboid(-1.2f, 0.0f, -1.2f, 2.4f, 11.0f, 2.4f),
                ModelTransform.pivot(1.8f, 13.0f, 0.0f));
        return TexturedModelData.of(data, 128, 128);
    }

    @Override
    public void setAngles(Scp966Entity entity, float limbAngle, float limbDistance, float animationProgress, float headYaw, float headPitch) {
        float stalk = MathHelper.sin(animationProgress * 0.18f);
        this.head.yaw = headYaw * ((float) Math.PI / 180.0f);
        this.right_arm.pitch = -0.35f + stalk * 0.08f + MathHelper.cos(limbAngle * 0.7f) * 0.6f * limbDistance;
        this.left_arm.pitch = -0.35f - stalk * 0.08f - MathHelper.cos(limbAngle * 0.7f) * 0.6f * limbDistance;
        this.right_leg.pitch = -MathHelper.cos(limbAngle * 0.7f) * 1.0f * limbDistance;
        this.left_leg.pitch = MathHelper.cos(limbAngle * 0.7f) * 1.0f * limbDistance;
    }

    @Override
    public ModelPart getPart() {
        return this.root;
    }
}
