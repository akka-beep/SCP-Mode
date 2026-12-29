package net.scpfoundation.mod.registry;

import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.Item;
import net.minecraft.item.SpawnEggItem;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.scpfoundation.mod.ScpMod;
import net.scpfoundation.mod.item.*;

public class ModItems {
    public static final Item KEYCARD_L1 = register("keycard_l1", new KeycardItem(new FabricItemSettings().maxCount(1), 1));
    public static final Item KEYCARD_L2 = register("keycard_l2", new KeycardItem(new FabricItemSettings().maxCount(1), 2));
    public static final Item KEYCARD_L3 = register("keycard_l3", new KeycardItem(new FabricItemSettings().maxCount(1), 3));
    public static final Item KEYCARD_L4 = register("keycard_l4", new KeycardItem(new FabricItemSettings().maxCount(1), 4));
    public static final Item KEYCARD_L5 = register("keycard_l5", new KeycardItem(new FabricItemSettings().maxCount(1), 5));
    public static final Item KEYCARD_OMNI = register("keycard_omni", new KeycardItem(new FabricItemSettings().maxCount(1), 6));

    public static final Item SCP_HANDBOOK = register("scp_handbook", new ScpHandbookItem(new FabricItemSettings().maxCount(1)));
    public static final Item CONTAINMENT_BATON = register("containment_baton", new ContainmentBatonItem(new FabricItemSettings().maxDamage(420)));
    public static final Item SCP_500 = register("scp_500", new Scp500Item(new FabricItemSettings().maxCount(16)));
    public static final Item SCP_714 = register("scp_714", new Scp714Item(new FabricItemSettings().maxCount(1)));
    public static final Item SCP_268 = register("scp_268", new ModArmorItem(ModArmorMaterials.SCP_268, ArmorItem.Type.HELMET, new FabricItemSettings()));
    public static final Item NVG_GOGGLES = register("nvg_goggles", new ModArmorItem(ModArmorMaterials.NVG, ArmorItem.Type.HELMET, new FabricItemSettings()));
    public static final Item SNAV_TRACKER = register("snav_tracker", new SnavTrackerItem(new FabricItemSettings().maxDamage(160)));
    public static final Item MTF_HELMET = register("mtf_helmet", new ArmorItem(ModArmorMaterials.MTF, ArmorItem.Type.HELMET, new FabricItemSettings()));
    public static final Item MTF_CHESTPLATE = register("mtf_chestplate", new ArmorItem(ModArmorMaterials.MTF, ArmorItem.Type.CHESTPLATE, new FabricItemSettings()));
    public static final Item MTF_LEGGINGS = register("mtf_leggings", new ArmorItem(ModArmorMaterials.MTF, ArmorItem.Type.LEGGINGS, new FabricItemSettings()));
    public static final Item MTF_BOOTS = register("mtf_boots", new ArmorItem(ModArmorMaterials.MTF, ArmorItem.Type.BOOTS, new FabricItemSettings()));
    public static final Item HAZMAT_HELMET = register("hazmat_helmet", new ModArmorItem(ModArmorMaterials.HAZMAT, ArmorItem.Type.HELMET, new FabricItemSettings()));
    public static final Item HAZMAT_CHESTPLATE = register("hazmat_chestplate", new ModArmorItem(ModArmorMaterials.HAZMAT, ArmorItem.Type.CHESTPLATE, new FabricItemSettings()));
    public static final Item HAZMAT_LEGGINGS = register("hazmat_leggings", new ModArmorItem(ModArmorMaterials.HAZMAT, ArmorItem.Type.LEGGINGS, new FabricItemSettings()));
    public static final Item HAZMAT_BOOTS = register("hazmat_boots", new ModArmorItem(ModArmorMaterials.HAZMAT, ArmorItem.Type.BOOTS, new FabricItemSettings()));

