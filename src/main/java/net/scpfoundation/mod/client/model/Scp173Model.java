package net.scpfoundation.mod.client.model;

import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.model.SinglePartEntityModel;
import net.minecraft.util.math.MathHelper;
import net.scpfoundation.mod.entity.Scp173Entity;

public class Scp173Model extends SinglePartEntityModel<Scp173Entity> {
    private final ModelPart root;
    private final ModelPart head;
    private final ModelPart body;
    private final ModelPart right_arm;
    private final ModelPart left_arm;
    private final ModelPart right_leg;
    private final ModelPart left_leg;

    public Scp173Model(ModelPart root) {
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
                        .uv(0, 0).cuboid(-5.5f, -13.0f, -5.0f, 11.0f, 11.0f, 10.0f)
                        .uv(0, 22).cuboid(-4.5f, -2.0f, -4.0f, 9.0f, 3.0f, 8.0f)
                        .uv(35, 22).cuboid(-4.5f, -14.0f, -4.0f, 9.0f, 1.0f, 8.0f)
                        .uv(0, 34).cuboid(-3.5f, 0.0f, -3.0f, 7.0f, 2.0f, 6.0f)
                        .uv(91, 34).cuboid(-3.5f, -12.0f, 5.0f, 1.0f, 1.0f, 4.0f)
                        .uv(0, 43).cuboid(2.2f, -9.0f, 5.0f, 1.0f, 1.0f, 3.0f)
                        .uv(9, 43).cuboid(-2.0f, -17.0f, -1.0f, 1.0f, 3.0f, 1.0f),
                ModelTransform.pivot(0.0f, 5.0f, 0.0f));

        ModelPartData body = root.addChild("body",
                ModelPartBuilder.create()
                        .uv(80, 0).cuboid(-4.5f, 0.0f, -3.5f, 9.0f, 6.0f, 7.0f)
                        .uv(43, 0).cuboid(-5.0f, 5.0f, -4.0f, 10.0f, 7.0f, 8.0f)
                        .uv(32, 43).cuboid(4.5f, 1.0f, 0.5f, 3.0f, 1.0f, 1.0f)
                        .uv(41, 43).cuboid(-7.5f, 2.0f, -0.5f, 3.0f, 1.0f, 1.0f)
                        .uv(14, 43).cuboid(-2.5f, 3.0f, 3.5f, 1.0f, 1.0f, 3.0f)
                        .uv(23, 43).cuboid(1.5f, 8.0f, 4.0f, 1.0f, 1.0f, 3.0f),
                ModelTransform.pivot(0.0f, 6.0f, 0.0f));

        ModelPartData right_arm = root.addChild("right_arm",
                ModelPartBuilder.create()
                        .uv(27, 34).cuboid(-3.0f, 0.0f, -1.5f, 3.0f, 5.0f, 3.0f)
                        .uv(102, 34).cuboid(-2.5f, 5.0f, -1.5f, 2.0f, 3.0f, 2.0f),
                ModelTransform.of(-4.5f, 7.0f, -0.5f, -0.350f, 0.000f, 0.220f));

        ModelPartData left_arm = root.addChild("left_arm",
                ModelPartBuilder.create()
                        .uv(40, 34).cuboid(0.0f, 0.0f, -1.5f, 3.0f, 5.0f, 3.0f)
                        .uv(111, 34).cuboid(0.5f, 5.0f, -1.5f, 2.0f, 3.0f, 2.0f),
                ModelTransform.of(4.5f, 7.0f, -0.5f, -0.350f, 0.000f, -0.220f));

        ModelPartData right_leg = root.addChild("right_leg",
                ModelPartBuilder.create()
                        .uv(70, 22).cuboid(-2.0f, 0.0f, -2.0f, 4.0f, 5.0f, 4.0f)
                        .uv(53, 34).cuboid(-2.2f, 5.0f, -2.5f, 4.0f, 2.0f, 5.0f),
                ModelTransform.pivot(-2.6f, 17.0f, 0.0f));

        ModelPartData left_leg = root.addChild("left_leg",
                ModelPartBuilder.create()
                        .uv(87, 22).cuboid(-2.0f, 0.0f, -2.0f, 4.0f, 5.0f, 4.0f)
                        .uv(72, 34).cuboid(-1.8f, 5.0f, -2.5f, 4.0f, 2.0f, 5.0f),
                ModelTransform.pivot(2.6f, 17.0f, 0.0f));
        return TexturedModelData.of(data, 128, 128);
    }

    @Override
    public void setAngles(Scp173Entity entity, float limbAngle, float limbDistance, float animationProgress, float headYaw, float headPitch) {
        // Rigid concrete sculpture — slight subtle head turn when unobserved
        this.head.yaw = headYaw * ((float) Math.PI / 180.0f) * 0.4f;
        this.head.pitch = headPitch * ((float) Math.PI / 180.0f) * 0.3f;
    }

    @Override
    public ModelPart getPart() {
        return this.root;
    }
}
