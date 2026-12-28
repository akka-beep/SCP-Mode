package net.scpfoundation.mod.client.model;

import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.model.SinglePartEntityModel;
import net.minecraft.util.math.MathHelper;
import net.scpfoundation.mod.entity.Scp058Entity;

public class Scp058Model extends SinglePartEntityModel<Scp058Entity> {
    private final ModelPart root;
    private final ModelPart body;
    private final ModelPart tail_1;
    private final ModelPart tail_2;
    private final ModelPart front_right_leg;
    private final ModelPart front_left_leg;
    private final ModelPart back_right_leg;
    private final ModelPart back_left_leg;

    public Scp058Model(ModelPart root) {
        this.root = root;
        this.body = root.getChild("body");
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
                        .uv(0, 0).cuboid(-4.8f, -5.5f, -4.8f, 9.6f, 9.5f, 9.6f)
                        .uv(77, 0).cuboid(-3.4f, 3.5f, -3.4f, 6.8f, 3.0f, 6.8f)
                        .uv(17, 21).cuboid(-2.6f, -8.5f, -2.2f, 2.2f, 3.2f, 2.2f)
                        .uv(30, 21).cuboid(0.6f, -8.0f, -1.0f, 2.0f, 2.8f, 2.0f)
                        .uv(39, 21).cuboid(-0.8f, -7.5f, 1.4f, 1.8f, 2.2f, 1.8f),
                ModelTransform.pivot(0.0f, 12.0f, 0.0f));

        ModelPartData tail_1 = root.addChild("tail_1",
                ModelPartBuilder.create()
                        .uv(106, 0).cuboid(-1.2f, -1.2f, 0.0f, 2.4f, 2.4f, 6.5f),
                ModelTransform.of(0.0f, 10.0f, 4.6f, 0.450f, 0.000f, 0.000f));

        ModelPartData tail_2 = tail_1.addChild("tail_2",
                ModelPartBuilder.create()
                        .uv(0, 21).cuboid(-0.9f, -0.9f, 0.0f, 1.8f, 1.8f, 5.8f)
                        .uv(48, 21).cuboid(-0.5f, -0.5f, 5.6f, 1.0f, 1.0f, 3.2f),
                ModelTransform.of(0.0f, 0.0f, 6.2f, 0.750f, 0.000f, 0.000f));

        ModelPartData front_right_leg = root.addChild("front_right_leg",
                ModelPartBuilder.create()
                        .uv(59, 21).cuboid(-4.8f, -1.0f, -1.0f, 5.0f, 2.0f, 2.0f)
                        .uv(41, 0).cuboid(-5.4f, 0.8f, -0.9f, 1.8f, 9.2f, 1.8f),
                ModelTransform.pivot(-4.6f, 14.0f, -3.2f));

        ModelPartData front_left_leg = root.addChild("front_left_leg",
                ModelPartBuilder.create()
                        .uv(74, 21).cuboid(-0.2f, -1.0f, -1.0f, 5.0f, 2.0f, 2.0f)
                        .uv(50, 0).cuboid(3.6f, 0.8f, -0.9f, 1.8f, 9.2f, 1.8f),
                ModelTransform.pivot(4.6f, 14.0f, -3.2f));

        ModelPartData back_right_leg = root.addChild("back_right_leg",
                ModelPartBuilder.create()
                        .uv(89, 21).cuboid(-4.8f, -1.0f, -1.0f, 5.0f, 2.0f, 2.0f)
                        .uv(59, 0).cuboid(-5.4f, 0.8f, -0.9f, 1.8f, 9.2f, 1.8f),
                ModelTransform.pivot(-4.6f, 14.0f, 3.2f));

        ModelPartData back_left_leg = root.addChild("back_left_leg",
                ModelPartBuilder.create()
                        .uv(104, 21).cuboid(-0.2f, -1.0f, -1.0f, 5.0f, 2.0f, 2.0f)
                        .uv(68, 0).cuboid(3.6f, 0.8f, -0.9f, 1.8f, 9.2f, 1.8f),
                ModelTransform.pivot(4.6f, 14.0f, 3.2f));
        return TexturedModelData.of(data, 128, 128);
    }

    @Override
    public void setAngles(Scp058Entity entity, float limbAngle, float limbDistance, float animationProgress, float headYaw, float headPitch) {
        float scuttle = MathHelper.cos(limbAngle * 1.1f) * 0.9f * limbDistance;
        float whip = MathHelper.sin(animationProgress * 0.22f) * 0.28f;
        this.tail_1.pitch = 0.45f + whip * 0.5f;
        this.tail_2.pitch = 0.75f + whip;
        this.body.yScale = 1.0f + MathHelper.sin(animationProgress * 0.28f) * 0.06f;
        this.front_right_leg.pitch = scuttle;
        this.back_left_leg.pitch = scuttle;
        this.front_left_leg.pitch = -scuttle;
        this.back_right_leg.pitch = -scuttle;
    }

    @Override
    public ModelPart getPart() {
        return this.root;
    }
}
