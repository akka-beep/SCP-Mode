package net.scpfoundation.mod.client.model;

import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.model.SinglePartEntityModel;
import net.minecraft.util.math.MathHelper;
import net.scpfoundation.mod.entity.Scp1048Entity;

public class Scp1048Model extends SinglePartEntityModel<Scp1048Entity> {
    private final ModelPart root;
    private final ModelPart head;
    private final ModelPart body;
    private final ModelPart right_arm;
    private final ModelPart left_arm;
    private final ModelPart right_leg;
    private final ModelPart left_leg;

    public Scp1048Model(ModelPart root) {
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
                        .uv(0, 0).cuboid(-3.2f, -5.2f, -2.8f, 6.4f, 5.4f, 5.6f)
                        .uv(106, 0).cuboid(-1.6f, -2.6f, -3.8f, 3.2f, 2.4f, 1.4f)
                        .uv(0, 13).cuboid(-3.6f, -6.8f, -1.0f, 2.2f, 2.2f, 1.4f)
                        .uv(11, 13).cuboid(1.4f, -6.8f, -1.0f, 2.2f, 2.2f, 1.4f),
                ModelTransform.pivot(0.0f, 14.5f, 0.0f));

        ModelPartData body = root.addChild("body",
                ModelPartBuilder.create()
                        .uv(27, 0).cuboid(-3.0f, 0.0f, -2.4f, 6.0f, 6.2f, 4.8f)
                        .uv(22, 13).cuboid(-2.0f, 1.0f, -2.7f, 4.0f, 4.0f, 0.6f)
                        .uv(33, 13).cuboid(-1.0f, 4.2f, 2.2f, 2.0f, 2.0f, 1.4f),
                ModelTransform.pivot(0.0f, 14.8f, 0.0f));

        ModelPartData right_arm = root.addChild("right_arm",
                ModelPartBuilder.create()
                        .uv(50, 0).cuboid(-2.0f, 0.0f, -1.1f, 2.2f, 4.6f, 2.2f),
                ModelTransform.of(-3.0f, 15.6f, 0.0f, -0.250f, 0.000f, 0.350f));

        ModelPartData left_arm = root.addChild("left_arm",
                ModelPartBuilder.create()
                        .uv(63, 0).cuboid(-0.2f, 0.0f, -1.1f, 2.2f, 4.6f, 2.2f),
                ModelTransform.of(3.0f, 15.6f, 0.0f, -0.250f, 0.000f, -0.350f));

        ModelPartData right_leg = root.addChild("right_leg",
                ModelPartBuilder.create()
                        .uv(76, 0).cuboid(-1.2f, 0.0f, -2.2f, 2.4f, 3.5f, 3.6f),
                ModelTransform.pivot(-1.8f, 20.5f, 0.0f));

        ModelPartData left_leg = root.addChild("left_leg",
                ModelPartBuilder.create()
                        .uv(91, 0).cuboid(-1.2f, 0.0f, -2.2f, 2.4f, 3.5f, 3.6f),
                ModelTransform.pivot(1.8f, 20.5f, 0.0f));
        return TexturedModelData.of(data, 128, 128);
    }

    @Override
    public void setAngles(Scp1048Entity entity, float limbAngle, float limbDistance, float animationProgress, float headYaw, float headPitch) {
        float waddle = MathHelper.cos(limbAngle * 0.9f) * 0.85f * limbDistance;
        this.head.yaw = headYaw * ((float) Math.PI / 180.0f);
        this.head.roll = MathHelper.sin(animationProgress * 0.1f) * 0.08f;
        this.right_arm.pitch = -0.25f + waddle * 0.7f;
        this.left_arm.pitch = -0.25f - waddle * 0.7f;
        this.right_leg.pitch = -waddle * 0.8f;
        this.left_leg.pitch = waddle * 0.8f;
    }

    @Override
    public ModelPart getPart() {
        return this.root;
    }
}
