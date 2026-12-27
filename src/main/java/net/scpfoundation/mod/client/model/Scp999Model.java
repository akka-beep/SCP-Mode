package net.scpfoundation.mod.client.model;

import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.model.SinglePartEntityModel;
import net.scpfoundation.mod.entity.Scp999Entity;

public class Scp999Model extends SinglePartEntityModel<Scp999Entity> {
    private final ModelPart root;
    private final ModelPart body;

    public Scp999Model(ModelPart root) {
        this.root = root;
        this.body = root.getChild("body");
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData data = new ModelData();
        ModelPartData root = data.getRoot();
        root.addChild("body",
                ModelPartBuilder.create().uv(0, 0).cuboid(-7.0f, -10.0f, -7.0f, 14.0f, 10.0f, 14.0f),
                ModelTransform.pivot(0.0f, 24.0f, 0.0f));
        return TexturedModelData.of(data, 64, 64);
    }

    @Override
    public void setAngles(Scp999Entity entity, float limbAngle, float limbDistance, float animationProgress, float headYaw, float headPitch) {
        float squash = (float) Math.sin(animationProgress * 0.15f) * 0.08f;
        this.body.yScale = 1.0f + squash;
        this.body.xScale = 1.0f - squash * 0.5f;
        this.body.zScale = 1.0f - squash * 0.5f;
    }

    @Override
    public ModelPart getPart() {
        return this.root;
    }
}
