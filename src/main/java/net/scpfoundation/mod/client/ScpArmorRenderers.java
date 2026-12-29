package net.scpfoundation.mod.client;

import net.fabricmc.fabric.api.client.rendering.v1.ArmorRenderer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.model.ModelData;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.model.ModelPartBuilder;
import net.minecraft.client.model.ModelPartData;
import net.minecraft.client.model.ModelTransform;
import net.minecraft.client.model.TexturedModelData;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ItemConvertible;
import net.minecraft.util.Identifier;
import net.scpfoundation.mod.registry.ModItems;
import java.util.List;

public class ScpArmorRenderers {
    private static final int FULLBRIGHT = 15728880;
    private static Identifier whiteTexture;

    private enum Anchor {
        HEAD, BODY, RIGHTARM, LEFTARM, RIGHTLEG, LEFTLEG
    }

    private record Piece(Anchor anchor, EquipmentSlot slot, ModelPart part, float r, float g, float b, float a, boolean emissive) {}

    public static void register() {
        registerPartRenderer(buildMtfArmorSet(), ModItems.MTF_HELMET, ModItems.MTF_CHESTPLATE, ModItems.MTF_LEGGINGS, ModItems.MTF_BOOTS);
        registerPartRenderer(buildHazmatSuit(), ModItems.HAZMAT_HELMET, ModItems.HAZMAT_CHESTPLATE, ModItems.HAZMAT_LEGGINGS, ModItems.HAZMAT_BOOTS);
        registerPartRenderer(buildNvgGoggles(), ModItems.NVG_GOGGLES);
        registerPartRenderer(buildScp268(), ModItems.SCP_268);
    }

    private static Identifier getWhiteTexture() {
        if (whiteTexture == null) {
            NativeImage image = new NativeImage(4, 4, true);
            image.fillRect(0, 0, 4, 4, 0xFFFFFFFF);
            whiteTexture = MinecraftClient.getInstance().getTextureManager()
                    .registerDynamicTexture("scpmod_armor_white", new NativeImageBackedTexture(image));
        }
        return whiteTexture;
    }

    private static ModelPart createCube(float x, float y, float z, float w, float h, float d, float rx, float ry, float rz) {
        ModelData data = new ModelData();
        ModelPartData root = data.getRoot();
        root.addChild("c",
                ModelPartBuilder.create().uv(0, 0).cuboid(x, y, z, w, h, d),
                ModelTransform.of(0.0f, 0.0f, 0.0f, rx, ry, rz));
        return TexturedModelData.of(data, 4, 4).createModel().getChild("c");
    }

    private static void registerPartRenderer(List<Piece> pieces, ItemConvertible... items) {
        ArmorRenderer.register((matrices, vertexConsumers, stack, entity, slot, light, contextModel) -> {
            VertexConsumer consumer = vertexConsumers.getBuffer(RenderLayer.getEntityTranslucent(getWhiteTexture()));
            for (Piece p : pieces) {
                if (p.slot() != slot) continue;
                copyAnchor(p.anchor(), p.part(), contextModel);
                p.part().render(matrices, consumer, p.emissive() ? FULLBRIGHT : light, OverlayTexture.DEFAULT_UV, p.r(), p.g(), p.b(), p.a());
            }
        }, items);
    }

    private static void copyAnchor(Anchor anchor, ModelPart target, BipedEntityModel<?> model) {
        switch (anchor) {
            case HEAD -> target.copyTransform(model.head);
            case BODY -> target.copyTransform(model.body);
            case RIGHTARM -> target.copyTransform(model.rightArm);
            case LEFTARM -> target.copyTransform(model.leftArm);
            case RIGHTLEG -> target.copyTransform(model.rightLeg);
            case LEFTLEG -> target.copyTransform(model.leftLeg);
        }
    }

