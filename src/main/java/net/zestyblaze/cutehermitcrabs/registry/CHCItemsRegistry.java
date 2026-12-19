package net.zestyblaze.cutehermitcrabs.registry;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.MobBucketItem;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.level.material.Fluids;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.zestyblaze.cutehermitcrabs.CuteHermitCrabs;
import net.zestyblaze.cutehermitcrabs.item.HermitCrabShellItem;
import net.zestyblaze.cutehermitcrabs.misc.FoodValues;
import net.zestyblaze.cutehermitcrabs.misc.ModArmourMaterials;

public class CHCItemsRegistry {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(CuteHermitCrabs.MOD_ID);

    public static final DeferredItem<Item> HERMIT_CRAB_SHELL_PIECE = ITEMS.registerSimpleItem("hermit_crab_shell_piece");

    public static final DeferredItem<HermitCrabShellItem> HERMIT_CRAB_SHELL = ITEMS.registerItem(
            "hermit_crab_shell",
            HermitCrabShellItem::new,
            properties -> properties.humanoidArmor(ModArmourMaterials.SHELL, ArmorType.HELMET)
    );

    public static final DeferredItem<SpawnEggItem> HERMIT_CRAB_SPAWN_EGG = ITEMS.registerItem(
            "hermit_crab_spawn_egg",
            SpawnEggItem::new,
            properties -> properties.spawns(CHCEntityRegistry.HERMIT_CRAB.get())
    );

    public static final DeferredItem<MobBucketItem> BUCKET_OF_HERMIT_CRAB = ITEMS.registerItem(
            "bucket_of_hermit_crab",
            properties -> new MobBucketItem(CHCEntityRegistry.HERMIT_CRAB.get(), Fluids.WATER, SoundEvents.BUCKET_EMPTY_FISH, properties),
            properties -> properties.stacksTo(1)
    );

    public static final DeferredItem<Item> RAW_HERMIT_CRAB = ITEMS.registerSimpleItem(
            "raw_hermit_crab",
            properties -> properties.food(FoodValues.RAW_HERMIT_CRAB)
    );

    public static final DeferredItem<Item> COOKED_HERMIT_CRAB = ITEMS.registerSimpleItem(
            "cooked_hermit_crab",
            properties -> properties.food(FoodValues.COOKED_HERMIT_CRAB)
    );
}
