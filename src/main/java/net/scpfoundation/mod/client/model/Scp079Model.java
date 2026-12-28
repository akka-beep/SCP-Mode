package net.scpfoundation.mod.client.model;

import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.model.SinglePartEntityModel;
import net.minecraft.util.math.MathHelper;
import net.scpfoundation.mod.entity.Scp079Entity;

public class Scp079Model extends SinglePartEntityModel<Scp079Entity> {
    private final ModelPart root;
    private final ModelPart body;
    private final ModelPart head;

    public Scp079Model(ModelPart root) {
        this.root = root;
        this.body = root.getChild("body");
        this.head = root.getChild("head");
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData data = new ModelData();
        ModelPartData root = data.getRoot();
        ModelPartData body = root.addChild("body",
                ModelPartBuilder.create()
                        .uv(47, 0).cuboid(-8.5f, -1.5f, -7.5f, 17.0f, 1.5f, 15.0f)
                        .uv(0, 23).cuboid(-7.0f, -5.0f, -1.5f, 14.0f, 3.5f, 8.5f)
                        .uv(23, 37).cuboid(-7.5f, -3.2f, -7.2f, 15.0f, 1.7f, 5.5f)
                        .uv(25, 47).cuboid(-6.5f, -3.8f, -6.5f, 13.0f, 0.8f, 3.8f)
                        .uv(66, 37).cuboid(7.0f, -3.5f, 2.0f, 1.4f, 2.2f, 4.5f)
                        .uv(81, 37).cuboid(-8.2f, -4.2f, 1.5f, 1.2f, 3.0f, 4.2f)
                        .uv(101, 23).cuboid(-4.5f, -8.5f, 6.2f, 1.4f, 7.0f, 1.4f)
                        .uv(96, 37).cuboid(3.0f, -7.0f, 6.0f, 1.4f, 5.5f, 1.4f),
                ModelTransform.pivot(0.0f, 24.0f, 0.0f));

        ModelPartData head = root.addChild("head",
                ModelPartBuilder.create()
                        .uv(0, 47).cuboid(-3.2f, 0.0f, -2.2f, 6.4f, 1.5f, 4.4f)
                        .uv(0, 0).cuboid(-6.5f, -11.5f, -5.2f, 13.0f, 11.5f, 9.8f)
                        .uv(47, 23).cuboid(-4.8f, -9.8f, 4.4f, 9.6f, 8.0f, 3.0f)
                        .uv(74, 23).cuboid(-5.6f, -10.5f, -5.6f, 11.2f, 9.2f, 0.6f)
                        .uv(0, 37).cuboid(-4.8f, -9.7f, -5.8f, 9.6f, 7.4f, 0.3f)
                        .uv(60, 47).cuboid(4.0f, -1.1f, -5.7f, 1.2f, 0.7f, 0.3f),
                ModelTransform.pivot(0.0f, 17.8f, 2.2f));
        return TexturedModelData.of(data, 128, 128);
    }

    @Override
    public void setAngles(Scp079Entity entity, float limbAngle, float limbDistance, float animationProgress, float headYaw, float headPitch) {
        // Stationary terminal — CRT head subtly tracks nearest viewer
        this.head.yaw = MathHelper.clamp(headYaw * ((float) Math.PI / 180.0f) * 0.45f, -0.45f, 0.45f);
        this.head.pitch = MathHelper.clamp(headPitch * ((float) Math.PI / 180.0f) * 0.25f, -0.25f, 0.25f);
    }

    @Override
    public ModelPart getPart() {
        return this.root;
    }
}
