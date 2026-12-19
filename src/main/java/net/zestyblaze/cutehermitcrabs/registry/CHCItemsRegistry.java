package net.zestyblaze.cutehermitcrabs.registry;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.MobBucketItem;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.level.material.Fluids;
import net.zestyblaze.cutehermitcrabs.CuteHermitCrabs;
import net.zestyblaze.cutehermitcrabs.item.HermitCrabShellItem;
import net.zestyblaze.cutehermitcrabs.misc.FoodValues;
import net.zestyblaze.cutehermitcrabs.misc.ModArmourMaterials;

import java.util.function.Function;

public class CHCItemsRegistry {
    public static final ResourceKey<Item> HERMIT_CRAB_SHELL_PIECE_KEY = itemKey("hermit_crab_shell_piece");
    public static final ResourceKey<Item> HERMIT_CRAB_SHELL_KEY = itemKey("hermit_crab_shell");
    public static final ResourceKey<Item> HERMIT_CRAB_SPAWN_EGG_KEY = itemKey("hermit_crab_spawn_egg");
    public static final ResourceKey<Item> BUCKET_OF_HERMIT_CRAB_KEY = itemKey("bucket_of_hermit_crab");
    public static final ResourceKey<Item> RAW_HERMIT_CRAB_KEY = itemKey("raw_hermit_crab");
    public static final ResourceKey<Item> COOKED_HERMIT_CRAB_KEY = itemKey("cooked_hermit_crab");

    public static final Item HERMIT_CRAB_SHELL_PIECE = register(HERMIT_CRAB_SHELL_PIECE_KEY, Item::new, new Item.Properties());

    public static final Item HERMIT_CRAB_SHELL = register(HERMIT_CRAB_SHELL_KEY, HermitCrabShellItem::new,
            new Item.Properties().humanoidArmor(ModArmourMaterials.SHELL, ArmorType.HELMET));

    public static final Item HERMIT_CRAB_SPAWN_EGG = register(HERMIT_CRAB_SPAWN_EGG_KEY, SpawnEggItem::new,
            new Item.Properties().spawns(CHCEntityRegistry.HERMIT_CRAB));
    public static final Item BUCKET_OF_HERMIT_CRAB = register(BUCKET_OF_HERMIT_CRAB_KEY,
            properties -> new MobBucketItem(CHCEntityRegistry.HERMIT_CRAB, Fluids.WATER, SoundEvents.BUCKET_EMPTY_FISH, properties),
            new Item.Properties().stacksTo(1));

    public static final Item RAW_HERMIT_CRAB = register(RAW_HERMIT_CRAB_KEY, Item::new,
            new Item.Properties().food(FoodValues.RAW_HERMIT_CRAB));
    public static final Item COOKED_HERMIT_CRAB = register(COOKED_HERMIT_CRAB_KEY, Item::new,
            new Item.Properties().food(FoodValues.COOKED_HERMIT_CRAB));

    private static ResourceKey<Item> itemKey(String name) {
        return ResourceKey.create(Registries.ITEM, CuteHermitCrabs.id(name));
    }

    private static Item register(ResourceKey<Item> key, Function<Item.Properties, Item> factory, Item.Properties properties) {
        Item item = factory.apply(properties.setId(key));
        return Registry.register(BuiltInRegistries.ITEM, key, item);
    }

    public static void registerItems() {
        // Items register when this class is initialized.
    }
}