    private static List<Piece> buildMtfArmorSet() {
        return List.of(
            new Piece(Anchor.HEAD, EquipmentSlot.HEAD, createCube(-4.50f, -8.60f, -4.50f, 9.00f, 4.80f, 9.00f, 0.000f, 0.000f, 0.000f), 0.180f, 0.204f, 0.239f, 1.00f, false),
            new Piece(Anchor.HEAD, EquipmentSlot.HEAD, createCube(-3.20f, -9.00f, -3.20f, 6.40f, 0.50f, 6.40f, 0.000f, 0.000f, 0.000f), 0.137f, 0.157f, 0.188f, 1.00f, false),
            new Piece(Anchor.HEAD, EquipmentSlot.HEAD, createCube(-4.60f, -5.20f, 2.20f, 9.20f, 3.20f, 2.60f, 0.000f, 0.000f, 0.000f), 0.153f, 0.176f, 0.208f, 1.00f, false),
            new Piece(Anchor.HEAD, EquipmentSlot.HEAD, createCube(4.40f, -6.80f, -1.80f, 0.60f, 1.50f, 3.80f, 0.000f, 0.000f, 0.000f), 0.106f, 0.125f, 0.149f, 1.00f, false),
            new Piece(Anchor.HEAD, EquipmentSlot.HEAD, createCube(-5.00f, -6.80f, -1.80f, 0.60f, 1.50f, 3.80f, 0.000f, 0.000f, 0.000f), 0.106f, 0.125f, 0.149f, 1.00f, false),
            new Piece(Anchor.HEAD, EquipmentSlot.HEAD, createCube(-1.40f, -8.00f, -5.10f, 2.80f, 2.20f, 0.70f, 0.000f, 0.000f, 0.000f), 0.102f, 0.122f, 0.145f, 1.00f, false),
            new Piece(Anchor.HEAD, EquipmentSlot.HEAD, createCube(-0.90f, -9.20f, 1.80f, 1.80f, 0.60f, 2.10f, 0.000f, 0.000f, 0.000f), 0.851f, 0.510f, 0.169f, 1.00f, true),
            new Piece(Anchor.HEAD, EquipmentSlot.HEAD, createCube(-4.20f, -5.40f, -4.85f, 8.40f, 2.20f, 0.45f, 0.000f, 0.000f, 0.000f), 0.059f, 0.094f, 0.129f, 0.86f, false),
            new Piece(Anchor.HEAD, EquipmentSlot.HEAD, createCube(-4.30f, -5.70f, -4.90f, 8.60f, 0.45f, 0.55f, 0.000f, 0.000f, 0.000f), 0.851f, 0.510f, 0.169f, 1.00f, false),
            new Piece(Anchor.HEAD, EquipmentSlot.HEAD, createCube(-5.20f, -4.60f, -1.40f, 0.90f, 2.80f, 2.80f, 0.000f, 0.000f, 0.000f), 0.118f, 0.137f, 0.165f, 1.00f, false),
            new Piece(Anchor.HEAD, EquipmentSlot.HEAD, createCube(4.30f, -4.60f, -1.40f, 0.90f, 2.80f, 2.80f, 0.000f, 0.000f, 0.000f), 0.118f, 0.137f, 0.165f, 1.00f, false),
            new Piece(Anchor.HEAD, EquipmentSlot.HEAD, createCube(0.40f, -2.20f, -4.75f, 3.90f, 0.45f, 0.45f, 0.000f, 0.000f, 0.000f), 0.090f, 0.102f, 0.122f, 1.00f, false),
            new Piece(Anchor.HEAD, EquipmentSlot.HEAD, createCube(-4.15f, -3.20f, -4.20f, 8.30f, 3.30f, 8.40f, 0.000f, 0.000f, 0.000f), 0.102f, 0.114f, 0.133f, 1.00f, false),
            new Piece(Anchor.HEAD, EquipmentSlot.HEAD, createCube(-2.10f, -2.80f, -5.10f, 4.20f, 2.40f, 1.00f, 0.000f, 0.000f, 0.000f), 0.149f, 0.173f, 0.204f, 1.00f, false),
            new Piece(Anchor.BODY, EquipmentSlot.CHEST, createCube(-4.40f, 0.20f, -2.90f, 8.80f, 10.60f, 1.10f, 0.000f, 0.000f, 0.000f), 0.192f, 0.220f, 0.259f, 1.00f, false),
            new Piece(Anchor.BODY, EquipmentSlot.CHEST, createCube(-4.40f, 0.20f, 1.80f, 8.80f, 10.60f, 1.10f, 0.000f, 0.000f, 0.000f), 0.169f, 0.192f, 0.231f, 1.00f, false),
            new Piece(Anchor.BODY, EquipmentSlot.CHEST, createCube(3.80f, 2.00f, -2.20f, 0.85f, 6.40f, 4.40f, 0.000f, 0.000f, 0.000f), 0.133f, 0.153f, 0.184f, 1.00f, false),
            new Piece(Anchor.BODY, EquipmentSlot.CHEST, createCube(-4.65f, 2.00f, -2.20f, 0.85f, 6.40f, 4.40f, 0.000f, 0.000f, 0.000f), 0.133f, 0.153f, 0.184f, 1.00f, false),
            new Piece(Anchor.BODY, EquipmentSlot.CHEST, createCube(-3.60f, -0.90f, -2.70f, 7.20f, 1.20f, 5.40f, 0.000f, 0.000f, 0.000f), 0.122f, 0.141f, 0.169f, 1.00f, false),
            new Piece(Anchor.BODY, EquipmentSlot.CHEST, createCube(-1.60f, 1.60f, -3.15f, 3.20f, 2.00f, 0.30f, 0.000f, 0.000f, 0.000f), 0.851f, 0.510f, 0.169f, 1.00f, false),
            new Piece(Anchor.BODY, EquipmentSlot.CHEST, createCube(-3.70f, 5.40f, -3.60f, 2.10f, 3.60f, 0.90f, 0.000f, 0.000f, 0.000f), 0.137f, 0.157f, 0.188f, 1.00f, false),
            new Piece(Anchor.BODY, EquipmentSlot.CHEST, createCube(-1.10f, 5.40f, -3.60f, 2.20f, 3.60f, 0.90f, 0.000f, 0.000f, 0.000f), 0.137f, 0.157f, 0.188f, 1.00f, false),
            new Piece(Anchor.BODY, EquipmentSlot.CHEST, createCube(1.60f, 5.40f, -3.60f, 2.10f, 3.60f, 0.90f, 0.000f, 0.000f, 0.000f), 0.137f, 0.157f, 0.188f, 1.00f, false),
            new Piece(Anchor.BODY, EquipmentSlot.CHEST, createCube(-3.60f, 1.20f, -3.55f, 1.50f, 3.10f, 0.80f, 0.000f, 0.000f, 0.000f), 0.090f, 0.106f, 0.129f, 1.00f, false),
            new Piece(Anchor.BODY, EquipmentSlot.CHEST, createCube(-3.10f, -3.00f, -3.25f, 0.35f, 4.30f, 0.35f, 0.000f, 0.000f, 0.000f), 0.078f, 0.090f, 0.110f, 1.00f, false),
            new Piece(Anchor.BODY, EquipmentSlot.CHEST, createCube(-3.30f, 1.40f, 2.80f, 6.60f, 7.40f, 2.10f, 0.000f, 0.000f, 0.000f), 0.149f, 0.173f, 0.204f, 1.00f, false),
            new Piece(Anchor.BODY, EquipmentSlot.CHEST, createCube(-3.35f, 3.20f, 4.80f, 6.70f, 0.80f, 0.25f, 0.000f, 0.000f, 0.000f), 0.851f, 0.510f, 0.169f, 1.00f, false),
            new Piece(Anchor.RIGHTARM, EquipmentSlot.CHEST, createCube(-3.60f, -2.40f, -2.60f, 5.00f, 4.40f, 5.20f, 0.000f, 0.000f, 0.000f), 0.200f, 0.227f, 0.267f, 1.00f, false),
            new Piece(Anchor.RIGHTARM, EquipmentSlot.CHEST, createCube(-3.70f, 0.70f, -2.65f, 5.20f, 0.70f, 5.30f, 0.000f, 0.000f, 0.000f), 0.851f, 0.510f, 0.169f, 1.00f, false),
            new Piece(Anchor.RIGHTARM, EquipmentSlot.CHEST, createCube(-3.35f, 3.60f, -2.35f, 4.70f, 4.60f, 4.70f, 0.000f, 0.000f, 0.000f), 0.137f, 0.157f, 0.188f, 1.00f, false),
            new Piece(Anchor.RIGHTARM, EquipmentSlot.CHEST, createCube(-3.25f, 8.20f, -2.25f, 4.50f, 2.10f, 4.50f, 0.000f, 0.000f, 0.000f), 0.090f, 0.102f, 0.122f, 1.00f, false),
            new Piece(Anchor.LEFTARM, EquipmentSlot.CHEST, createCube(-1.40f, -2.40f, -2.60f, 5.00f, 4.40f, 5.20f, 0.000f, 0.000f, 0.000f), 0.200f, 0.227f, 0.267f, 1.00f, false),
            new Piece(Anchor.LEFTARM, EquipmentSlot.CHEST, createCube(-1.50f, 0.70f, -2.65f, 5.20f, 0.70f, 5.30f, 0.000f, 0.000f, 0.000f), 0.851f, 0.510f, 0.169f, 1.00f, false),
            new Piece(Anchor.LEFTARM, EquipmentSlot.CHEST, createCube(-1.35f, 3.60f, -2.35f, 4.70f, 4.60f, 4.70f, 0.000f, 0.000f, 0.000f), 0.137f, 0.157f, 0.188f, 1.00f, false),
            new Piece(Anchor.LEFTARM, EquipmentSlot.CHEST, createCube(-1.25f, 8.20f, -2.25f, 4.50f, 2.10f, 4.50f, 0.000f, 0.000f, 0.000f), 0.090f, 0.102f, 0.122f, 1.00f, false),
            new Piece(Anchor.BODY, EquipmentSlot.LEGS, createCube(-4.50f, 10.60f, -2.70f, 9.00f, 1.70f, 5.40f, 0.000f, 0.000f, 0.000f), 0.094f, 0.110f, 0.133f, 1.00f, false),
            new Piece(Anchor.BODY, EquipmentSlot.LEGS, createCube(-1.30f, 10.70f, -2.95f, 2.60f, 1.50f, 0.35f, 0.000f, 0.000f, 0.000f), 0.690f, 0.722f, 0.769f, 1.00f, false),
            new Piece(Anchor.RIGHTLEG, EquipmentSlot.LEGS, createCube(-2.35f, 0.00f, -2.35f, 4.70f, 6.40f, 4.70f, 0.000f, 0.000f, 0.000f), 0.165f, 0.188f, 0.220f, 1.00f, false),
            new Piece(Anchor.RIGHTLEG, EquipmentSlot.LEGS, createCube(-3.20f, 1.20f, -1.20f, 1.00f, 4.40f, 2.80f, 0.000f, 0.000f, 0.000f), 0.094f, 0.110f, 0.133f, 1.00f, false),
            new Piece(Anchor.RIGHTLEG, EquipmentSlot.LEGS, createCube(-1.70f, 4.60f, -2.95f, 3.40f, 2.70f, 0.90f, 0.000f, 0.000f, 0.000f), 0.110f, 0.125f, 0.149f, 1.00f, false),
            new Piece(Anchor.LEFTLEG, EquipmentSlot.LEGS, createCube(-2.35f, 0.00f, -2.35f, 4.70f, 6.40f, 4.70f, 0.000f, 0.000f, 0.000f), 0.165f, 0.188f, 0.220f, 1.00f, false),
            new Piece(Anchor.LEFTLEG, EquipmentSlot.LEGS, createCube(2.20f, 1.50f, -1.20f, 1.00f, 3.50f, 2.60f, 0.000f, 0.000f, 0.000f), 0.224f, 0.196f, 0.173f, 1.00f, false),
            new Piece(Anchor.LEFTLEG, EquipmentSlot.LEGS, createCube(-1.70f, 4.60f, -2.95f, 3.40f, 2.70f, 0.90f, 0.000f, 0.000f, 0.000f), 0.110f, 0.125f, 0.149f, 1.00f, false),
            new Piece(Anchor.RIGHTLEG, EquipmentSlot.FEET, createCube(-2.45f, 7.40f, -2.45f, 4.90f, 4.80f, 4.90f, 0.000f, 0.000f, 0.000f), 0.110f, 0.125f, 0.149f, 1.00f, false),
            new Piece(Anchor.RIGHTLEG, EquipmentSlot.FEET, createCube(-2.45f, 10.20f, -3.15f, 4.90f, 2.00f, 0.90f, 0.000f, 0.000f, 0.000f), 0.075f, 0.086f, 0.106f, 1.00f, false),
            new Piece(Anchor.LEFTLEG, EquipmentSlot.FEET, createCube(-2.45f, 7.40f, -2.45f, 4.90f, 4.80f, 4.90f, 0.000f, 0.000f, 0.000f), 0.110f, 0.125f, 0.149f, 1.00f, false),
            new Piece(Anchor.LEFTLEG, EquipmentSlot.FEET, createCube(-2.45f, 10.20f, -3.15f, 4.90f, 2.00f, 0.90f, 0.000f, 0.000f, 0.000f), 0.075f, 0.086f, 0.106f, 1.00f, false)
        );
    }

