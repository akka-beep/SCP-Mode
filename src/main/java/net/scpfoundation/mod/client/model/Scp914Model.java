package net.scpfoundation.mod.client.model;

import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.model.SinglePartEntityModel;
import net.minecraft.util.math.MathHelper;
import net.scpfoundation.mod.entity.Scp914Entity;

public class Scp914Model extends SinglePartEntityModel<Scp914Entity> {
    private final ModelPart root;
    private final ModelPart body;
    private final ModelPart head;

    public Scp914Model(ModelPart root) {
        this.root = root;
        this.body = root.getChild("body");
        this.head = root.getChild("head");
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData data = new ModelData();
        ModelPartData root = data.getRoot();
        ModelPartData body = root.addChild("body",
                ModelPartBuilder.create()
                        .uv(0, 85).cuboid(-20.0f, -2.4f, -10.5f, 40.0f, 2.4f, 21.0f)
                        .uv(0, 0).cuboid(-19.0f, -36.0f, -9.5f, 38.0f, 33.8f, 19.0f)
                        .uv(0, 110).cuboid(-20.0f, -38.0f, -10.2f, 40.0f, 2.2f, 20.4f)
                        .uv(0, 54).cuboid(-16.2f, -30.0f, -10.4f, 10.2f, 27.6f, 1.2f)
                        .uv(54, 54).cuboid(-14.8f, -28.4f, -10.7f, 7.4f, 25.0f, 0.8f)
                        .uv(27, 54).cuboid(6.0f, -30.0f, -10.4f, 10.2f, 27.6f, 1.2f)
                        .uv(73, 54).cuboid(7.4f, -28.4f, -10.7f, 7.4f, 25.0f, 0.8f)
                        .uv(66, 135).cuboid(-4.2f, -26.5f, -10.4f, 8.4f, 8.4f, 1.0f)
                        .uv(0, 135).cuboid(-13.0f, -42.5f, -4.0f, 8.0f, 4.8f, 8.0f)
                        .uv(33, 135).cuboid(5.0f, -42.5f, -4.0f, 8.0f, 4.8f, 8.0f)
                        .uv(105, 135).cuboid(-2.0f, -33.0f, -10.6f, 4.0f, 3.0f, 1.0f),
                ModelTransform.pivot(0.0f, 24.0f, 0.0f));

        ModelPartData head = root.addChild("head",
                ModelPartBuilder.create()
                        .uv(87, 135).cuboid(-0.9f, -3.2f, -0.8f, 1.8f, 4.2f, 0.9f)
                        .uv(94, 135).cuboid(-1.4f, -1.4f, -1.0f, 2.8f, 2.8f, 1.1f),
                ModelTransform.pivot(0.0f, 1.7f, -10.7f));
        return TexturedModelData.of(data, 128, 128);
    }

    @Override
    public void setAngles(Scp914Entity entity, float limbAngle, float limbDistance, float animationProgress, float headYaw, float headPitch) {
        this.head.roll = animationProgress * 0.03f;
    }

    @Override
    public ModelPart getPart() {
        return this.root;
    }
}
