package net.scpfoundation.mod.client.model;

import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.model.SinglePartEntityModel;
import net.minecraft.util.math.MathHelper;
import net.scpfoundation.mod.entity.Scp096Entity;

public class Scp096Model extends SinglePartEntityModel<Scp096Entity> {
    private final ModelPart root;
    private final ModelPart head;
    private final ModelPart jaw;
    private final ModelPart body;
    private final ModelPart right_arm;
    private final ModelPart left_arm;
    private final ModelPart right_leg;
    private final ModelPart left_leg;

    public Scp096Model(ModelPart root) {
        this.root = root;
        this.head = root.getChild("head");
        this.jaw = this.head.getChild("jaw");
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
                        .uv(18, 0).cuboid(-3.0f, -7.5f, -3.0f, 6.0f, 6.0f, 6.0f)
                        .uv(35, 14).cuboid(-2.5f, -1.5f, -2.5f, 5.0f, 2.0f, 5.0f)
                        .uv(111, 14).cuboid(-1.5f, 0.0f, -1.5f, 3.0f, 3.0f, 3.0f),
                ModelTransform.of(0.0f, -6.0f, -1.2f, 0.180f, 0.000f, 0.000f));

        ModelPartData jaw = head.addChild("jaw",
                ModelPartBuilder.create()
                        .uv(102, 0).cuboid(-2.5f, 0.0f, -2.4f, 5.0f, 4.0f, 4.0f),
                ModelTransform.of(0.0f, -1.2f, -0.5f, 0.350f, 0.000f, 0.000f));

        ModelPartData body = root.addChild("body",
                ModelPartBuilder.create()
                        .uv(61, 0).cuboid(-3.5f, 0.0f, -2.0f, 7.0f, 7.0f, 4.0f)
                        .uv(22, 23).cuboid(-5.0f, 0.0f, -1.5f, 10.0f, 2.0f, 3.0f)
                        .uv(0, 14).cuboid(-2.5f, 7.0f, -1.5f, 5.0f, 5.0f, 3.0f)
                        .uv(56, 14).cuboid(-3.0f, 11.0f, -1.8f, 6.0f, 3.0f, 3.6f)
                        .uv(101, 23).cuboid(-0.8f, 1.0f, 1.8f, 1.6f, 2.0f, 1.0f)
                        .uv(108, 23).cuboid(-0.8f, 4.0f, 1.8f, 1.6f, 2.0f, 1.0f)
                        .uv(115, 23).cuboid(-0.8f, 7.0f, 1.4f, 1.6f, 2.0f, 1.0f),
                ModelTransform.of(0.0f, -4.0f, 0.0f, 0.140f, 0.000f, 0.000f));

        ModelPartData right_arm = root.addChild("right_arm",
                ModelPartBuilder.create()
                        .uv(0, 0).cuboid(-2.0f, 0.0f, -1.0f, 2.0f, 11.0f, 2.0f)
                        .uv(49, 23).cuboid(-2.3f, 10.5f, -1.2f, 2.5f, 2.0f, 2.4f)
                        .uv(43, 0).cuboid(-2.0f, 12.0f, -1.0f, 2.0f, 10.0f, 2.0f)
                        .uv(0, 23).cuboid(-2.2f, 22.0f, -1.2f, 2.4f, 4.0f, 2.0f),
                ModelTransform.of(-5.0f, -3.5f, -0.2f, -0.080f, 0.000f, 0.080f));

        ModelPartData left_arm = root.addChild("left_arm",
                ModelPartBuilder.create()
                        .uv(9, 0).cuboid(0.0f, 0.0f, -1.0f, 2.0f, 11.0f, 2.0f)
                        .uv(62, 23).cuboid(-0.2f, 10.5f, -1.2f, 2.5f, 2.0f, 2.4f)
                        .uv(52, 0).cuboid(0.0f, 12.0f, -1.0f, 2.0f, 10.0f, 2.0f)
                        .uv(11, 23).cuboid(-0.2f, 22.0f, -1.2f, 2.4f, 4.0f, 2.0f),
                ModelTransform.of(5.0f, -3.5f, -0.2f, -0.080f, 0.000f, -0.080f));

        ModelPartData right_leg = root.addChild("right_leg",
                ModelPartBuilder.create()
                        .uv(84, 0).cuboid(-1.0f, 0.0f, -1.0f, 2.0f, 7.0f, 2.0f)
                        .uv(75, 23).cuboid(-1.2f, 6.5f, -1.3f, 2.4f, 2.0f, 2.5f)
                        .uv(17, 14).cuboid(-1.0f, 8.0f, -1.0f, 2.0f, 6.0f, 2.0f)
                        .uv(77, 14).cuboid(-1.2f, 14.0f, -3.0f, 2.4f, 1.5f, 4.5f),
                ModelTransform.pivot(-2.1f, 8.5f, 0.5f));

        ModelPartData left_leg = root.addChild("left_leg",
                ModelPartBuilder.create()
                        .uv(93, 0).cuboid(-1.0f, 0.0f, -1.0f, 2.0f, 7.0f, 2.0f)
                        .uv(88, 23).cuboid(-1.2f, 6.5f, -1.3f, 2.4f, 2.0f, 2.5f)
                        .uv(26, 14).cuboid(-1.0f, 8.0f, -1.0f, 2.0f, 6.0f, 2.0f)
                        .uv(94, 14).cuboid(-1.2f, 14.0f, -3.0f, 2.4f, 1.5f, 4.5f),
                ModelTransform.pivot(2.1f, 8.5f, 0.5f));
        return TexturedModelData.of(data, 128, 128);
    }

    @Override
    public void setAngles(Scp096Entity entity, float limbAngle, float limbDistance, float animationProgress, float headYaw, float headPitch) {
        float walk = MathHelper.cos(limbAngle * 0.7f) * 1.1f * limbDistance;
        this.head.yaw = headYaw * ((float) Math.PI / 180.0f);
        this.head.pitch = 0.18f + headPitch * ((float) Math.PI / 180.0f);
        // Jaw swings dramatically wide during pursuit!
        this.jaw.pitch = 0.35f + Math.min(0.95f, limbDistance * 1.1f) + MathHelper.sin(animationProgress * 0.25f) * 0.08f;
        this.right_arm.pitch = -0.08f + walk * 0.85f;
        this.left_arm.pitch = -0.08f - walk * 0.85f;
        this.right_leg.pitch = -walk;
        this.left_leg.pitch = walk;
    }

    @Override
    public ModelPart getPart() {
        return this.root;
    }
}
