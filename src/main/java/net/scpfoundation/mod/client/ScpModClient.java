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
import net.scpfoundation.mod.client.model.Scp079Model;
import net.scpfoundation.mod.client.model.Scp939Model;
import net.scpfoundation.mod.client.model.Scp3008_2Model;
import net.scpfoundation.mod.client.model.Scp035Model;
import net.scpfoundation.mod.client.model.Scp087Model;
import net.scpfoundation.mod.client.model.Scp1471Model;
import net.scpfoundation.mod.client.model.Scp058Model;
import net.scpfoundation.mod.client.model.Scp610Model;
import net.scpfoundation.mod.client.model.Scp1048Model;
import net.scpfoundation.mod.client.model.Scp082Model;
import net.scpfoundation.mod.client.model.Scp457Model;
import net.scpfoundation.mod.client.model.Scp3199Model;
import net.scpfoundation.mod.client.model.Scp066Model;
import net.scpfoundation.mod.client.model.Scp2521Model;
import net.scpfoundation.mod.client.model.Scp131Model;

public class ScpModClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.CONTAINMENT_GLASS, RenderLayer.getTranslucent());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.GRATE_FLOOR, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.LIGHT_CONTAINMENT_DOOR, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.HEAVY_CONTAINMENT_DOOR, RenderLayer.getCutout());
        ScpHandbookClient.register();
        ScpArmorRenderers.register();

        EntityModelLayerRegistry.registerModelLayer(ModEntityRenderers.SCP_173_LAYER, Scp173Model::getTexturedModelData);
        EntityModelLayerRegistry.registerModelLayer(ModEntityRenderers.SCP_096_LAYER, Scp096Model::getTexturedModelData);
        EntityModelLayerRegistry.registerModelLayer(ModEntityRenderers.SCP_049_LAYER, Scp049Model::getTexturedModelData);
        EntityModelLayerRegistry.registerModelLayer(ModEntityRenderers.SCP_106_LAYER, Scp106Model::getTexturedModelData);
        EntityModelLayerRegistry.registerModelLayer(ModEntityRenderers.SCP_682_LAYER, Scp682Model::getTexturedModelData);
        EntityModelLayerRegistry.registerModelLayer(ModEntityRenderers.SCP_999_LAYER, Scp999Model::getTexturedModelData);
        EntityModelLayerRegistry.registerModelLayer(ModEntityRenderers.SCP_079_LAYER, Scp079Model::getTexturedModelData);
        EntityModelLayerRegistry.registerModelLayer(ModEntityRenderers.SCP_939_LAYER, Scp939Model::getTexturedModelData);
        EntityModelLayerRegistry.registerModelLayer(ModEntityRenderers.SCP_3008_2_LAYER, Scp3008_2Model::getTexturedModelData);
        EntityModelLayerRegistry.registerModelLayer(ModEntityRenderers.SCP_035_LAYER, Scp035Model::getTexturedModelData);
        EntityModelLayerRegistry.registerModelLayer(ModEntityRenderers.SCP_087_LAYER, Scp087Model::getTexturedModelData);
        EntityModelLayerRegistry.registerModelLayer(ModEntityRenderers.SCP_1471_LAYER, Scp1471Model::getTexturedModelData);
        EntityModelLayerRegistry.registerModelLayer(ModEntityRenderers.SCP_058_LAYER, Scp058Model::getTexturedModelData);
        EntityModelLayerRegistry.registerModelLayer(ModEntityRenderers.SCP_610_LAYER, Scp610Model::getTexturedModelData);
        EntityModelLayerRegistry.registerModelLayer(ModEntityRenderers.SCP_1048_LAYER, Scp1048Model::getTexturedModelData);
        EntityModelLayerRegistry.registerModelLayer(ModEntityRenderers.SCP_082_LAYER, Scp082Model::getTexturedModelData);
        EntityModelLayerRegistry.registerModelLayer(ModEntityRenderers.SCP_457_LAYER, Scp457Model::getTexturedModelData);
        EntityModelLayerRegistry.registerModelLayer(ModEntityRenderers.SCP_3199_LAYER, Scp3199Model::getTexturedModelData);
        EntityModelLayerRegistry.registerModelLayer(ModEntityRenderers.SCP_066_LAYER, Scp066Model::getTexturedModelData);
        EntityModelLayerRegistry.registerModelLayer(ModEntityRenderers.SCP_2521_LAYER, Scp2521Model::getTexturedModelData);
        EntityModelLayerRegistry.registerModelLayer(ModEntityRenderers.SCP_131_LAYER, Scp131Model::getTexturedModelData);
        EntityRendererRegistry.register(ModEntities.SCP_173, ctx -> new ScpEntityRenderer<>(ctx, new Scp173Model(ctx.getPart(ModEntityRenderers.SCP_173_LAYER)), ScpMod.id("textures/entity/scp_173.png"), 0.52f, false, 0.890f));
        EntityRendererRegistry.register(ModEntities.SCP_096, ctx -> new ScpEntityRenderer<>(ctx, new Scp096Model(ctx.getPart(ModEntityRenderers.SCP_096_LAYER)), ScpMod.id("textures/entity/scp_096.png"), 0.48f, false, 1.020f));
        EntityRendererRegistry.register(ModEntities.SCP_049, ctx -> new ScpEntityRenderer<>(ctx, new Scp049Model(ctx.getPart(ModEntityRenderers.SCP_049_LAYER)), ScpMod.id("textures/entity/scp_049.png"), 0.50f, false, 0.960f));
        EntityRendererRegistry.register(ModEntities.SCP_106, ctx -> new ScpEntityRenderer<>(ctx, new Scp106Model(ctx.getPart(ModEntityRenderers.SCP_106_LAYER)), ScpMod.id("textures/entity/scp_106.png"), 0.56f, false, 0.890f));
        EntityRendererRegistry.register(ModEntities.SCP_682, ctx -> new ScpEntityRenderer<>(ctx, new Scp682Model(ctx.getPart(ModEntityRenderers.SCP_682_LAYER)), ScpMod.id("textures/entity/scp_682.png"), 2.41f, false, 1.557f));
        EntityRendererRegistry.register(ModEntities.SCP_999, ctx -> new ScpEntityRenderer<>(ctx, new Scp999Model(ctx.getPart(ModEntityRenderers.SCP_999_LAYER)), ScpMod.id("textures/entity/scp_999.png"), 1.00f, true, 1.020f));
        EntityRendererRegistry.register(ModEntities.SCP_079, ctx -> new ScpEntityRenderer<>(ctx, new Scp079Model(ctx.getPart(ModEntityRenderers.SCP_079_LAYER)), ScpMod.id("textures/entity/scp_079.png"), 0.28f, false, 0.360f));
        EntityRendererRegistry.register(ModEntities.SCP_939, ctx -> new ScpEntityRenderer<>(ctx, new Scp939Model(ctx.getPart(ModEntityRenderers.SCP_939_LAYER)), ScpMod.id("textures/entity/scp_939.png"), 1.00f, false, 1.000f));
        EntityRendererRegistry.register(ModEntities.SCP_3008_2, ctx -> new ScpEntityRenderer<>(ctx, new Scp3008_2Model(ctx.getPart(ModEntityRenderers.SCP_3008_2_LAYER)), ScpMod.id("textures/entity/scp_3008_2.png"), 0.54f, false, 0.910f));
        EntityRendererRegistry.register(ModEntities.SCP_035, ctx -> new ScpEntityRenderer<>(ctx, new Scp035Model(ctx.getPart(ModEntityRenderers.SCP_035_LAYER)), ScpMod.id("textures/entity/scp_035.png"), 0.50f, false, 0.910f));
        EntityRendererRegistry.register(ModEntities.SCP_087, ctx -> new ScpEntityRenderer<>(ctx, new Scp087Model(ctx.getPart(ModEntityRenderers.SCP_087_LAYER)), ScpMod.id("textures/entity/scp_087.png"), 0.25f, true, 1.000f));
        EntityRendererRegistry.register(ModEntities.SCP_1471, ctx -> new ScpEntityRenderer<>(ctx, new Scp1471Model(ctx.getPart(ModEntityRenderers.SCP_1471_LAYER)), ScpMod.id("textures/entity/scp_1471.png"), 0.50f, false, 0.920f));
        EntityRendererRegistry.register(ModEntities.SCP_058, ctx -> new ScpEntityRenderer<>(ctx, new Scp058Model(ctx.getPart(ModEntityRenderers.SCP_058_LAYER)), ScpMod.id("textures/entity/scp_058.png"), 0.95f, false, 1.000f));
        EntityRendererRegistry.register(ModEntities.SCP_610, ctx -> new ScpEntityRenderer<>(ctx, new Scp610Model(ctx.getPart(ModEntityRenderers.SCP_610_LAYER)), ScpMod.id("textures/entity/scp_610.png"), 0.60f, false, 0.945f));
        EntityRendererRegistry.register(ModEntities.SCP_1048, ctx -> new ScpEntityRenderer<>(ctx, new Scp1048Model(ctx.getPart(ModEntityRenderers.SCP_1048_LAYER)), ScpMod.id("textures/entity/scp_1048.png"), 0.20f, false, 0.330f));
        EntityRendererRegistry.register(ModEntities.SCP_082, ctx -> new ScpEntityRenderer<>(ctx, new Scp082Model(ctx.getPart(ModEntityRenderers.SCP_082_LAYER)), ScpMod.id("textures/entity/scp_082.png"), 0.68f, false, 0.820f));
        EntityRendererRegistry.register(ModEntities.SCP_457, ctx -> new ScpEntityRenderer<>(ctx, new Scp457Model(ctx.getPart(ModEntityRenderers.SCP_457_LAYER)), ScpMod.id("textures/entity/scp_457.png"), 0.48f, false, 0.810f));
        EntityRendererRegistry.register(ModEntities.SCP_3199, ctx -> new ScpEntityRenderer<>(ctx, new Scp3199Model(ctx.getPart(ModEntityRenderers.SCP_3199_LAYER)), ScpMod.id("textures/entity/scp_3199.png"), 0.72f, false, 1.390f));
        EntityRendererRegistry.register(ModEntities.SCP_066, ctx -> new ScpEntityRenderer<>(ctx, new Scp066Model(ctx.getPart(ModEntityRenderers.SCP_066_LAYER)), ScpMod.id("textures/entity/scp_066.png"), 0.24f, false, 0.350f));
        EntityRendererRegistry.register(ModEntities.SCP_2521, ctx -> new ScpEntityRenderer<>(ctx, new Scp2521Model(ctx.getPart(ModEntityRenderers.SCP_2521_LAYER)), ScpMod.id("textures/entity/scp_2521.png"), 0.50f, false, 0.860f));
        EntityRendererRegistry.register(ModEntities.SCP_131, ctx -> new ScpEntityRenderer<>(ctx, new Scp131Model(ctx.getPart(ModEntityRenderers.SCP_131_LAYER)), ScpMod.id("textures/entity/scp_131.png"), 0.20f, false, 0.420f));
    }
}