    private static List<Piece> buildHazmatSuit() {
        return List.of(
            new Piece(Anchor.HEAD, EquipmentSlot.HEAD, createCube(-4.60f, -8.70f, -4.60f, 9.20f, 9.10f, 9.20f, 0.000f, 0.000f, 0.000f), 0.839f, 0.643f, 0.149f, 1.00f, false),
            new Piece(Anchor.HEAD, EquipmentSlot.HEAD, createCube(-0.60f, -8.85f, -4.65f, 1.20f, 0.40f, 9.30f, 0.000f, 0.000f, 0.000f), 0.118f, 0.129f, 0.149f, 1.00f, false),
            new Piece(Anchor.HEAD, EquipmentSlot.HEAD, createCube(-4.10f, -6.40f, -5.00f, 8.20f, 4.20f, 0.65f, 0.000f, 0.000f, 0.000f), 0.114f, 0.129f, 0.153f, 1.00f, false),
            new Piece(Anchor.HEAD, EquipmentSlot.HEAD, createCube(-3.45f, -5.85f, -5.15f, 6.90f, 3.10f, 0.40f, 0.000f, 0.000f, 0.000f), 0.224f, 0.361f, 0.420f, 0.72f, false),
            new Piece(Anchor.HEAD, EquipmentSlot.HEAD, createCube(-1.80f, -2.40f, -5.45f, 3.60f, 2.20f, 1.10f, 0.000f, 0.000f, 0.000f), 0.133f, 0.149f, 0.176f, 1.00f, false),
            new Piece(Anchor.HEAD, EquipmentSlot.HEAD, createCube(1.40f, -2.20f, -5.70f, 2.00f, 2.00f, 1.30f, 0.000f, 0.000f, 0.000f), 0.188f, 0.212f, 0.251f, 1.00f, false),
            new Piece(Anchor.HEAD, EquipmentSlot.HEAD, createCube(-3.40f, -2.20f, -5.70f, 2.00f, 2.00f, 1.30f, 0.000f, 0.000f, 0.000f), 0.188f, 0.212f, 0.251f, 1.00f, false),
            new Piece(Anchor.HEAD, EquipmentSlot.HEAD, createCube(-4.30f, -0.40f, -4.30f, 8.60f, 1.00f, 8.60f, 0.000f, 0.000f, 0.000f), 0.106f, 0.118f, 0.141f, 1.00f, false),
            new Piece(Anchor.BODY, EquipmentSlot.CHEST, createCube(-4.50f, 0.00f, -2.60f, 9.00f, 11.40f, 5.20f, 0.000f, 0.000f, 0.000f), 0.863f, 0.667f, 0.165f, 1.00f, false),
            new Piece(Anchor.BODY, EquipmentSlot.CHEST, createCube(-0.55f, 0.00f, -2.85f, 1.10f, 11.40f, 0.35f, 0.000f, 0.000f, 0.000f), 0.110f, 0.125f, 0.149f, 1.00f, false),
            new Piece(Anchor.BODY, EquipmentSlot.CHEST, createCube(1.20f, 2.10f, -2.85f, 2.40f, 1.60f, 0.30f, 0.000f, 0.000f, 0.000f), 0.110f, 0.125f, 0.149f, 1.00f, false),
            new Piece(Anchor.BODY, EquipmentSlot.CHEST, createCube(2.00f, 0.00f, -2.90f, 1.10f, 10.60f, 5.80f, 0.000f, 0.000f, 0.000f), 0.133f, 0.149f, 0.176f, 1.00f, false),
            new Piece(Anchor.BODY, EquipmentSlot.CHEST, createCube(-3.10f, 0.00f, -2.90f, 1.10f, 10.60f, 5.80f, 0.000f, 0.000f, 0.000f), 0.133f, 0.149f, 0.176f, 1.00f, false),
            new Piece(Anchor.BODY, EquipmentSlot.CHEST, createCube(-3.50f, 1.20f, 2.50f, 7.00f, 8.60f, 1.00f, 0.000f, 0.000f, 0.000f), 0.133f, 0.149f, 0.176f, 1.00f, false),
            new Piece(Anchor.BODY, EquipmentSlot.CHEST, createCube(0.40f, 1.80f, 3.10f, 2.60f, 7.60f, 2.60f, 0.000f, 0.000f, 0.000f), 0.812f, 0.839f, 0.875f, 1.00f, false),
            new Piece(Anchor.BODY, EquipmentSlot.CHEST, createCube(-3.00f, 1.80f, 3.10f, 2.60f, 7.60f, 2.60f, 0.000f, 0.000f, 0.000f), 0.812f, 0.839f, 0.875f, 1.00f, false),
            new Piece(Anchor.BODY, EquipmentSlot.CHEST, createCube(-3.10f, 4.90f, 3.05f, 6.20f, 1.00f, 2.80f, 0.000f, 0.000f, 0.000f), 0.851f, 0.510f, 0.169f, 1.00f, false),
            new Piece(Anchor.RIGHTARM, EquipmentSlot.CHEST, createCube(-3.35f, -2.20f, -2.35f, 4.70f, 9.20f, 4.70f, 0.000f, 0.000f, 0.000f), 0.863f, 0.667f, 0.165f, 1.00f, false),
            new Piece(Anchor.RIGHTARM, EquipmentSlot.CHEST, createCube(-3.45f, 6.80f, -2.45f, 4.90f, 1.00f, 4.90f, 0.000f, 0.000f, 0.000f), 0.106f, 0.118f, 0.141f, 1.00f, false),
            new Piece(Anchor.RIGHTARM, EquipmentSlot.CHEST, createCube(-3.35f, 7.70f, -2.35f, 4.70f, 2.70f, 4.70f, 0.000f, 0.000f, 0.000f), 0.114f, 0.129f, 0.153f, 1.00f, false),
            new Piece(Anchor.LEFTARM, EquipmentSlot.CHEST, createCube(-1.35f, -2.20f, -2.35f, 4.70f, 9.20f, 4.70f, 0.000f, 0.000f, 0.000f), 0.863f, 0.667f, 0.165f, 1.00f, false),
            new Piece(Anchor.LEFTARM, EquipmentSlot.CHEST, createCube(-1.45f, 6.80f, -2.45f, 4.90f, 1.00f, 4.90f, 0.000f, 0.000f, 0.000f), 0.106f, 0.118f, 0.141f, 1.00f, false),
            new Piece(Anchor.LEFTARM, EquipmentSlot.CHEST, createCube(-1.35f, 7.70f, -2.35f, 4.70f, 2.70f, 4.70f, 0.000f, 0.000f, 0.000f), 0.114f, 0.129f, 0.153f, 1.00f, false),
            new Piece(Anchor.BODY, EquipmentSlot.LEGS, createCube(-4.65f, 10.60f, -2.75f, 9.30f, 1.50f, 5.50f, 0.000f, 0.000f, 0.000f), 0.106f, 0.118f, 0.141f, 1.00f, false),
            new Piece(Anchor.RIGHTLEG, EquipmentSlot.LEGS, createCube(-2.35f, 0.00f, -2.35f, 4.70f, 7.80f, 4.70f, 0.000f, 0.000f, 0.000f), 0.839f, 0.643f, 0.149f, 1.00f, false),
            new Piece(Anchor.RIGHTLEG, EquipmentSlot.LEGS, createCube(-2.40f, 4.60f, -2.40f, 4.80f, 0.90f, 4.80f, 0.000f, 0.000f, 0.000f), 0.118f, 0.129f, 0.149f, 1.00f, false),
            new Piece(Anchor.LEFTLEG, EquipmentSlot.LEGS, createCube(-2.35f, 0.00f, -2.35f, 4.70f, 7.80f, 4.70f, 0.000f, 0.000f, 0.000f), 0.839f, 0.643f, 0.149f, 1.00f, false),
            new Piece(Anchor.LEFTLEG, EquipmentSlot.LEGS, createCube(-2.40f, 4.60f, -2.40f, 4.80f, 0.90f, 4.80f, 0.000f, 0.000f, 0.000f), 0.118f, 0.129f, 0.149f, 1.00f, false),
            new Piece(Anchor.RIGHTLEG, EquipmentSlot.FEET, createCube(-2.55f, 7.80f, -2.65f, 5.10f, 4.40f, 5.30f, 0.000f, 0.000f, 0.000f), 0.102f, 0.118f, 0.137f, 1.00f, false),
            new Piece(Anchor.LEFTLEG, EquipmentSlot.FEET, createCube(-2.55f, 7.80f, -2.65f, 5.10f, 4.40f, 5.30f, 0.000f, 0.000f, 0.000f), 0.102f, 0.118f, 0.137f, 1.00f, false)
        );
    }

