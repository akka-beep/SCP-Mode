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

    public static final Item CONTAINMENT_BATON = register("containment_baton", new ContainmentBatonItem(new FabricItemSettings().maxDamage(420)));
    public static final Item SCP_500 = register("scp_500", new Scp500Item(new FabricItemSettings().maxCount(16)));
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

    private static Item register(String name, Item item) {
        return Registry.register(Registries.ITEM, ScpMod.id(name), item);
    }

    public static void register() {
        ScpMod.LOGGER.info("Registered Foundation items and equipment");
    }
}
