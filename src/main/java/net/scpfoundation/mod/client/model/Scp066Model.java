package net.scpfoundation.mod.client.model;

import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.model.SinglePartEntityModel;
import net.minecraft.util.math.MathHelper;
import net.scpfoundation.mod.entity.Scp066Entity;

public class Scp066Model extends SinglePartEntityModel<Scp066Entity> {
    private final ModelPart root;
    private final ModelPart body;

    public Scp066Model(ModelPart root) {
        this.root = root;
        this.body = root.getChild("body");
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData data = new ModelData();
        ModelPartData root = data.getRoot();
        ModelPartData body = root.addChild("body",
                ModelPartBuilder.create()
                        .uv(0, 0).cuboid(-6.5f, -5.5f, -6.5f, 13.0f, 12.5f, 13.0f)
                        .uv(51, 27).cuboid(-7.8f, -3.2f, -4.2f, 15.6f, 7.5f, 8.4f)
                        .uv(53, 0).cuboid(-4.2f, -6.8f, -4.8f, 8.4f, 13.8f, 9.6f)
                        .uv(0, 27).cuboid(-4.5f, -3.8f, -7.6f, 9.0f, 7.5f, 15.2f)
                        .uv(0, 52).cuboid(-3.6f, -2.2f, -8.0f, 2.4f, 2.4f, 1.2f)
                        .uv(11, 52).cuboid(1.4f, -0.4f, -8.0f, 2.2f, 2.2f, 1.2f)
                        .uv(22, 52).cuboid(-0.8f, -7.4f, -2.0f, 2.4f, 1.4f, 2.4f)
                        .uv(102, 27).cuboid(7.2f, -1.8f, -1.2f, 1.2f, 2.4f, 2.4f)
                        .uv(113, 27).cuboid(-8.4f, -0.8f, 0.4f, 1.2f, 2.4f, 2.4f)
                        .uv(35, 52).cuboid(-1.5f, -2.0f, 7.0f, 2.4f, 2.4f, 1.2f),
                ModelTransform.pivot(0.0f, 17.0f, 0.0f));
        return TexturedModelData.of(data, 128, 128);
    }

    @Override
    public void setAngles(Scp066Entity entity, float limbAngle, float limbDistance, float animationProgress, float headYaw, float headPitch) {
        float roll = MathHelper.sin(animationProgress * 0.2f);
        this.body.pitch = roll * 0.14f + limbDistance * 0.25f;
        this.body.roll = MathHelper.cos(animationProgress * 0.16f) * 0.14f;
        this.body.yScale = 1.0f + roll * 0.07f;
    }

    @Override
    public ModelPart getPart() {
        return this.root;
    }
}
