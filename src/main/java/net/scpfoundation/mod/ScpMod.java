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
import net.scpfoundation.mod.entity.Scp079Entity;
import net.scpfoundation.mod.entity.Scp939Entity;
import net.scpfoundation.mod.entity.Scp3008_2Entity;
import net.scpfoundation.mod.entity.Scp035Entity;
import net.scpfoundation.mod.entity.Scp087Entity;
import net.scpfoundation.mod.entity.Scp1471Entity;
import net.scpfoundation.mod.entity.Scp058Entity;
import net.scpfoundation.mod.entity.Scp610Entity;
import net.scpfoundation.mod.entity.Scp1048Entity;
import net.scpfoundation.mod.entity.Scp082Entity;
import net.scpfoundation.mod.entity.Scp457Entity;
import net.scpfoundation.mod.entity.Scp3199Entity;
import net.scpfoundation.mod.entity.Scp066Entity;
import net.scpfoundation.mod.entity.Scp2521Entity;
import net.scpfoundation.mod.entity.Scp131Entity;

public class ScpMod implements ModInitializer {
    public static final String MOD_ID = "scpmod";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static Identifier id(String path) {
        return new Identifier(MOD_ID, path);
    }

    @Override
    public void onInitialize() {
        LOGGER.info("Initializing {} v{}", "SCP Foundation Containment", "0.25");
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
        FabricDefaultAttributeRegistry.register(ModEntities.SCP_079, Scp079Entity.createAttributes());
        FabricDefaultAttributeRegistry.register(ModEntities.SCP_939, Scp939Entity.createAttributes());
        FabricDefaultAttributeRegistry.register(ModEntities.SCP_3008_2, Scp3008_2Entity.createAttributes());
        FabricDefaultAttributeRegistry.register(ModEntities.SCP_035, Scp035Entity.createAttributes());
        FabricDefaultAttributeRegistry.register(ModEntities.SCP_087, Scp087Entity.createAttributes());
        FabricDefaultAttributeRegistry.register(ModEntities.SCP_1471, Scp1471Entity.createAttributes());
        FabricDefaultAttributeRegistry.register(ModEntities.SCP_058, Scp058Entity.createAttributes());
        FabricDefaultAttributeRegistry.register(ModEntities.SCP_610, Scp610Entity.createAttributes());
        FabricDefaultAttributeRegistry.register(ModEntities.SCP_1048, Scp1048Entity.createAttributes());
        FabricDefaultAttributeRegistry.register(ModEntities.SCP_082, Scp082Entity.createAttributes());
        FabricDefaultAttributeRegistry.register(ModEntities.SCP_457, Scp457Entity.createAttributes());
        FabricDefaultAttributeRegistry.register(ModEntities.SCP_3199, Scp3199Entity.createAttributes());
        FabricDefaultAttributeRegistry.register(ModEntities.SCP_066, Scp066Entity.createAttributes());
        FabricDefaultAttributeRegistry.register(ModEntities.SCP_2521, Scp2521Entity.createAttributes());
        FabricDefaultAttributeRegistry.register(ModEntities.SCP_131, Scp131Entity.createAttributes());

        BiomeModifications.addSpawn(BiomeSelectors.foundInOverworld(), SpawnGroup.MONSTER, ModEntities.SCP_173, 18, 1, 1);
        BiomeModifications.addSpawn(BiomeSelectors.foundInOverworld(), SpawnGroup.MONSTER, ModEntities.SCP_096, 12, 1, 1);
        BiomeModifications.addSpawn(BiomeSelectors.foundInOverworld(), SpawnGroup.MONSTER, ModEntities.SCP_049, 20, 1, 1);
        BiomeModifications.addSpawn(BiomeSelectors.foundInOverworld(), SpawnGroup.MONSTER, ModEntities.SCP_106, 10, 1, 1);
        BiomeModifications.addSpawn(BiomeSelectors.foundInOverworld(), SpawnGroup.MONSTER, ModEntities.SCP_682, 5, 1, 1);
        BiomeModifications.addSpawn(BiomeSelectors.foundInOverworld(), SpawnGroup.CREATURE, ModEntities.SCP_999, 22, 1, 1);
        BiomeModifications.addSpawn(BiomeSelectors.foundInOverworld(), SpawnGroup.MONSTER, ModEntities.SCP_079, 6, 1, 1);
        BiomeModifications.addSpawn(BiomeSelectors.foundInOverworld(), SpawnGroup.MONSTER, ModEntities.SCP_939, 14, 1, 1);
        BiomeModifications.addSpawn(BiomeSelectors.foundInOverworld(), SpawnGroup.MONSTER, ModEntities.SCP_3008_2, 16, 1, 1);
        BiomeModifications.addSpawn(BiomeSelectors.foundInOverworld(), SpawnGroup.MONSTER, ModEntities.SCP_035, 8, 1, 1);
        BiomeModifications.addSpawn(BiomeSelectors.foundInOverworld(), SpawnGroup.MONSTER, ModEntities.SCP_087, 10, 1, 1);
        BiomeModifications.addSpawn(BiomeSelectors.foundInOverworld(), SpawnGroup.MONSTER, ModEntities.SCP_1471, 11, 1, 1);
        BiomeModifications.addSpawn(BiomeSelectors.foundInOverworld(), SpawnGroup.MONSTER, ModEntities.SCP_058, 6, 1, 1);
        BiomeModifications.addSpawn(BiomeSelectors.foundInOverworld(), SpawnGroup.MONSTER, ModEntities.SCP_610, 12, 1, 1);
        BiomeModifications.addSpawn(BiomeSelectors.foundInOverworld(), SpawnGroup.MONSTER, ModEntities.SCP_1048, 9, 1, 1);
        BiomeModifications.addSpawn(BiomeSelectors.foundInOverworld(), SpawnGroup.MONSTER, ModEntities.SCP_082, 7, 1, 1);
        BiomeModifications.addSpawn(BiomeSelectors.foundInOverworld(), SpawnGroup.MONSTER, ModEntities.SCP_457, 9, 1, 1);
        BiomeModifications.addSpawn(BiomeSelectors.foundInOverworld(), SpawnGroup.MONSTER, ModEntities.SCP_3199, 11, 1, 1);
        BiomeModifications.addSpawn(BiomeSelectors.foundInOverworld(), SpawnGroup.MONSTER, ModEntities.SCP_066, 10, 1, 1);
        BiomeModifications.addSpawn(BiomeSelectors.foundInOverworld(), SpawnGroup.MONSTER, ModEntities.SCP_2521, 5, 1, 1);
        BiomeModifications.addSpawn(BiomeSelectors.foundInOverworld(), SpawnGroup.CREATURE, ModEntities.SCP_131, 20, 1, 1);
    }
}
