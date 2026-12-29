package net.scpfoundation.mod.client.model;

import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.model.SinglePartEntityModel;
import net.minecraft.util.math.MathHelper;
import net.scpfoundation.mod.entity.Scp303Entity;

public class Scp303Model extends SinglePartEntityModel<Scp303Entity> {
    private final ModelPart root;
    private final ModelPart head;
    private final ModelPart body;
    private final ModelPart right_arm;
    private final ModelPart left_arm;
    private final ModelPart right_leg;
    private final ModelPart left_leg;

    public Scp303Model(ModelPart root) {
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
                        .uv(26, 0).cuboid(-3.2f, -8.5f, -3.4f, 6.4f, 8.6f, 6.6f)
                        .uv(0, 19).cuboid(-2.8f, -5.4f, -3.9f, 5.6f, 4.6f, 0.9f),
                ModelTransform.pivot(0.0f, 2.0f, -1.0f));

        ModelPartData body = root.addChild("body",
                ModelPartBuilder.create()
                        .uv(55, 0).cuboid(-3.6f, -10.2f, -2.0f, 7.2f, 10.2f, 4.0f)
                        .uv(106, 0).cuboid(-1.1f, -9.8f, 1.8f, 2.2f, 9.0f, 1.0f),
                ModelTransform.pivot(0.0f, 12.0f, 0.0f));

        ModelPartData right_arm = root.addChild("right_arm",
                ModelPartBuilder.create()
                        .uv(0, 0).cuboid(-1.3f, 0.0f, -1.2f, 2.4f, 14.2f, 2.4f)
                        .uv(15, 19).cuboid(-1.5f, 14.0f, -1.6f, 2.8f, 2.4f, 2.8f),
                ModelTransform.pivot(-4.6f, 3.0f, 0.0f));

        ModelPartData left_arm = root.addChild("left_arm",
                ModelPartBuilder.create()
                        .uv(13, 0).cuboid(-1.1f, 0.0f, -1.2f, 2.4f, 14.2f, 2.4f)
                        .uv(28, 19).cuboid(-1.3f, 14.0f, -1.6f, 2.8f, 2.4f, 2.8f),
                ModelTransform.pivot(4.6f, 3.0f, 0.0f));

        ModelPartData right_leg = root.addChild("right_leg",
                ModelPartBuilder.create()
                        .uv(80, 0).cuboid(-1.3f, 0.0f, -1.3f, 2.6f, 12.0f, 2.6f),
                ModelTransform.pivot(-1.8f, 12.0f, 0.0f));

        ModelPartData left_leg = root.addChild("left_leg",
                ModelPartBuilder.create()
                        .uv(93, 0).cuboid(-1.3f, 0.0f, -1.3f, 2.6f, 12.0f, 2.6f),
                ModelTransform.pivot(1.8f, 12.0f, 0.0f));
        return TexturedModelData.of(data, 128, 128);
    }

    @Override
    public void setAngles(Scp303Entity entity, float limbAngle, float limbDistance, float animationProgress, float headYaw, float headPitch) {
        float breath = MathHelper.sin(animationProgress * 0.14f);
        this.head.yaw = headYaw * ((float) Math.PI / 180.0f) * 0.8f;
        this.body.pitch = 0.08f + breath * 0.03f;
        this.right_arm.pitch = -0.2f + breath * 0.05f - MathHelper.cos(limbAngle * 0.5f) * 0.5f * limbDistance;
        this.left_arm.pitch = -0.2f - breath * 0.05f + MathHelper.cos(limbAngle * 0.5f) * 0.5f * limbDistance;
        this.right_leg.pitch = -MathHelper.cos(limbAngle * 0.5f) * 0.7f * limbDistance;
        this.left_leg.pitch = MathHelper.cos(limbAngle * 0.5f) * 0.7f * limbDistance;
    }

    @Override
    public ModelPart getPart() {
        return this.root;
    }
}
