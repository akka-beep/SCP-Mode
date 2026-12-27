package net.scpfoundation.mod.client.model;

import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.model.SinglePartEntityModel;
import net.minecraft.util.math.MathHelper;
import net.scpfoundation.mod.entity.Scp999Entity;

public class Scp999Model extends SinglePartEntityModel<Scp999Entity> {
    private final ModelPart root;
    private final ModelPart body;
    private final ModelPart pseudopod_fl;
    private final ModelPart pseudopod_fr;
    private final ModelPart pseudopod_bl;
    private final ModelPart pseudopod_br;

    public Scp999Model(ModelPart root) {
        this.root = root;
        this.body = root.getChild("body");
        this.pseudopod_fl = root.getChild("pseudopod_fl");
        this.pseudopod_fr = root.getChild("pseudopod_fr");
        this.pseudopod_bl = root.getChild("pseudopod_bl");
        this.pseudopod_br = root.getChild("pseudopod_br");
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData data = new ModelData();
        ModelPartData root = data.getRoot();
        ModelPartData body = root.addChild("body",
                ModelPartBuilder.create()
                        .uv(0, 0).cuboid(-10.0f, -4.0f, -10.0f, 20.0f, 4.0f, 20.0f)
                        .uv(0, 25).cuboid(-8.5f, -9.5f, -8.5f, 17.0f, 6.0f, 17.0f)
                        .uv(69, 25).cuboid(-6.0f, -13.5f, -6.0f, 12.0f, 4.5f, 12.0f)
                        .uv(37, 49).cuboid(-3.5f, -15.5f, -3.5f, 7.0f, 2.2f, 7.0f)
                        .uv(0, 49).cuboid(-4.5f, -8.5f, -4.5f, 9.0f, 6.5f, 9.0f)
                        .uv(68, 66).cuboid(-6.0f, -10.0f, -3.0f, 2.0f, 2.0f, 2.0f)
                        .uv(55, 66).cuboid(3.5f, -7.0f, -5.0f, 2.2f, 2.2f, 2.2f)
                        .uv(77, 66).cuboid(2.0f, -11.5f, 2.5f, 1.6f, 1.6f, 1.6f),
                ModelTransform.pivot(0.0f, 24.0f, 0.0f));

        ModelPartData pseudopod_fl = root.addChild("pseudopod_fl",
                ModelPartBuilder.create()
                        .uv(66, 49).cuboid(0.0f, -1.5f, -2.2f, 4.5f, 3.2f, 4.4f)
                        .uv(108, 49).cuboid(3.8f, -0.8f, -1.6f, 3.6f, 2.4f, 3.2f),
                ModelTransform.of(8.5f, 22.0f, -7.5f, 0.000f, 0.550f, 0.000f));

        ModelPartData pseudopod_fr = root.addChild("pseudopod_fr",
                ModelPartBuilder.create()
                        .uv(87, 49).cuboid(-4.5f, -1.5f, -2.2f, 4.5f, 3.2f, 4.4f)
                        .uv(0, 66).cuboid(-7.4f, -0.8f, -1.6f, 3.6f, 2.4f, 3.2f),
                ModelTransform.of(-8.5f, 22.0f, -7.5f, 0.000f, -0.550f, 0.000f));

        ModelPartData pseudopod_bl = root.addChild("pseudopod_bl",
                ModelPartBuilder.create()
                        .uv(17, 66).cuboid(0.0f, -1.2f, -2.0f, 4.8f, 2.8f, 4.0f),
                ModelTransform.of(8.5f, 22.0f, 6.5f, 0.000f, -0.400f, 0.000f));

        ModelPartData pseudopod_br = root.addChild("pseudopod_br",
                ModelPartBuilder.create()
                        .uv(36, 66).cuboid(-4.8f, -1.2f, -2.0f, 4.8f, 2.8f, 4.0f),
                ModelTransform.of(-8.5f, 22.0f, 6.5f, 0.000f, 0.400f, 0.000f));
        return TexturedModelData.of(data, 128, 128);
    }

    @Override
    public void setAngles(Scp999Entity entity, float limbAngle, float limbDistance, float animationProgress, float headYaw, float headPitch) {
        float bounce = MathHelper.sin(animationProgress * 0.16f);
        this.body.yScale = 1.0f + bounce * 0.1f;
        this.body.xScale = 1.0f - bounce * 0.06f;
        this.body.zScale = 1.0f - bounce * 0.06f;
        this.pseudopod_fl.yaw = 0.55f + bounce * 0.18f;
        this.pseudopod_fr.yaw = -0.55f - bounce * 0.18f;
        this.pseudopod_bl.yaw = -0.4f - bounce * 0.14f;
        this.pseudopod_br.yaw = 0.4f + bounce * 0.14f;
    }

    @Override
    public ModelPart getPart() {
        return this.root;
    }
}
