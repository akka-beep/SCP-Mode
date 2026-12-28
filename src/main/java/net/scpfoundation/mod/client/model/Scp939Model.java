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
                        .uv(0, 0).cuboid(-4.2f, -3.5f, -9.0f, 8.4f, 6.5f, 10.0f)
                        .uv(39, 0).cuboid(-3.5f, -2.8f, 0.5f, 7.0f, 5.5f, 7.0f)
                        .uv(68, 0).cuboid(-3.9f, -3.2f, 6.5f, 7.8f, 6.0f, 6.0f)
                        .uv(84, 18).cuboid(-2.8f, -3.4f, -12.8f, 5.6f, 5.0f, 4.8f)
                        .uv(106, 41).cuboid(-0.6f, -6.2f, -7.5f, 1.2f, 3.0f, 1.8f)
                        .uv(67, 41).cuboid(-0.6f, -6.6f, -4.0f, 1.2f, 3.4f, 1.8f)
                        .uv(115, 41).cuboid(-0.6f, -5.8f, -0.5f, 1.2f, 2.8f, 1.6f)
                        .uv(0, 50).cuboid(-0.6f, -5.2f, 3.0f, 1.2f, 2.5f, 1.6f)
                        .uv(9, 50).cuboid(-0.5f, -4.8f, 6.8f, 1.0f, 2.2f, 1.4f),
                ModelTransform.pivot(0.0f, 13.0f, 0.0f));

        ModelPartData head = root.addChild("head",
                ModelPartBuilder.create()
                        .uv(0, 18).cuboid(-3.3f, -3.2f, -5.6f, 6.6f, 4.5f, 5.8f)
                        .uv(27, 18).cuboid(-2.6f, -2.3f, -11.4f, 5.2f, 3.2f, 6.2f)
                        .uv(78, 30).cuboid(-2.2f, 0.7f, -10.8f, 0.7f, 1.5f, 5.5f)
                        .uv(93, 30).cuboid(1.5f, 0.7f, -10.8f, 0.7f, 1.5f, 5.5f),
                ModelTransform.of(0.0f, 11.2f, -12.2f, 0.060f, 0.000f, 0.000f));

        ModelPartData jaw = head.addChild("jaw",
                ModelPartBuilder.create()
                        .uv(0, 30).cuboid(-2.3f, 0.0f, -7.5f, 4.6f, 1.8f, 7.5f)
                        .uv(108, 30).cuboid(-2.0f, -1.1f, -6.8f, 0.6f, 1.2f, 5.2f)
                        .uv(0, 41).cuboid(1.4f, -1.1f, -6.8f, 0.6f, 1.2f, 5.2f),
                ModelTransform.of(0.0f, 0.8f, -3.5f, 0.220f, 0.000f, 0.000f));

        ModelPartData tail_1 = root.addChild("tail_1",
                ModelPartBuilder.create()
                        .uv(97, 0).cuboid(-1.8f, -1.6f, 0.0f, 3.6f, 3.2f, 7.5f)
                        .uv(42, 50).cuboid(-0.4f, -3.2f, 2.0f, 0.8f, 1.8f, 1.4f),
                ModelTransform.of(0.0f, 12.2f, 12.2f, -0.080f, 0.100f, 0.000f));

        ModelPartData tail_2 = tail_1.addChild("tail_2",
                ModelPartBuilder.create()
                        .uv(27, 30).cuboid(-1.1f, -1.1f, 0.0f, 2.2f, 2.2f, 7.0f),
                ModelTransform.of(0.0f, 0.0f, 7.2f, 0.060f, 0.160f, 0.000f));

        ModelPartData front_right_leg = root.addChild("front_right_leg",
                ModelPartBuilder.create()
                        .uv(48, 30).cuboid(-2.4f, -1.0f, -1.8f, 2.6f, 6.0f, 3.4f)
                        .uv(15, 41).cuboid(-2.2f, 4.5f, -1.4f, 2.2f, 4.5f, 2.6f)
                        .uv(76, 41).cuboid(-2.4f, 8.6f, -2.8f, 2.6f, 1.4f, 3.2f),
                ModelTransform.pivot(-4.0f, 14.0f, -6.5f));

        ModelPartData front_left_leg = root.addChild("front_left_leg",
                ModelPartBuilder.create()
                        .uv(63, 30).cuboid(-0.2f, -1.0f, -1.8f, 2.6f, 6.0f, 3.4f)
                        .uv(28, 41).cuboid(0.0f, 4.5f, -1.4f, 2.2f, 4.5f, 2.6f)
                        .uv(91, 41).cuboid(-0.2f, 8.6f, -2.8f, 2.6f, 1.4f, 3.2f),
                ModelTransform.pivot(4.0f, 14.0f, -6.5f));

        ModelPartData back_right_leg = root.addChild("back_right_leg",
                ModelPartBuilder.create()
                        .uv(54, 18).cuboid(-2.4f, -1.2f, -2.0f, 2.6f, 6.2f, 4.0f)
                        .uv(41, 41).cuboid(-2.1f, 4.5f, -0.8f, 2.1f, 4.5f, 2.4f)
                        .uv(16, 50).cuboid(-2.3f, 8.6f, -2.4f, 2.5f, 1.4f, 3.0f),
                ModelTransform.pivot(-3.8f, 14.0f, 8.8f));

        ModelPartData back_left_leg = root.addChild("back_left_leg",
                ModelPartBuilder.create()
                        .uv(69, 18).cuboid(-0.2f, -1.2f, -2.0f, 2.6f, 6.2f, 4.0f)
                        .uv(54, 41).cuboid(0.0f, 4.5f, -0.8f, 2.1f, 4.5f, 2.4f)
                        .uv(29, 50).cuboid(-0.2f, 8.6f, -2.4f, 2.5f, 1.4f, 3.0f),
                ModelTransform.pivot(3.8f, 14.0f, 8.8f));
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
