package net.scpfoundation.mod.client.model;

import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.model.SinglePartEntityModel;
import net.minecraft.util.math.MathHelper;
import net.scpfoundation.mod.entity.Scp012Entity;

public class Scp012Model extends SinglePartEntityModel<Scp012Entity> {
    private final ModelPart root;
    private final ModelPart body;
    private final ModelPart head;

    public Scp012Model(ModelPart root) {
        this.root = root;
        this.body = root.getChild("body");
        this.head = root.getChild("head");
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData data = new ModelData();
        ModelPartData root = data.getRoot();
        ModelPartData body = root.addChild("body",
                ModelPartBuilder.create()
                        .uv(94, 0).cuboid(-5.5f, -1.4f, -1.2f, 11.0f, 1.4f, 2.4f)
                        .uv(9, 0).cuboid(-1.2f, -1.4f, -5.5f, 2.4f, 1.4f, 11.0f)
                        .uv(0, 0).cuboid(-0.9f, -15.5f, -0.9f, 1.8f, 14.2f, 1.8f)
                        .uv(38, 0).cuboid(-6.5f, -21.2f, -1.2f, 13.0f, 8.5f, 1.1f)
                        .uv(5, 18).cuboid(-6.5f, -13.2f, -2.6f, 13.0f, 1.0f, 2.0f),
                ModelTransform.pivot(0.0f, 24.0f, 0.0f));

        ModelPartData head = root.addChild("head",
                ModelPartBuilder.create()
                        .uv(69, 0).cuboid(-5.4f, -4.2f, -0.8f, 10.8f, 7.8f, 0.6f)
                        .uv(0, 18).cuboid(-3.2f, 3.4f, -0.9f, 0.8f, 2.6f, 0.5f)
                        .uv(123, 0).cuboid(2.4f, 3.4f, -0.9f, 0.9f, 3.4f, 0.5f),
                ModelTransform.pivot(0.0f, 7.0f, -1.2f));
        return TexturedModelData.of(data, 128, 128);
    }

    @Override
    public void setAngles(Scp012Entity entity, float limbAngle, float limbDistance, float animationProgress, float headYaw, float headPitch) {
        this.head.roll = MathHelper.sin(animationProgress * 0.08f) * 0.04f;
    }

    @Override
    public ModelPart getPart() {
        return this.root;
    }
}
