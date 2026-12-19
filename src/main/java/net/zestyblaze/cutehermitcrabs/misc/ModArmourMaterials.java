package net.zestyblaze.cutehermitcrabs.misc;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.EquipmentAssets;
import net.zestyblaze.cutehermitcrabs.CuteHermitCrabs;

import java.util.Map;

public final class ModArmourMaterials {
    public static final int BASE_DURABILITY = 25;
    public static final TagKey<Item> REPAIRS_HERMIT_CRAB_SHELL = TagKey.create(
            Registries.ITEM,
            CuteHermitCrabs.id("hermit_crab_shell_pieces")
    );
    public static final ResourceKey<EquipmentAsset> SHELL_ASSET = ResourceKey.create(
            EquipmentAssets.ROOT_ID,
            CuteHermitCrabs.id("shell")
    );
    public static final ArmorMaterial SHELL = new ArmorMaterial(
            BASE_DURABILITY,
            Map.of(
                    ArmorType.HELMET, 2,
                    ArmorType.CHESTPLATE, 6,
                    ArmorType.LEGGINGS, 5,
                    ArmorType.BOOTS, 2
            ),
            9,
            SoundEvents.ARMOR_EQUIP_TURTLE,
            0.0F,
            0.0F,
            REPAIRS_HERMIT_CRAB_SHELL,
            SHELL_ASSET
    );

    private ModArmourMaterials() {
    }
}
