package net.scpfoundation.mod.client.model;

import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.model.SinglePartEntityModel;
import net.scpfoundation.mod.entity.Scp682Entity;

public class Scp682Model extends SinglePartEntityModel<Scp682Entity> {
    private final ModelPart root;
    private final ModelPart head;

    public Scp682Model(ModelPart root) {
        this.root = root;
        this.head = root.getChild("head");
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData data = new ModelData();
        ModelPartData root = data.getRoot();
        root.addChild("body",
                ModelPartBuilder.create().uv(0, 16).cuboid(-8.0f, -14.0f, -12.0f, 16.0f, 10.0f, 24.0f),
                ModelTransform.pivot(0.0f, 24.0f, 0.0f));
        root.addChild("head",
                ModelPartBuilder.create().uv(0, 0).cuboid(-5.0f, -4.0f, -12.0f, 10.0f, 7.0f, 12.0f),
                ModelTransform.pivot(0.0f, 13.0f, -11.0f));
        root.addChild("tail",
                ModelPartBuilder.create().uv(0, 32).cuboid(-3.0f, -3.0f, 0.0f, 6.0f, 6.0f, 18.0f),
                ModelTransform.pivot(0.0f, 16.0f, 12.0f));
        return TexturedModelData.of(data, 64, 64);
    }

    @Override
    public void setAngles(Scp682Entity entity, float limbAngle, float limbDistance, float animationProgress, float headYaw, float headPitch) {
        this.head.yaw = headYaw * ((float) Math.PI / 180.0f);
        this.head.pitch = headPitch * ((float) Math.PI / 180.0f);
    }

    @Override
    public ModelPart getPart() {
        return this.root;
    }
}
