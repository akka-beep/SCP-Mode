package net.scpfoundation.mod.client.model;

import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.model.SinglePartEntityModel;
import net.minecraft.util.math.MathHelper;
import net.scpfoundation.mod.entity.Scp087Entity;

public class Scp087Model extends SinglePartEntityModel<Scp087Entity> {
    private final ModelPart root;
    private final ModelPart head;
    private final ModelPart body;

    public Scp087Model(ModelPart root) {
        this.root = root;
        this.head = root.getChild("head");
        this.body = root.getChild("body");
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData data = new ModelData();
        ModelPartData root = data.getRoot();
        ModelPartData head = root.addChild("head",
                ModelPartBuilder.create()
                        .uv(29, 0).cuboid(-4.2f, -5.5f, -2.6f, 8.4f, 10.5f, 3.4f)
                        .uv(0, 0).cuboid(-4.6f, -6.0f, 0.4f, 9.2f, 11.5f, 3.6f),
                ModelTransform.pivot(0.0f, 6.0f, 0.0f));

        ModelPartData body = root.addChild("body",
                ModelPartBuilder.create()
                        .uv(56, 0).cuboid(-4.0f, 0.0f, -1.8f, 8.0f, 5.5f, 4.0f)
                        .uv(81, 0).cuboid(-3.2f, 5.0f, -1.2f, 6.4f, 5.0f, 3.2f)
                        .uv(104, 0).cuboid(-2.0f, 9.5f, -0.8f, 4.0f, 3.0f, 1.6f),
                ModelTransform.pivot(0.0f, 11.5f, 0.0f));
        return TexturedModelData.of(data, 128, 128);
    }

    @Override
    public void setAngles(Scp087Entity entity, float limbAngle, float limbDistance, float animationProgress, float headYaw, float headPitch) {
        float hover = MathHelper.sin(animationProgress * 0.09f) * 0.06f;
        this.head.yaw = headYaw * ((float) Math.PI / 180.0f) * 0.7f;
        this.head.pitch = headPitch * ((float) Math.PI / 180.0f) * 0.5f + hover;
        this.body.roll = MathHelper.cos(animationProgress * 0.07f) * 0.05f;
    }

    @Override
    public ModelPart getPart() {
        return this.root;
    }
}
