package net.zestyblaze.cutehermitcrabs.registry;

import net.fabricmc.fabric.api.object.builder.v1.entity.FabricEntityType;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.level.levelgen.Heightmap;
import net.zestyblaze.cutehermitcrabs.CuteHermitCrabs;
import net.zestyblaze.cutehermitcrabs.entity.HermitCrabEntity;

public class CHCEntityRegistry {
    public static final ResourceKey<EntityType<?>> HERMIT_CRAB_KEY = ResourceKey.create(
            Registries.ENTITY_TYPE,
            CuteHermitCrabs.id("hermit_crab")
    );

    public static final EntityType<HermitCrabEntity> HERMIT_CRAB = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            HERMIT_CRAB_KEY,
            FabricEntityType.Builder.<HermitCrabEntity>createMob(HermitCrabEntity::new, MobCategory.WATER_CREATURE, builder -> builder
                    .defaultAttributes(HermitCrabEntity::createAttributes)
                    .spawnPlacement(SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, HermitCrabEntity::canSpawn)
            ).sized(0.5F, 0.5F).build(HERMIT_CRAB_KEY)
    );

    public static void registerEntities() {
        // Entity types, attributes, and spawn placements register when this class is initialized.
    }
}
