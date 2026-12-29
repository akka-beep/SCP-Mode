package net.scpfoundation.mod.client.model;

import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.model.SinglePartEntityModel;
import net.minecraft.util.math.MathHelper;
import net.scpfoundation.mod.entity.Scp1025Entity;

public class Scp1025Model extends SinglePartEntityModel<Scp1025Entity> {
    private final ModelPart root;
    private final ModelPart body;

    public Scp1025Model(ModelPart root) {
        this.root = root;
        this.body = root.getChild("body");
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData data = new ModelData();
        ModelPartData root = data.getRoot();
        ModelPartData body = root.addChild("body",
                ModelPartBuilder.create()
                        .uv(0, 23).cuboid(-6.5f, -2.2f, -5.5f, 13.0f, 2.2f, 11.0f)
                        .uv(0, 0).cuboid(-3.2f, -18.2f, -2.8f, 6.4f, 16.0f, 5.6f)
                        .uv(27, 0).cuboid(-8.5f, -20.8f, -6.8f, 17.0f, 2.8f, 13.6f)
                        .uv(49, 23).cuboid(-6.2f, -22.2f, -5.0f, 12.4f, 1.5f, 10.0f)
                        .uv(0, 38).cuboid(-5.6f, -23.4f, -4.4f, 5.4f, 1.4f, 8.8f)
                        .uv(31, 38).cuboid(0.2f, -23.4f, -4.4f, 5.4f, 1.4f, 8.8f)
                        .uv(96, 23).cuboid(-0.6f, -23.5f, -4.6f, 1.2f, 1.6f, 9.2f)
                        .uv(62, 38).cuboid(1.2f, -22.4f, -5.8f, 1.0f, 3.8f, 0.6f),
                ModelTransform.pivot(0.0f, 24.0f, 0.0f));
        return TexturedModelData.of(data, 128, 128);
    }

    @Override
    public void setAngles(Scp1025Entity entity, float limbAngle, float limbDistance, float animationProgress, float headYaw, float headPitch) {
        this.body.roll = MathHelper.sin(animationProgress * 0.05f) * 0.01f;
    }

    @Override
    public ModelPart getPart() {
        return this.root;
    }
}
