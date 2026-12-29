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
                    .dimensions(EntityDimensions.fixed(0.65f, 2.38f))
                    .trackRangeBlocks(64)
                    .build()
    );

    public static final EntityType<Scp049Entity> SCP_049 = Registry.register(
            Registries.ENTITY_TYPE,
            ScpMod.id("scp_049"),
            FabricEntityTypeBuilder.create(SpawnGroup.MONSTER, Scp049Entity::new)
                    .dimensions(EntityDimensions.fixed(0.65f, 1.90f))
                    .trackRangeBlocks(64)
                    .build()
    );

    public static final EntityType<Scp106Entity> SCP_106 = Registry.register(
            Registries.ENTITY_TYPE,
            ScpMod.id("scp_106"),
            FabricEntityTypeBuilder.create(SpawnGroup.MONSTER, Scp106Entity::new)
                    .dimensions(EntityDimensions.fixed(0.65f, 1.75f))
                    .trackRangeBlocks(64)
                    .build()
    );

    public static final EntityType<Scp682Entity> SCP_682 = Registry.register(
            Registries.ENTITY_TYPE,
            ScpMod.id("scp_682"),
            FabricEntityTypeBuilder.create(SpawnGroup.MONSTER, Scp682Entity::new)
                    .dimensions(EntityDimensions.fixed(3.27f, 3.35f))
                    .trackRangeBlocks(64)
                    .build()
    );

    public static final EntityType<Scp999Entity> SCP_999 = Registry.register(
            Registries.ENTITY_TYPE,
            ScpMod.id("scp_999"),
            FabricEntityTypeBuilder.create(SpawnGroup.CREATURE, Scp999Entity::new)
                    .dimensions(EntityDimensions.fixed(1.90f, 1.00f))
                    .trackRangeBlocks(64)
                    .build()
    );

    public static final EntityType<Scp079Entity> SCP_079 = Registry.register(
            Registries.ENTITY_TYPE,
            ScpMod.id("scp_079"),
            FabricEntityTypeBuilder.create(SpawnGroup.MONSTER, Scp079Entity::new)
                    .dimensions(EntityDimensions.fixed(0.50f, 0.45f))
                    .trackRangeBlocks(64)
                    .build()
    );

    public static final EntityType<Scp939Entity> SCP_939 = Registry.register(
            Registries.ENTITY_TYPE,
            ScpMod.id("scp_939"),
            FabricEntityTypeBuilder.create(SpawnGroup.MONSTER, Scp939Entity::new)
                    .dimensions(EntityDimensions.fixed(1.20f, 2.20f))
                    .trackRangeBlocks(64)
                    .build()
    );

    public static final EntityType<Scp3008_2Entity> SCP_3008_2 = Registry.register(
            Registries.ENTITY_TYPE,
            ScpMod.id("scp_3008_2"),
            FabricEntityTypeBuilder.create(SpawnGroup.MONSTER, Scp3008_2Entity::new)
                    .dimensions(EntityDimensions.fixed(0.75f, 2.50f))
                    .trackRangeBlocks(64)
                    .build()
    );

    public static final EntityType<Scp035Entity> SCP_035 = Registry.register(
            Registries.ENTITY_TYPE,
            ScpMod.id("scp_035"),
            FabricEntityTypeBuilder.create(SpawnGroup.MONSTER, Scp035Entity::new)
                    .dimensions(EntityDimensions.fixed(0.65f, 1.80f))
                    .trackRangeBlocks(64)
                    .build()
    );

    public static final EntityType<Scp087Entity> SCP_087 = Registry.register(
            Registries.ENTITY_TYPE,
            ScpMod.id("scp_087"),
            FabricEntityTypeBuilder.create(SpawnGroup.MONSTER, Scp087Entity::new)
                    .dimensions(EntityDimensions.fixed(0.45f, 0.45f))
                    .trackRangeBlocks(64)
                    .build()
    );

    public static final EntityType<Scp1471Entity> SCP_1471 = Registry.register(
            Registries.ENTITY_TYPE,
            ScpMod.id("scp_1471"),
            FabricEntityTypeBuilder.create(SpawnGroup.MONSTER, Scp1471Entity::new)
                    .dimensions(EntityDimensions.fixed(0.70f, 2.25f))
                    .trackRangeBlocks(64)
                    .build()
    );

    public static final EntityType<Scp058Entity> SCP_058 = Registry.register(
            Registries.ENTITY_TYPE,
            ScpMod.id("scp_058"),
            FabricEntityTypeBuilder.create(SpawnGroup.MONSTER, Scp058Entity::new)
                    .dimensions(EntityDimensions.fixed(1.40f, 1.10f))
                    .trackRangeBlocks(64)
                    .build()
    );

    public static final EntityType<Scp610Entity> SCP_610 = Registry.register(
            Registries.ENTITY_TYPE,
            ScpMod.id("scp_610"),
            FabricEntityTypeBuilder.create(SpawnGroup.MONSTER, Scp610Entity::new)
                    .dimensions(EntityDimensions.fixed(0.85f, 1.81f))
                    .trackRangeBlocks(64)
                    .build()
    );

    public static final EntityType<Scp1048Entity> SCP_1048 = Registry.register(
            Registries.ENTITY_TYPE,
            ScpMod.id("scp_1048"),
            FabricEntityTypeBuilder.create(SpawnGroup.MONSTER, Scp1048Entity::new)
                    .dimensions(EntityDimensions.fixed(0.35f, 0.40f))
                    .trackRangeBlocks(64)
                    .build()
    );

    public static final EntityType<Scp082Entity> SCP_082 = Registry.register(
            Registries.ENTITY_TYPE,
            ScpMod.id("scp_082"),
            FabricEntityTypeBuilder.create(SpawnGroup.MONSTER, Scp082Entity::new)
                    .dimensions(EntityDimensions.fixed(1.05f, 2.40f))
                    .trackRangeBlocks(64)
                    .build()
    );

    public static final EntityType<Scp457Entity> SCP_457 = Registry.register(
            Registries.ENTITY_TYPE,
            ScpMod.id("scp_457"),
            FabricEntityTypeBuilder.create(SpawnGroup.MONSTER, Scp457Entity::new)
                    .dimensions(EntityDimensions.fixed(0.65f, 1.80f))
                    .trackRangeBlocks(64)
                    .build()
    );

    public static final EntityType<Scp3199Entity> SCP_3199 = Registry.register(
            Registries.ENTITY_TYPE,
            ScpMod.id("scp_3199"),
            FabricEntityTypeBuilder.create(SpawnGroup.MONSTER, Scp3199Entity::new)
                    .dimensions(EntityDimensions.fixed(1.00f, 2.90f))
                    .trackRangeBlocks(64)
                    .build()
    );

    public static final EntityType<Scp066Entity> SCP_066 = Registry.register(
            Registries.ENTITY_TYPE,
            ScpMod.id("scp_066"),
            FabricEntityTypeBuilder.create(SpawnGroup.MONSTER, Scp066Entity::new)
                    .dimensions(EntityDimensions.fixed(0.40f, 0.40f))
                    .trackRangeBlocks(64)
                    .build()
    );

    public static final EntityType<Scp2521Entity> SCP_2521 = Registry.register(
            Registries.ENTITY_TYPE,
            ScpMod.id("scp_2521"),
            FabricEntityTypeBuilder.create(SpawnGroup.MONSTER, Scp2521Entity::new)
                    .dimensions(EntityDimensions.fixed(0.65f, 2.35f))
                    .trackRangeBlocks(64)
                    .build()
    );

    public static final EntityType<Scp131Entity> SCP_131 = Registry.register(
            Registries.ENTITY_TYPE,
            ScpMod.id("scp_131"),
            FabricEntityTypeBuilder.create(SpawnGroup.CREATURE, Scp131Entity::new)
                    .dimensions(EntityDimensions.fixed(0.35f, 0.35f))
                    .trackRangeBlocks(64)
                    .build()
    );

    public static void register() {
        ScpMod.LOGGER.info("Registered {} SCP entities", 21);
    }
}