    private static List<Piece> buildNvgGoggles() {
        return List.of(
            new Piece(Anchor.HEAD, EquipmentSlot.HEAD, createCube(-4.40f, -5.80f, -4.40f, 8.80f, 1.60f, 8.80f, 0.000f, 0.000f, 0.000f), 0.133f, 0.153f, 0.188f, 1.00f, false),
            new Piece(Anchor.HEAD, EquipmentSlot.HEAD, createCube(-1.10f, -8.35f, -4.20f, 2.20f, 2.70f, 8.40f, 0.000f, 0.000f, 0.000f), 0.106f, 0.122f, 0.149f, 1.00f, false),
            new Piece(Anchor.HEAD, EquipmentSlot.HEAD, createCube(-2.30f, -6.20f, 4.20f, 4.60f, 2.50f, 1.30f, 0.000f, 0.000f, 0.000f), 0.114f, 0.133f, 0.161f, 1.00f, false),
            new Piece(Anchor.HEAD, EquipmentSlot.HEAD, createCube(1.10f, -5.50f, 5.45f, 0.60f, 0.60f, 0.25f, 0.000f, 0.000f, 0.000f), 0.282f, 0.780f, 0.557f, 1.00f, true),
            new Piece(Anchor.HEAD, EquipmentSlot.HEAD, createCube(-1.20f, -6.40f, -5.50f, 2.40f, 1.70f, 1.30f, 0.000f, 0.000f, 0.000f), 0.090f, 0.106f, 0.129f, 1.00f, false),
            new Piece(Anchor.HEAD, EquipmentSlot.HEAD, createCube(-4.00f, -5.00f, -5.60f, 8.00f, 1.10f, 1.00f, 0.000f, 0.000f, 0.000f), 0.149f, 0.173f, 0.208f, 1.00f, false),
            new Piece(Anchor.HEAD, EquipmentSlot.HEAD, createCube(-4.15f, -5.20f, -7.10f, 1.70f, 1.70f, 1.90f, 0.000f, 0.000f, 0.000f), 0.106f, 0.125f, 0.153f, 1.00f, false),
            new Piece(Anchor.HEAD, EquipmentSlot.HEAD, createCube(-2.10f, -5.20f, -7.35f, 1.80f, 1.80f, 2.10f, 0.000f, 0.000f, 0.000f), 0.106f, 0.125f, 0.153f, 1.00f, false),
            new Piece(Anchor.HEAD, EquipmentSlot.HEAD, createCube(0.30f, -5.20f, -7.35f, 1.80f, 1.80f, 2.10f, 0.000f, 0.000f, 0.000f), 0.106f, 0.125f, 0.153f, 1.00f, false),
            new Piece(Anchor.HEAD, EquipmentSlot.HEAD, createCube(2.45f, -5.20f, -7.10f, 1.70f, 1.70f, 1.90f, 0.000f, 0.000f, 0.000f), 0.106f, 0.125f, 0.153f, 1.00f, false),
            new Piece(Anchor.HEAD, EquipmentSlot.HEAD, createCube(-3.90f, -4.95f, -7.25f, 1.20f, 1.20f, 0.30f, 0.000f, 0.000f, 0.000f), 0.282f, 0.898f, 0.608f, 1.00f, true),
            new Piece(Anchor.HEAD, EquipmentSlot.HEAD, createCube(-1.80f, -4.90f, -7.50f, 1.20f, 1.20f, 0.30f, 0.000f, 0.000f, 0.000f), 0.282f, 0.898f, 0.608f, 1.00f, true),
            new Piece(Anchor.HEAD, EquipmentSlot.HEAD, createCube(0.60f, -4.90f, -7.50f, 1.20f, 1.20f, 0.30f, 0.000f, 0.000f, 0.000f), 0.282f, 0.898f, 0.608f, 1.00f, true),
            new Piece(Anchor.HEAD, EquipmentSlot.HEAD, createCube(2.70f, -4.95f, -7.25f, 1.20f, 1.20f, 0.30f, 0.000f, 0.000f, 0.000f), 0.282f, 0.898f, 0.608f, 1.00f, true)
        );
    }

