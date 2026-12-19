package net.zestyblaze.cutehermitcrabs.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.level.levelgen.Heightmap;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.zestyblaze.cutehermitcrabs.CuteHermitCrabs;
import net.zestyblaze.cutehermitcrabs.entity.HermitCrabEntity;

public class CHCEntityRegistry {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES = DeferredRegister.create(Registries.ENTITY_TYPE, CuteHermitCrabs.MOD_ID);

    public static final DeferredHolder<EntityType<?>, EntityType<HermitCrabEntity>> HERMIT_CRAB = ENTITY_TYPES.register(
            "hermit_crab",
            () -> EntityType.Builder.<HermitCrabEntity>of(HermitCrabEntity::new, MobCategory.WATER_CREATURE)
                    .sized(0.5F, 0.5F)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, CuteHermitCrabs.id("hermit_crab")))
    );

    public static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(HERMIT_CRAB.get(), HermitCrabEntity.createAttributes().build());
    }

    public static void registerSpawnPlacements(RegisterSpawnPlacementsEvent event) {
        event.register(HERMIT_CRAB.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                HermitCrabEntity::canSpawn, RegisterSpawnPlacementsEvent.Operation.REPLACE);
    }
}
