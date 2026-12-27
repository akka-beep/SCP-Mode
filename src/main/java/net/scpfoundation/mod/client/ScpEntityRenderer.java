package net.scpfoundation.mod.client;

import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.util.Identifier;

public class ScpEntityRenderer<T extends MobEntity, M extends EntityModel<T>> extends MobEntityRenderer<T, M> {
    private final Identifier texture;

    public ScpEntityRenderer(EntityRendererFactory.Context context, M entityModel, Identifier texture) {
        super(context, entityModel, 0.55f);
        this.texture = texture;
    }

    @Override
    public Identifier getTexture(T entity) {
        return this.texture;
    }
}