    private static List<Piece> buildScp268() {
        return List.of(
            new Piece(Anchor.HEAD, EquipmentSlot.HEAD, createCube(-4.45f, -7.50f, -4.45f, 8.90f, 1.50f, 8.90f, 0.000f, 0.000f, 0.000f), 0.294f, 0.227f, 0.173f, 1.00f, false),
            new Piece(Anchor.HEAD, EquipmentSlot.HEAD, createCube(-4.85f, -9.10f, -4.65f, 9.70f, 2.00f, 9.60f, 0.000f, 0.000f, 0.000f), 0.431f, 0.337f, 0.255f, 1.00f, false),
            new Piece(Anchor.HEAD, EquipmentSlot.HEAD, createCube(-4.10f, -9.95f, -4.00f, 8.20f, 1.00f, 8.40f, 0.000f, 0.000f, 0.000f), 0.490f, 0.388f, 0.298f, 1.00f, false),
            new Piece(Anchor.HEAD, EquipmentSlot.HEAD, createCube(-0.70f, -10.35f, -0.60f, 1.40f, 0.50f, 1.40f, 0.000f, 0.000f, 0.000f), 0.243f, 0.184f, 0.137f, 1.00f, false),
            new Piece(Anchor.HEAD, EquipmentSlot.HEAD, createCube(-0.35f, -9.90f, -4.72f, 0.70f, 2.50f, 9.45f, 0.000f, 0.000f, 0.000f), 0.345f, 0.267f, 0.200f, 1.00f, false),
            new Piece(Anchor.HEAD, EquipmentSlot.HEAD, createCube(-4.92f, -9.30f, -0.35f, 9.84f, 1.30f, 0.70f, 0.000f, 0.000f, 0.000f), 0.345f, 0.267f, 0.200f, 1.00f, false),
            new Piece(Anchor.HEAD, EquipmentSlot.HEAD, createCube(-3.70f, -6.95f, -7.15f, 7.40f, 0.75f, 3.10f, 0.140f, 0.000f, 0.000f), 0.310f, 0.239f, 0.180f, 1.00f, false),
            new Piece(Anchor.HEAD, EquipmentSlot.HEAD, createCube(-3.20f, -6.70f, -7.65f, 6.40f, 0.55f, 0.70f, 0.180f, 0.000f, 0.000f), 0.247f, 0.188f, 0.141f, 1.00f, false),
            new Piece(Anchor.HEAD, EquipmentSlot.HEAD, createCube(1.80f, -8.60f, -3.80f, 1.90f, 1.30f, 0.35f, 0.000f, 0.000f, 0.000f), 0.541f, 0.439f, 0.345f, 1.00f, false)
        );
    }
}
