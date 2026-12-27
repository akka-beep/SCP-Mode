package net.scpfoundation.mod.registry;

import net.fabricmc.fabric.api.object.builder.v1.entity.FabricEntityTypeBuilder;
import net.minecraft.entity.EntityDimensions;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.scpfoundation.mod.ScpMod;
import net.scpfoundation.mod.entity.Scp173Entity;
import net.scpfoundation.mod.entity.Scp096Entity;
import net.scpfoundation.mod.entity.Scp049Entity;
import net.scpfoundation.mod.entity.Scp106Entity;
import net.scpfoundation.mod.entity.Scp682Entity;
import net.scpfoundation.mod.entity.Scp999Entity;

public class ModEntities {
    public static final EntityType<Scp173Entity> SCP_173 = Registry.register(
            Registries.ENTITY_TYPE,
            ScpMod.id("scp_173"),
            FabricEntityTypeBuilder.create(SpawnGroup.MONSTER, Scp173Entity::new)
                    .dimensions(EntityDimensions.fixed(0.70f, 2.00f))
                    .trackRangeBlocks(64)
                    .build()
    );

    public static final EntityType<Scp096Entity> SCP_096 = Registry.register(
            Registries.ENTITY_TYPE,
            ScpMod.id("scp_096"),
            FabricEntityTypeBuilder.create(SpawnGroup.MONSTER, Scp096Entity::new)
                    .dimensions(EntityDimensions.fixed(0.70f, 2.35f))
                    .trackRangeBlocks(64)
                    .build()
    );

    public static final EntityType<Scp049Entity> SCP_049 = Registry.register(
            Registries.ENTITY_TYPE,
            ScpMod.id("scp_049"),
            FabricEntityTypeBuilder.create(SpawnGroup.MONSTER, Scp049Entity::new)
                    .dimensions(EntityDimensions.fixed(0.65f, 1.95f))
                    .trackRangeBlocks(64)
                    .build()
    );

    public static final EntityType<Scp106Entity> SCP_106 = Registry.register(
            Registries.ENTITY_TYPE,
            ScpMod.id("scp_106"),
            FabricEntityTypeBuilder.create(SpawnGroup.MONSTER, Scp106Entity::new)
                    .dimensions(EntityDimensions.fixed(0.70f, 1.90f))
                    .trackRangeBlocks(64)
                    .build()
    );

    public static final EntityType<Scp682Entity> SCP_682 = Registry.register(
            Registries.ENTITY_TYPE,
            ScpMod.id("scp_682"),
            FabricEntityTypeBuilder.create(SpawnGroup.MONSTER, Scp682Entity::new)
                    .dimensions(EntityDimensions.fixed(1.90f, 1.45f))
                    .trackRangeBlocks(64)
                    .build()
    );

    public static final EntityType<Scp999Entity> SCP_999 = Registry.register(
            Registries.ENTITY_TYPE,
            ScpMod.id("scp_999"),
            FabricEntityTypeBuilder.create(SpawnGroup.CREATURE, Scp999Entity::new)
                    .dimensions(EntityDimensions.fixed(0.90f, 0.65f))
                    .trackRangeBlocks(64)
                    .build()
    );

    public static void register() {
        ScpMod.LOGGER.info("Registered {} SCP entities", 6);
    }
}
