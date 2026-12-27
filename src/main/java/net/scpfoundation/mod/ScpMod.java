package net.scpfoundation.mod;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import net.scpfoundation.mod.registry.ModBlocks;
import net.scpfoundation.mod.registry.ModItems;
import net.scpfoundation.mod.registry.ModEntities;
import net.scpfoundation.mod.registry.ModItemGroups;
import net.scpfoundation.mod.entity.Scp173Entity;
import net.scpfoundation.mod.entity.Scp096Entity;
import net.scpfoundation.mod.entity.Scp049Entity;
import net.scpfoundation.mod.entity.Scp106Entity;
import net.scpfoundation.mod.entity.Scp682Entity;
import net.scpfoundation.mod.entity.Scp999Entity;

public class ScpMod implements ModInitializer {
    public static final String MOD_ID = "scpmod";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static Identifier id(String path) {
        return new Identifier(MOD_ID, path);
    }

    @Override
    public void onInitialize() {
        LOGGER.info("Initializing {} v{}", "SCP Foundation Containment", "1.0.0");
        ModBlocks.register();
        ModItems.register();
        ModEntities.register();
        ModItemGroups.register();

        FabricDefaultAttributeRegistry.register(ModEntities.SCP_173, Scp173Entity.createAttributes());
        FabricDefaultAttributeRegistry.register(ModEntities.SCP_096, Scp096Entity.createAttributes());
        FabricDefaultAttributeRegistry.register(ModEntities.SCP_049, Scp049Entity.createAttributes());
        FabricDefaultAttributeRegistry.register(ModEntities.SCP_106, Scp106Entity.createAttributes());
        FabricDefaultAttributeRegistry.register(ModEntities.SCP_682, Scp682Entity.createAttributes());
        FabricDefaultAttributeRegistry.register(ModEntities.SCP_999, Scp999Entity.createAttributes());

        BiomeModifications.addSpawn(BiomeSelectors.foundInOverworld(), SpawnGroup.MONSTER, ModEntities.SCP_173, 18, 1, 1);
        BiomeModifications.addSpawn(BiomeSelectors.foundInOverworld(), SpawnGroup.MONSTER, ModEntities.SCP_096, 12, 1, 1);
        BiomeModifications.addSpawn(BiomeSelectors.foundInOverworld(), SpawnGroup.MONSTER, ModEntities.SCP_049, 20, 1, 1);
        BiomeModifications.addSpawn(BiomeSelectors.foundInOverworld(), SpawnGroup.MONSTER, ModEntities.SCP_106, 10, 1, 1);
        BiomeModifications.addSpawn(BiomeSelectors.foundInOverworld(), SpawnGroup.MONSTER, ModEntities.SCP_682, 5, 1, 1);
        BiomeModifications.addSpawn(BiomeSelectors.foundInOverworld(), SpawnGroup.CREATURE, ModEntities.SCP_999, 22, 1, 1);
    }
}
