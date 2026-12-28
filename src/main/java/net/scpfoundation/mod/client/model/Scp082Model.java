package net.scpfoundation.mod.client.model;

import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.model.SinglePartEntityModel;
import net.minecraft.util.math.MathHelper;
import net.scpfoundation.mod.entity.Scp082Entity;

public class Scp082Model extends SinglePartEntityModel<Scp082Entity> {
    private final ModelPart root;
    private final ModelPart head;
    private final ModelPart body;
    private final ModelPart right_arm;
    private final ModelPart left_arm;
    private final ModelPart right_leg;
    private final ModelPart left_leg;

    public Scp082Model(ModelPart root) {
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
                        .uv(51, 0).cuboid(-4.8f, -9.5f, -4.5f, 9.6f, 9.2f, 8.8f)
                        .uv(27, 75).cuboid(-4.2f, -1.0f, -5.0f, 8.4f, 3.0f, 4.5f)
                        .uv(25, 44).cuboid(-6.0f, -10.5f, -5.5f, 12.0f, 1.2f, 11.0f)
                        .uv(72, 44).cuboid(-4.2f, -15.5f, -4.0f, 8.4f, 5.0f, 8.0f),
                ModelTransform.pivot(0.0f, -7.5f, -0.6f));

        ModelPartData body = root.addChild("body",
                ModelPartBuilder.create()
                        .uv(0, 0).cuboid(-7.2f, 0.0f, -4.8f, 14.4f, 12.5f, 9.6f)
                        .uv(0, 24).cuboid(-6.5f, 11.5f, -5.2f, 13.0f, 7.5f, 10.4f)
                        .uv(0, 61).cuboid(-6.8f, 16.5f, -5.4f, 13.6f, 1.8f, 10.8f),
                ModelTransform.pivot(0.0f, -7.0f, 0.0f));

        ModelPartData right_arm = root.addChild("right_arm",
                ModelPartBuilder.create()
                        .uv(49, 24).cuboid(-4.2f, 0.0f, -2.5f, 4.4f, 12.5f, 5.0f)
                        .uv(51, 61).cuboid(-4.0f, 12.5f, -2.3f, 4.0f, 6.5f, 4.6f),
                ModelTransform.of(-7.4f, -5.5f, 0.0f, -0.120f, 0.000f, 0.080f));

        ModelPartData left_arm = root.addChild("left_arm",
                ModelPartBuilder.create()
                        .uv(70, 24).cuboid(-0.2f, 0.0f, -2.5f, 4.4f, 12.5f, 5.0f)
                        .uv(70, 61).cuboid(0.0f, 12.5f, -2.3f, 4.0f, 6.5f, 4.6f),
                ModelTransform.of(7.4f, -5.5f, 0.0f, -0.120f, 0.000f, -0.080f));

        ModelPartData right_leg = root.addChild("right_leg",
                ModelPartBuilder.create()
                        .uv(91, 24).cuboid(-2.8f, 0.0f, -2.8f, 5.6f, 9.5f, 5.6f)
                        .uv(89, 61).cuboid(-3.0f, 9.5f, -3.8f, 6.0f, 2.5f, 7.0f),
                ModelTransform.pivot(-3.4f, 12.0f, 0.0f));

        ModelPartData left_leg = root.addChild("left_leg",
                ModelPartBuilder.create()
                        .uv(0, 44).cuboid(-2.8f, 0.0f, -2.8f, 5.6f, 9.5f, 5.6f)
                        .uv(0, 75).cuboid(-3.0f, 9.5f, -3.8f, 6.0f, 2.5f, 7.0f),
                ModelTransform.pivot(3.4f, 12.0f, 0.0f));
        return TexturedModelData.of(data, 128, 128);
    }

    @Override
    public void setAngles(Scp082Entity entity, float limbAngle, float limbDistance, float animationProgress, float headYaw, float headPitch) {
        float stomp = MathHelper.cos(limbAngle * 0.48f) * 0.7f * limbDistance;
        this.head.yaw = headYaw * ((float) Math.PI / 180.0f) * 0.6f;
        this.right_arm.pitch = -0.12f + stomp * 0.65f;
        this.left_arm.pitch = -0.12f - stomp * 0.65f;
        this.right_leg.pitch = -stomp * 0.65f;
        this.left_leg.pitch = stomp * 0.65f;
    }

    @Override
    public ModelPart getPart() {
        return this.root;
    }
}
