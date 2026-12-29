package net.scpfoundation.mod.client.model;

import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.model.SinglePartEntityModel;
import net.minecraft.util.math.MathHelper;
import net.scpfoundation.mod.entity.Scp939Entity;

public class Scp939Model extends SinglePartEntityModel<Scp939Entity> {
    private final ModelPart root;
    private final ModelPart body;
    private final ModelPart head;
    private final ModelPart jaw;
    private final ModelPart tail_1;
    private final ModelPart tail_2;
    private final ModelPart front_right_leg;
    private final ModelPart front_left_leg;
    private final ModelPart back_right_leg;
    private final ModelPart back_left_leg;

    public Scp939Model(ModelPart root) {
        this.root = root;
        this.body = root.getChild("body");
        this.head = root.getChild("head");
        this.jaw = this.head.getChild("jaw");
        this.tail_1 = root.getChild("tail_1");
        this.tail_2 = this.tail_1.getChild("tail_2");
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
                        .uv(0, 0).cuboid(-5.2f, -5.5f, -10.0f, 10.4f, 10.5f, 12.0f)
                        .uv(0, 24).cuboid(-4.2f, -4.2f, 1.5f, 8.4f, 8.5f, 8.0f)
                        .uv(47, 0).cuboid(-4.8f, -4.8f, 8.5f, 9.6f, 9.5f, 7.5f)
                        .uv(15, 42).cuboid(-3.5f, -5.5f, -14.8f, 7.0f, 7.5f, 5.8f)
                        .uv(30, 73).cuboid(-0.7f, -9.8f, -8.5f, 1.4f, 4.5f, 2.0f)
                        .uv(39, 73).cuboid(-0.7f, -10.4f, -4.2f, 1.4f, 5.0f, 2.0f)
                        .uv(48, 73).cuboid(-0.7f, -9.2f, 0.0f, 1.4f, 4.5f, 1.8f)
                        .uv(57, 73).cuboid(-0.7f, -8.2f, 4.2f, 1.4f, 4.0f, 1.8f)
                        .uv(66, 73).cuboid(-0.6f, -7.5f, 9.0f, 1.2f, 3.2f, 1.6f),
                ModelTransform.pivot(0.0f, -1.0f, 0.0f));

        ModelPartData head = root.addChild("head",
                ModelPartBuilder.create()
                        .uv(42, 42).cuboid(-4.2f, -4.5f, -6.8f, 8.4f, 6.2f, 7.0f)
                        .uv(75, 42).cuboid(-3.2f, -3.2f, -13.5f, 6.4f, 4.2f, 7.2f)
                        .uv(83, 59).cuboid(-2.7f, 0.8f, -12.6f, 0.8f, 1.9f, 6.2f)
                        .uv(100, 59).cuboid(1.9f, 0.8f, -12.6f, 0.8f, 1.9f, 6.2f),
                ModelTransform.of(0.0f, -3.2f, -14.0f, 0.060f, 0.000f, 0.000f));

        ModelPartData jaw = head.addChild("jaw",
                ModelPartBuilder.create()
                        .uv(29, 59).cuboid(-2.9f, 0.0f, -8.8f, 5.8f, 2.4f, 8.8f)
                        .uv(0, 73).cuboid(-2.4f, -1.4f, -8.0f, 0.7f, 1.5f, 6.0f)
                        .uv(15, 73).cuboid(1.7f, -1.4f, -8.0f, 0.7f, 1.5f, 6.0f),
                ModelTransform.of(0.0f, 1.2f, -4.0f, 0.220f, 0.000f, 0.000f));

        ModelPartData tail_1 = root.addChild("tail_1",
                ModelPartBuilder.create()
                        .uv(0, 59).cuboid(-2.2f, -2.0f, 0.0f, 4.4f, 4.0f, 8.5f)
                        .uv(17, 82).cuboid(-0.5f, -4.2f, 2.2f, 1.0f, 2.4f, 1.6f),
                ModelTransform.of(0.0f, -1.5f, 15.2f, -0.080f, 0.100f, 0.000f));

        ModelPartData tail_2 = tail_1.addChild("tail_2",
                ModelPartBuilder.create()
                        .uv(60, 59).cuboid(-1.3f, -1.4f, 0.0f, 2.6f, 2.8f, 7.5f),
                ModelTransform.of(0.0f, 0.0f, 8.2f, 0.060f, 0.160f, 0.000f));

        ModelPartData front_right_leg = root.addChild("front_right_leg",
                ModelPartBuilder.create()
                        .uv(35, 24).cuboid(-3.0f, -1.5f, -2.4f, 3.4f, 12.0f, 4.4f)
                        .uv(73, 24).cuboid(-2.7f, 10.0f, -1.8f, 2.8f, 11.2f, 3.4f)
                        .uv(75, 73).cuboid(-3.0f, 21.0f, -3.6f, 3.2f, 2.0f, 4.0f),
                ModelTransform.pivot(-5.0f, 1.0f, -7.2f));

        ModelPartData front_left_leg = root.addChild("front_left_leg",
                ModelPartBuilder.create()
                        .uv(54, 24).cuboid(-0.4f, -1.5f, -2.4f, 3.4f, 12.0f, 4.4f)
                        .uv(88, 24).cuboid(-0.1f, 10.0f, -1.8f, 2.8f, 11.2f, 3.4f)
                        .uv(92, 73).cuboid(-0.2f, 21.0f, -3.6f, 3.2f, 2.0f, 4.0f),
                ModelTransform.pivot(5.0f, 1.0f, -7.2f));

        ModelPartData back_right_leg = root.addChild("back_right_leg",
                ModelPartBuilder.create()
                        .uv(84, 0).cuboid(-3.0f, -1.8f, -2.6f, 3.4f, 12.2f, 4.8f)
                        .uv(103, 24).cuboid(-2.6f, 10.0f, -1.2f, 2.7f, 11.2f, 3.2f)
                        .uv(109, 73).cuboid(-2.9f, 21.0f, -3.0f, 3.1f, 2.0f, 3.8f),
                ModelTransform.pivot(-4.6f, 1.0f, 11.2f));

        ModelPartData back_left_leg = root.addChild("back_left_leg",
                ModelPartBuilder.create()
                        .uv(103, 0).cuboid(-0.4f, -1.8f, -2.6f, 3.4f, 12.2f, 4.8f)
                        .uv(0, 42).cuboid(-0.1f, 10.0f, -1.2f, 2.7f, 11.2f, 3.2f)
                        .uv(0, 82).cuboid(-0.2f, 21.0f, -3.0f, 3.1f, 2.0f, 3.8f),
                ModelTransform.pivot(4.6f, 1.0f, 11.2f));
        return TexturedModelData.of(data, 128, 128);
    }

    @Override
    public void setAngles(Scp939Entity entity, float limbAngle, float limbDistance, float animationProgress, float headYaw, float headPitch) {
        float stride = MathHelper.cos(limbAngle * 0.72f) * 0.95f * limbDistance;
        float sway = MathHelper.sin(animationProgress * 0.14f) * 0.18f;
        this.head.yaw = headYaw * ((float) Math.PI / 180.0f) * 0.75f;
        this.head.pitch = 0.06f + headPitch * ((float) Math.PI / 180.0f) * 0.5f;
        this.jaw.pitch = 0.22f + limbDistance * 0.42f + Math.max(0.0f, MathHelper.sin(animationProgress * 0.18f)) * 0.18f;
        this.tail_1.yaw = 0.1f + sway + stride * 0.2f;
        this.tail_2.yaw = 0.16f + sway * 1.4f;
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
