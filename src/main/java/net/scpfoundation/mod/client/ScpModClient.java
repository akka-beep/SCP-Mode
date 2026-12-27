package net.scpfoundation.mod.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.render.RenderLayer;
import net.scpfoundation.mod.ScpMod;
import net.scpfoundation.mod.registry.ModBlocks;
import net.scpfoundation.mod.registry.ModEntities;
import net.scpfoundation.mod.client.model.Scp173Model;
import net.scpfoundation.mod.client.model.Scp096Model;
import net.scpfoundation.mod.client.model.Scp049Model;
import net.scpfoundation.mod.client.model.Scp106Model;
import net.scpfoundation.mod.client.model.Scp682Model;
import net.scpfoundation.mod.client.model.Scp999Model;

public class ScpModClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.CONTAINMENT_GLASS, RenderLayer.getTranslucent());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.GRATE_FLOOR, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.LIGHT_CONTAINMENT_DOOR, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.HEAVY_CONTAINMENT_DOOR, RenderLayer.getCutout());

        EntityModelLayerRegistry.registerModelLayer(ModEntityRenderers.SCP_173_LAYER, Scp173Model::getTexturedModelData);
        EntityModelLayerRegistry.registerModelLayer(ModEntityRenderers.SCP_096_LAYER, Scp096Model::getTexturedModelData);
        EntityModelLayerRegistry.registerModelLayer(ModEntityRenderers.SCP_049_LAYER, Scp049Model::getTexturedModelData);
        EntityModelLayerRegistry.registerModelLayer(ModEntityRenderers.SCP_106_LAYER, Scp106Model::getTexturedModelData);
        EntityModelLayerRegistry.registerModelLayer(ModEntityRenderers.SCP_682_LAYER, Scp682Model::getTexturedModelData);
        EntityModelLayerRegistry.registerModelLayer(ModEntityRenderers.SCP_999_LAYER, Scp999Model::getTexturedModelData);
        EntityRendererRegistry.register(ModEntities.SCP_173, ctx -> new ScpEntityRenderer<>(ctx, new Scp173Model(ctx.getPart(ModEntityRenderers.SCP_173_LAYER)), ScpMod.id("textures/entity/scp_173.png"), 0.55f, false));
        EntityRendererRegistry.register(ModEntities.SCP_096, ctx -> new ScpEntityRenderer<>(ctx, new Scp096Model(ctx.getPart(ModEntityRenderers.SCP_096_LAYER)), ScpMod.id("textures/entity/scp_096.png"), 0.48f, false));
        EntityRendererRegistry.register(ModEntities.SCP_049, ctx -> new ScpEntityRenderer<>(ctx, new Scp049Model(ctx.getPart(ModEntityRenderers.SCP_049_LAYER)), ScpMod.id("textures/entity/scp_049.png"), 0.52f, false));
        EntityRendererRegistry.register(ModEntities.SCP_106, ctx -> new ScpEntityRenderer<>(ctx, new Scp106Model(ctx.getPart(ModEntityRenderers.SCP_106_LAYER)), ScpMod.id("textures/entity/scp_106.png"), 0.60f, false));
        EntityRendererRegistry.register(ModEntities.SCP_682, ctx -> new ScpEntityRenderer<>(ctx, new Scp682Model(ctx.getPart(ModEntityRenderers.SCP_682_LAYER)), ScpMod.id("textures/entity/scp_682.png"), 1.45f, false));
        EntityRendererRegistry.register(ModEntities.SCP_999, ctx -> new ScpEntityRenderer<>(ctx, new Scp999Model(ctx.getPart(ModEntityRenderers.SCP_999_LAYER)), ScpMod.id("textures/entity/scp_999.png"), 0.95f, true));
    }
}
