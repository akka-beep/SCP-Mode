package net.scpfoundation.mod.registry;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.scpfoundation.mod.ScpMod;

public class ModItemGroups {
    public static final ItemGroup SCP_GROUP = Registry.register(
            Registries.ITEM_GROUP,
            ScpMod.id("scp_foundation"),
            FabricItemGroup.builder()
                    .displayName(Text.translatable("itemGroup.scpmod.scp_foundation"))
                    .icon(() -> new ItemStack(ModItems.KEYCARD_OMNI))
                    .entries((displayContext, entries) -> {
                        entries.add(ModBlocks.REINFORCED_CONCRETE);
                        entries.add(ModBlocks.CONTAINMENT_WALL);
                        entries.add(ModBlocks.HEAVY_STEEL_PLATE);
                        entries.add(ModBlocks.CAUTION_STRIPE);
                        entries.add(ModBlocks.GRATE_FLOOR);
                        entries.add(ModBlocks.CONTAINMENT_GLASS);
                        entries.add(ModBlocks.KEYCARD_READER);
                        entries.add(ModBlocks.LIGHT_CONTAINMENT_DOOR);
                        entries.add(ModBlocks.HEAVY_CONTAINMENT_DOOR);
                        entries.add(ModItems.KEYCARD_L1);
                        entries.add(ModItems.KEYCARD_L2);
                        entries.add(ModItems.KEYCARD_L3);
                        entries.add(ModItems.KEYCARD_L4);
                        entries.add(ModItems.KEYCARD_L5);
                        entries.add(ModItems.KEYCARD_OMNI);
                        entries.add(ModItems.SCP_HANDBOOK);
                        entries.add(ModItems.CONTAINMENT_BATON);
                        entries.add(ModItems.SCP_500);
                        entries.add(ModItems.SCP_714);
                        entries.add(ModItems.SCP_268);
                        entries.add(ModItems.NVG_GOGGLES);
                        entries.add(ModItems.SNAV_TRACKER);
                        entries.add(ModItems.MTF_HELMET);
                        entries.add(ModItems.MTF_CHESTPLATE);
                        entries.add(ModItems.MTF_LEGGINGS);
                        entries.add(ModItems.MTF_BOOTS);
                        entries.add(ModItems.HAZMAT_HELMET);
                        entries.add(ModItems.HAZMAT_CHESTPLATE);
                        entries.add(ModItems.HAZMAT_LEGGINGS);
                        entries.add(ModItems.HAZMAT_BOOTS);
                        entries.add(ModItems.SCP_173_SPAWN_EGG);
                        entries.add(ModItems.SCP_096_SPAWN_EGG);
                        entries.add(ModItems.SCP_049_SPAWN_EGG);
                        entries.add(ModItems.SCP_106_SPAWN_EGG);
                        entries.add(ModItems.SCP_682_SPAWN_EGG);
                        entries.add(ModItems.SCP_999_SPAWN_EGG);
                        entries.add(ModItems.SCP_079_SPAWN_EGG);
                        entries.add(ModItems.SCP_939_SPAWN_EGG);
                        entries.add(ModItems.SCP_3008_2_SPAWN_EGG);
                        entries.add(ModItems.SCP_035_SPAWN_EGG);
                        entries.add(ModItems.SCP_087_SPAWN_EGG);
                        entries.add(ModItems.SCP_1471_SPAWN_EGG);
                        entries.add(ModItems.SCP_058_SPAWN_EGG);
                        entries.add(ModItems.SCP_610_SPAWN_EGG);
                        entries.add(ModItems.SCP_1048_SPAWN_EGG);
                        entries.add(ModItems.SCP_082_SPAWN_EGG);
                        entries.add(ModItems.SCP_457_SPAWN_EGG);
                        entries.add(ModItems.SCP_3199_SPAWN_EGG);
                        entries.add(ModItems.SCP_066_SPAWN_EGG);
                        entries.add(ModItems.SCP_2521_SPAWN_EGG);
                        entries.add(ModItems.SCP_131_SPAWN_EGG);
                        entries.add(ModItems.SCP_008_SPAWN_EGG);
                        entries.add(ModItems.SCP_303_SPAWN_EGG);
                        entries.add(ModItems.SCP_966_SPAWN_EGG);
                        entries.add(ModItems.SCP_012_SPAWN_EGG);
                        entries.add(ModItems.SCP_914_SPAWN_EGG);
                        entries.add(ModItems.SCP_1025_SPAWN_EGG);
                    })
                    .build()
    );

    public static void register() {
        ScpMod.LOGGER.info("Registered SCP Creative tab");
    }
}
