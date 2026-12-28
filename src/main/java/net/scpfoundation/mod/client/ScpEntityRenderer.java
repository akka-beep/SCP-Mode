package net.scpfoundation.mod.client;

import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.Nullable;

public class ScpEntityRenderer<T extends MobEntity, M extends EntityModel<T>> extends MobEntityRenderer<T, M> {
    private final Identifier texture;
    private final boolean translucent;
    private final float modelScale;

    public ScpEntityRenderer(EntityRendererFactory.Context context, M entityModel, Identifier texture, float shadowRadius, boolean translucent, float modelScale) {
        super(context, entityModel, shadowRadius);
        this.texture = texture;
        this.translucent = translucent;
        this.modelScale = modelScale;
    }

    @Override
    protected void scale(T entity, MatrixStack matrices, float amount) {
        if (Math.abs(this.modelScale - 1.0f) > 0.001f) {
            matrices.scale(this.modelScale, this.modelScale, this.modelScale);
        }
        super.scale(entity, matrices, amount);
    }

    @Override
    public Identifier getTexture(T entity) {
        return this.texture;
    }

    @Nullable
    @Override
    protected RenderLayer getRenderLayer(T entity, boolean showBody, boolean translucent, boolean showOutline) {
        if (this.translucent && showBody) {
            return RenderLayer.getEntityTranslucent(this.getTexture(entity));
        }
        return super.getRenderLayer(entity, showBody, translucent, showOutline);
    }
}
