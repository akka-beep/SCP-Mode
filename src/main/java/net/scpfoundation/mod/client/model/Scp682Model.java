package net.scpfoundation.mod.client.model;

import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.model.SinglePartEntityModel;
import net.minecraft.util.math.MathHelper;
import net.scpfoundation.mod.entity.Scp682Entity;

public class Scp682Model extends SinglePartEntityModel<Scp682Entity> {
    private final ModelPart root;
    private final ModelPart body;
    private final ModelPart head;
    private final ModelPart jaw;
    private final ModelPart tail_1;
    private final ModelPart tail_2;
    private final ModelPart tail_3;
    private final ModelPart front_right_leg;
    private final ModelPart front_left_leg;
    private final ModelPart back_right_leg;
    private final ModelPart back_left_leg;

    public Scp682Model(ModelPart root) {
        this.root = root;
        this.body = root.getChild("body");
        this.head = root.getChild("head");
        this.jaw = this.head.getChild("jaw");
        this.tail_1 = root.getChild("tail_1");
        this.tail_2 = this.tail_1.getChild("tail_2");
        this.tail_3 = this.tail_2.getChild("tail_3");
        this.front_right_leg = root.getChild("front_right_leg");
        this.front_left_leg = root.getChild("front_left_leg");
        this.back_right_leg = root.getChild("back_right_leg");
        this.back_left_leg = root.getChild("back_left_leg");
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData data = new ModelData();
        ModelPartData root = data.getRoot();
        ModelPartData body = root.addChild("body",
                ModelPartBuilder.create()
                        .uv(0, 0).cuboid(-8.5f, -6.5f, -11.0f, 17.0f, 12.5f, 21.0f)
                        .uv(77, 0).cuboid(-6.8f, 5.5f, -9.5f, 13.6f, 2.5f, 18.0f)
                        .uv(112, 35).cuboid(-9.2f, -3.2f, -5.5f, 1.4f, 7.5f, 10.5f)
                        .uv(139, 35).cuboid(7.8f, -3.2f, -5.5f, 1.4f, 7.5f, 10.5f)
                        .uv(142, 0).cuboid(-7.5f, -5.8f, 9.0f, 15.0f, 11.0f, 10.0f)
                        .uv(0, 94).cuboid(-6.5f, -9.0f, -12.0f, 13.0f, 3.0f, 8.5f)
                        .uv(41, 77).cuboid(-5.5f, -8.0f, -4.0f, 11.0f, 2.2f, 12.0f)
                        .uv(180, 57).cuboid(-9.8f, -7.0f, -11.0f, 1.6f, 9.5f, 6.0f)
                        .uv(197, 57).cuboid(8.2f, -7.0f, -10.0f, 1.6f, 9.5f, 6.0f)
                        .uv(166, 35).cuboid(-6.0f, -5.8f, -18.0f, 12.0f, 9.5f, 8.5f),
                ModelTransform.pivot(0.0f, 0.0f, 0.0f));

        ModelPartData head = root.addChild("head",
                ModelPartBuilder.create()
                        .uv(214, 57).cuboid(-6.0f, -6.2f, -7.5f, 12.0f, 7.2f, 8.0f)
                        .uv(0, 77).cuboid(-4.8f, -4.4f, -16.5f, 9.6f, 5.2f, 9.5f)
                        .uv(45, 94).cuboid(-3.6f, -3.4f, -22.0f, 7.2f, 4.2f, 6.0f)
                        .uv(88, 77).cuboid(-4.2f, 0.6f, -21.0f, 1.1f, 2.0f, 12.5f)
                        .uv(119, 77).cuboid(3.1f, 0.6f, -21.0f, 1.1f, 2.0f, 12.5f)
                        .uv(74, 94).cuboid(-6.4f, -7.8f, -4.0f, 12.8f, 2.8f, 6.5f),
                ModelTransform.pivot(0.0f, -2.8f, -17.5f));

        ModelPartData jaw = head.addChild("jaw",
                ModelPartBuilder.create()
                        .uv(0, 57).cuboid(-4.4f, 0.0f, -15.5f, 8.8f, 3.0f, 15.5f)
                        .uv(181, 77).cuboid(-3.8f, -1.3f, -14.5f, 0.9f, 1.5f, 11.0f)
                        .uv(206, 77).cuboid(2.9f, -1.3f, -14.5f, 0.9f, 1.5f, 11.0f),
                ModelTransform.of(0.0f, 1.4f, -6.0f, 0.160f, 0.000f, 0.000f));

        ModelPartData tail_1 = root.addChild("tail_1",
                ModelPartBuilder.create()
                        .uv(193, 0).cuboid(-5.2f, -4.5f, 0.0f, 10.4f, 8.0f, 13.0f)
                        .uv(115, 94).cuboid(-1.2f, -6.5f, 2.5f, 2.4f, 2.5f, 3.5f)
                        .uv(130, 94).cuboid(-1.2f, -6.5f, 8.0f, 2.4f, 2.5f, 3.5f),
                ModelTransform.of(0.0f, 0.5f, 18.0f, -0.080f, 0.140f, 0.000f));

        ModelPartData tail_2 = tail_1.addChild("tail_2",
                ModelPartBuilder.create()
                        .uv(51, 57).cuboid(-3.5f, -3.2f, 0.0f, 7.0f, 5.8f, 12.5f)
                        .uv(191, 94).cuboid(-0.9f, -5.0f, 3.5f, 1.8f, 2.0f, 3.5f),
                ModelTransform.of(0.0f, 0.5f, 12.5f, 0.020f, 0.220f, 0.000f));

        ModelPartData tail_3 = tail_2.addChild("tail_3",
                ModelPartBuilder.create()
                        .uv(150, 77).cuboid(-2.0f, -2.0f, 0.0f, 4.0f, 3.8f, 10.5f),
                ModelTransform.of(0.0f, 0.4f, 12.0f, 0.050f, 0.220f, 0.000f));

        ModelPartData front_right_leg = root.addChild("front_right_leg",
                ModelPartBuilder.create()
                        .uv(58, 35).cuboid(-4.8f, -1.5f, -3.2f, 5.4f, 12.5f, 6.4f)
                        .uv(92, 57).cuboid(-4.6f, 10.5f, -2.6f, 4.8f, 11.5f, 5.2f)
                        .uv(145, 94).cuboid(-4.9f, 20.0f, -5.8f, 5.2f, 2.0f, 4.2f),
                ModelTransform.pivot(-8.2f, 2.0f, -7.2f));

        ModelPartData front_left_leg = root.addChild("front_left_leg",
                ModelPartBuilder.create()
                        .uv(85, 35).cuboid(-0.6f, -1.5f, -3.2f, 5.4f, 12.5f, 6.4f)
                        .uv(115, 57).cuboid(-0.2f, 10.5f, -2.6f, 4.8f, 11.5f, 5.2f)
                        .uv(168, 94).cuboid(-0.3f, 20.0f, -5.8f, 5.2f, 2.0f, 4.2f),
                ModelTransform.pivot(8.2f, 2.0f, -7.2f));

        ModelPartData back_right_leg = root.addChild("back_right_leg",
                ModelPartBuilder.create()
                        .uv(0, 35).cuboid(-4.8f, -2.0f, -3.6f, 5.4f, 13.0f, 7.2f)
                        .uv(138, 57).cuboid(-4.6f, 10.5f, -2.4f, 4.6f, 11.5f, 5.0f)
                        .uv(204, 94).cuboid(-4.9f, 20.0f, -5.4f, 5.0f, 2.0f, 4.0f),
                ModelTransform.pivot(-7.5f, 2.0f, 12.5f));

        ModelPartData back_left_leg = root.addChild("back_left_leg",
                ModelPartBuilder.create()
                        .uv(29, 35).cuboid(-0.6f, -2.0f, -3.6f, 5.4f, 13.0f, 7.2f)
                        .uv(159, 57).cuboid(0.0f, 10.5f, -2.4f, 4.6f, 11.5f, 5.0f)
                        .uv(223, 94).cuboid(-0.1f, 20.0f, -5.4f, 5.0f, 2.0f, 4.0f),
                ModelTransform.pivot(7.5f, 2.0f, 12.5f));
        return TexturedModelData.of(data, 256, 128);
    }

    @Override
    public void setAngles(Scp682Entity entity, float limbAngle, float limbDistance, float animationProgress, float headYaw, float headPitch) {
        float stride = MathHelper.cos(limbAngle * 0.55f) * 0.7f * limbDistance;
        float sway = MathHelper.sin(animationProgress * 0.1f) * 0.14f;
        this.head.yaw = headYaw * ((float) Math.PI / 180.0f) * 0.65f;
        this.head.pitch = headPitch * ((float) Math.PI / 180.0f) * 0.5f;
        this.jaw.pitch = 0.16f + Math.max(0.0f, MathHelper.sin(animationProgress * 0.12f)) * 0.22f + limbDistance * 0.35f;
        this.tail_1.yaw = sway + stride * 0.3f;
        this.tail_2.yaw = sway * 1.4f;
        this.tail_3.yaw = sway * 1.8f;
        this.front_right_leg.pitch = stride;
        this.back_left_leg.pitch = stride;
        this.front_left_leg.pitch = -stride;
        this.back_right_leg.pitch = -stride;
    }

    @Override
    public ModelPart getPart() {
        return this.root;
    }
}