    public static final Item SCP_173_SPAWN_EGG = register("scp_173_spawn_egg", new SpawnEggItem(ModEntities.SCP_173, 0xC9BA9F, 0x9D3B2F, new FabricItemSettings()));
    public static final Item SCP_096_SPAWN_EGG = register("scp_096_spawn_egg", new SpawnEggItem(ModEntities.SCP_096, 0xD9DDE3, 0x7B3434, new FabricItemSettings()));
    public static final Item SCP_049_SPAWN_EGG = register("scp_049_spawn_egg", new SpawnEggItem(ModEntities.SCP_049, 0x1E2126, 0xD8D4C7, new FabricItemSettings()));
    public static final Item SCP_106_SPAWN_EGG = register("scp_106_spawn_egg", new SpawnEggItem(ModEntities.SCP_106, 0x1B1A19, 0x543A28, new FabricItemSettings()));
    public static final Item SCP_682_SPAWN_EGG = register("scp_682_spawn_egg", new SpawnEggItem(ModEntities.SCP_682, 0x4B5540, 0x9CA390, new FabricItemSettings()));
    public static final Item SCP_999_SPAWN_EGG = register("scp_999_spawn_egg", new SpawnEggItem(ModEntities.SCP_999, 0xF28F29, 0xFFD18A, new FabricItemSettings()));
    public static final Item SCP_079_SPAWN_EGG = register("scp_079_spawn_egg", new SpawnEggItem(ModEntities.SCP_079, 0xC8BFA6, 0x2E6B38, new FabricItemSettings()));
    public static final Item SCP_939_SPAWN_EGG = register("scp_939_spawn_egg", new SpawnEggItem(ModEntities.SCP_939, 0x8F2420, 0xEAE1CC, new FabricItemSettings()));
    public static final Item SCP_3008_2_SPAWN_EGG = register("scp_3008_2_spawn_egg", new SpawnEggItem(ModEntities.SCP_3008_2, 0xE3C336, 0x2957A4, new FabricItemSettings()));
    public static final Item SCP_035_SPAWN_EGG = register("scp_035_spawn_egg", new SpawnEggItem(ModEntities.SCP_035, 0xEDE9DE, 0x141214, new FabricItemSettings()));
    public static final Item SCP_087_SPAWN_EGG = register("scp_087_spawn_egg", new SpawnEggItem(ModEntities.SCP_087, 0x111216, 0xD8DBE0, new FabricItemSettings()));
    public static final Item SCP_1471_SPAWN_EGG = register("scp_1471_spawn_egg", new SpawnEggItem(ModEntities.SCP_1471, 0x1A1A1E, 0xE6E0D2, new FabricItemSettings()));
    public static final Item SCP_058_SPAWN_EGG = register("scp_058_spawn_egg", new SpawnEggItem(ModEntities.SCP_058, 0x781D1E, 0x2A1819, new FabricItemSettings()));
    public static final Item SCP_610_SPAWN_EGG = register("scp_610_spawn_egg", new SpawnEggItem(ModEntities.SCP_610, 0x8C352E, 0xE3B09F, new FabricItemSettings()));
    public static final Item SCP_1048_SPAWN_EGG = register("scp_1048_spawn_egg", new SpawnEggItem(ModEntities.SCP_1048, 0xA6784C, 0xE0C39C, new FabricItemSettings()));
    public static final Item SCP_082_SPAWN_EGG = register("scp_082_spawn_egg", new SpawnEggItem(ModEntities.SCP_082, 0x523438, 0xC8A48C, new FabricItemSettings()));
    public static final Item SCP_457_SPAWN_EGG = register("scp_457_spawn_egg", new SpawnEggItem(ModEntities.SCP_457, 0xE85B1C, 0xFFE16B, new FabricItemSettings()));
    public static final Item SCP_3199_SPAWN_EGG = register("scp_3199_spawn_egg", new SpawnEggItem(ModEntities.SCP_3199, 0xE2C9B8, 0x8A3E36, new FabricItemSettings()));
    public static final Item SCP_066_SPAWN_EGG = register("scp_066_spawn_egg", new SpawnEggItem(ModEntities.SCP_066, 0x9E1F22, 0xF2ECE1, new FabricItemSettings()));
    public static final Item SCP_2521_SPAWN_EGG = register("scp_2521_spawn_egg", new SpawnEggItem(ModEntities.SCP_2521, 0x0E0E12, 0xD6456B, new FabricItemSettings()));
    public static final Item SCP_131_SPAWN_EGG = register("scp_131_spawn_egg", new SpawnEggItem(ModEntities.SCP_131, 0xE8832A, 0x2C6FA6, new FabricItemSettings()));
    public static final Item SCP_008_SPAWN_EGG = register("scp_008_spawn_egg", new SpawnEggItem(ModEntities.SCP_008, 0x6E7F5E, 0xC86D28, new FabricItemSettings()));
    public static final Item SCP_303_SPAWN_EGG = register("scp_303_spawn_egg", new SpawnEggItem(ModEntities.SCP_303, 0x8C5642, 0xE3D9C6, new FabricItemSettings()));
    public static final Item SCP_966_SPAWN_EGG = register("scp_966_spawn_egg", new SpawnEggItem(ModEntities.SCP_966, 0xC6CCD4, 0x4B5566, new FabricItemSettings()));
    public static final Item SCP_012_SPAWN_EGG = register("scp_012_spawn_egg", new SpawnEggItem(ModEntities.SCP_012, 0xE3D4B3, 0x7A1A1A, new FabricItemSettings()));
    public static final Item SCP_914_SPAWN_EGG = register("scp_914_spawn_egg", new SpawnEggItem(ModEntities.SCP_914, 0x4A4E57, 0xC89B46, new FabricItemSettings()));
    public static final Item SCP_1025_SPAWN_EGG = register("scp_1025_spawn_egg", new SpawnEggItem(ModEntities.SCP_1025, 0x6B242B, 0xD8BA70, new FabricItemSettings()));

    private static Item register(String name, Item item) {
        return Registry.register(Registries.ITEM, ScpMod.id(name), item);
    }

    public static void register() {
        ScpMod.LOGGER.info("Registered Foundation items and equipment");
    }
}
