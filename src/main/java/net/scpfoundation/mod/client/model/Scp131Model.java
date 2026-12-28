package net.scpfoundation.mod.client.model;

import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.model.SinglePartEntityModel;
import net.minecraft.util.math.MathHelper;
import net.scpfoundation.mod.entity.Scp131Entity;

public class Scp131Model extends SinglePartEntityModel<Scp131Entity> {
    private final ModelPart root;
    private final ModelPart body;

    public Scp131Model(ModelPart root) {
        this.root = root;
        this.body = root.getChild("body");
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData data = new ModelData();
        ModelPartData root = data.getRoot();
        ModelPartData body = root.addChild("body",
                ModelPartBuilder.create()
                        .uv(0, 15).cuboid(-2.2f, 1.4f, -2.2f, 4.4f, 1.6f, 4.4f)
                        .uv(0, 0).cuboid(-4.4f, -3.2f, -4.4f, 8.8f, 4.8f, 8.8f)
                        .uv(37, 0).cuboid(-3.6f, -6.4f, -3.6f, 7.2f, 3.4f, 7.2f)
                        .uv(70, 0).cuboid(-2.2f, -8.6f, -2.2f, 4.4f, 2.4f, 4.4f)
                        .uv(91, 0).cuboid(-1.8f, -4.2f, 4.2f, 3.6f, 3.2f, 3.2f)
                        .uv(21, 15).cuboid(-2.6f, -5.4f, -4.9f, 5.2f, 5.2f, 0.9f),
                ModelTransform.pivot(0.0f, 21.0f, 0.0f));
        return TexturedModelData.of(data, 128, 128);
    }

    @Override
    public void setAngles(Scp131Entity entity, float limbAngle, float limbDistance, float animationProgress, float headYaw, float headPitch) {
        float bob = MathHelper.sin(animationProgress * 0.22f);
        this.body.yaw = headYaw * ((float) Math.PI / 180.0f) * 0.25f;
        this.body.pitch = bob * 0.08f;
        this.body.roll = MathHelper.cos(animationProgress * 0.15f) * 0.06f;
    }

    @Override
    public ModelPart getPart() {
        return this.root;
    }
}
