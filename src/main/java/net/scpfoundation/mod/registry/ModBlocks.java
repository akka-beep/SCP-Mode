package net.scpfoundation.mod.registry;

import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.object.builder.v1.block.FabricBlockSettings;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.block.GlassBlock;
import net.minecraft.item.BlockItem;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.scpfoundation.mod.ScpMod;
import net.scpfoundation.mod.block.FoundationDoorBlock;
import net.scpfoundation.mod.block.KeycardReaderBlock;

public class ModBlocks {
    public static final Block REINFORCED_CONCRETE = registerBlock("reinforced_concrete",
            new Block(FabricBlockSettings.copyOf(Blocks.STONE_BRICKS)
                    .strength(8.0f, 1200.0f)
                    .requiresTool()));

    public static final Block CONTAINMENT_WALL = registerBlock("containment_wall",
            new Block(FabricBlockSettings.copyOf(Blocks.STONE_BRICKS)
                    .strength(12.0f, 1800.0f)
                    .requiresTool()));

    public static final Block HEAVY_STEEL_PLATE = registerBlock("heavy_steel_plate",
            new Block(FabricBlockSettings.copyOf(Blocks.STONE_BRICKS)
                    .strength(16.0f, 2400.0f)
                    .requiresTool()));

    public static final Block CAUTION_STRIPE = registerBlock("caution_stripe",
            new Block(FabricBlockSettings.copyOf(Blocks.STONE_BRICKS)
                    .strength(6.0f, 600.0f)
                    .requiresTool()));

    public static final Block GRATE_FLOOR = registerBlock("grate_floor",
            new Block(FabricBlockSettings.copyOf(Blocks.STONE_BRICKS)
                    .strength(5.0f, 400.0f)
                    .requiresTool().nonOpaque()));

    public static final Block CONTAINMENT_GLASS = registerBlock("containment_glass",
            new GlassBlock(FabricBlockSettings.copyOf(Blocks.GLASS)
                    .strength(10.0f, 1200.0f)
                    .nonOpaque()));

    public static final Block KEYCARD_READER = registerBlock("keycard_reader",
            new KeycardReaderBlock(FabricBlockSettings.copyOf(Blocks.IRON_BLOCK)
                    .strength(4.0f, 200.0f)));

    public static final Block LIGHT_CONTAINMENT_DOOR = registerBlock("light_containment_door",
            new FoundationDoorBlock(FabricBlockSettings.copyOf(Blocks.IRON_DOOR)
                    .strength(8.0f, 800.0f)
                    .nonOpaque()
                    .requiresTool(), 2));

    public static final Block HEAVY_CONTAINMENT_DOOR = registerBlock("heavy_containment_door",
            new FoundationDoorBlock(FabricBlockSettings.copyOf(Blocks.IRON_DOOR)
                    .strength(20.0f, 3600.0f)
                    .nonOpaque()
                    .requiresTool(), 4));

    private static Block registerBlock(String name, Block block) {
        Registry.register(Registries.ITEM, ScpMod.id(name), new BlockItem(block, new FabricItemSettings()));
        return Registry.register(Registries.BLOCK, ScpMod.id(name), block);
    }

    public static void register() {
        ScpMod.LOGGER.info("Registered {} Foundation blocks", 9);
    }
}
