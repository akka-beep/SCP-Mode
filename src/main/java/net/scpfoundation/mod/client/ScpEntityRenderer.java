package net.scpfoundation.mod.client;

import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.Nullable;

public class ScpEntityRenderer<T extends MobEntity, M extends EntityModel<T>> extends MobEntityRenderer<T, M> {
    private final Identifier texture;
    private final boolean translucent;

    public ScpEntityRenderer(EntityRendererFactory.Context context, M entityModel, Identifier texture, float shadowRadius, boolean translucent) {
        super(context, entityModel, shadowRadius);
        this.texture = texture;
        this.translucent = translucent;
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
