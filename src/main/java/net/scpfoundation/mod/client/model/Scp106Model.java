package net.scpfoundation.mod.client.model;

import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.model.SinglePartEntityModel;
import net.minecraft.util.math.MathHelper;
import net.scpfoundation.mod.entity.Scp106Entity;

public class Scp106Model extends SinglePartEntityModel<Scp106Entity> {
    private final ModelPart root;
    private final ModelPart head;
    private final ModelPart body;
    private final ModelPart right_arm;
    private final ModelPart left_arm;
    private final ModelPart right_leg;
    private final ModelPart left_leg;

    public Scp106Model(ModelPart root) {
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
                        .uv(65, 0).cuboid(-3.6f, -7.5f, -3.5f, 7.2f, 7.5f, 7.0f)
                        .uv(88, 31).cuboid(-2.2f, -0.5f, -1.5f, 4.4f, 2.5f, 3.5f)
                        .uv(29, 41).cuboid(-2.2f, -0.4f, -3.6f, 1.0f, 2.4f, 1.0f)
                        .uv(13, 41).cuboid(1.5f, -5.0f, 3.4f, 1.2f, 4.0f, 0.8f),
                ModelTransform.of(0.0f, 0.0f, -2.5f, 0.280f, 0.000f, 0.000f));

        ModelPartData body = root.addChild("body",
                ModelPartBuilder.create()
                        .uv(96, 0).cuboid(-4.2f, 0.0f, -2.8f, 8.4f, 7.0f, 5.4f)
                        .uv(107, 31).cuboid(-3.2f, 0.5f, 2.2f, 6.4f, 5.0f, 2.0f)
                        .uv(13, 18).cuboid(-3.4f, 6.5f, -2.0f, 6.8f, 5.5f, 4.2f)
                        .uv(70, 31).cuboid(2.8f, 7.0f, -2.3f, 1.2f, 5.2f, 1.2f)
                        .uv(79, 31).cuboid(-3.8f, 5.0f, 1.5f, 1.2f, 6.0f, 1.2f),
                ModelTransform.of(0.0f, 1.0f, -0.5f, 0.260f, 0.000f, 0.000f));

        ModelPartData right_arm = root.addChild("right_arm",
                ModelPartBuilder.create()
                        .uv(98, 18).cuboid(-2.6f, 0.0f, -1.4f, 2.8f, 7.0f, 2.8f)
                        .uv(38, 18).cuboid(-2.4f, 6.8f, -1.2f, 2.4f, 7.5f, 2.4f)
                        .uv(0, 41).cuboid(-2.5f, 14.0f, -1.4f, 2.6f, 3.0f, 2.2f),
                ModelTransform.of(-4.4f, 2.0f, -1.0f, -0.450f, 0.000f, 0.120f));

        ModelPartData left_arm = root.addChild("left_arm",
                ModelPartBuilder.create()
                        .uv(51, 18).cuboid(-0.2f, 0.0f, -1.4f, 2.8f, 7.5f, 2.8f)
                        .uv(0, 18).cuboid(0.0f, 7.3f, -1.2f, 2.4f, 8.5f, 2.4f)
                        .uv(20, 41).cuboid(0.5f, 15.5f, -1.0f, 1.2f, 3.0f, 1.2f),
                ModelTransform.of(4.4f, 2.0f, -1.0f, -0.280f, 0.000f, -0.140f));

        ModelPartData right_leg = root.addChild("right_leg",
                ModelPartBuilder.create()
                        .uv(64, 18).cuboid(-1.6f, 0.0f, -1.6f, 3.2f, 6.5f, 3.2f)
                        .uv(111, 18).cuboid(-1.5f, 6.2f, -1.5f, 3.0f, 5.8f, 3.0f),
                ModelTransform.pivot(-2.1f, 12.0f, 0.5f));

        ModelPartData left_leg = root.addChild("left_leg",
                ModelPartBuilder.create()
                        .uv(81, 18).cuboid(-1.6f, 0.0f, -1.6f, 3.2f, 6.5f, 3.2f)
                        .uv(0, 31).cuboid(-1.5f, 6.2f, -1.5f, 3.0f, 5.8f, 3.0f),
                ModelTransform.pivot(2.1f, 12.0f, 0.5f));

        ModelPartData puddle = root.addChild("puddle",
                ModelPartBuilder.create()
                        .uv(0, 0).cuboid(-8.0f, 0.0f, -8.0f, 16.0f, 0.4f, 16.0f)
                        .uv(13, 31).cuboid(-10.0f, 0.0f, -3.0f, 20.0f, 0.3f, 8.0f),
                ModelTransform.pivot(0.0f, 23.6f, 0.0f));
        return TexturedModelData.of(data, 128, 128);
    }

    @Override
    public void setAngles(Scp106Entity entity, float limbAngle, float limbDistance, float animationProgress, float headYaw, float headPitch) {
        float shamble = MathHelper.cos(limbAngle * 0.45f) * 0.8f * limbDistance;
        this.head.yaw = headYaw * ((float) Math.PI / 180.0f) * 0.8f;
        this.head.pitch = 0.28f + MathHelper.sin(animationProgress * 0.06f) * 0.04f;
        this.right_arm.pitch = -0.45f + shamble * 0.6f;
        this.left_arm.pitch = -0.28f - shamble * 0.6f;
        this.right_leg.pitch = -shamble * 0.7f;
        this.left_leg.pitch = shamble * 0.7f;
    }

    @Override
    public ModelPart getPart() {
        return this.root;
    }
}
