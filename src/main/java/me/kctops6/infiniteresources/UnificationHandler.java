
package me.kctops6.infiniteresources;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import net.minecraftforge.event.entity.player.EntityItemPickupEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.tags.ITag;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

@Mod.EventBusSubscriber(
        modid = InfiniteResources.MOD_ID,
        bus = Mod.EventBusSubscriber.Bus.FORGE
)
public class UnificationHandler {
    private static final Map<String, TagKey<Item>> TAG_KEY_CACHE = new HashMap<>();

    private static final String[] FORMS = {
            "gem",
            "ingot",
            "nugget",
            "dust",
            "plate",
            "raw",
            "rod",
            "wire",
            "gear",
            "double_plate"
    };

    @SubscribeEvent
    public static void onItemPickup(EntityItemPickupEvent event) {
        ItemEntity itemEntity = event.getItem();
        ItemStack originalStack = itemEntity.getItem();
        ItemStack unifiedStack = getUnifiedStack(originalStack);
        if (!unifiedStack.isEmpty()) itemEntity.setItem(unifiedStack);
    }

    private static ItemStack getUnifiedStack(ItemStack originalStack) {
        if (originalStack.isEmpty()) return ItemStack.EMPTY;
        Item originalItem = originalStack.getItem();
        ResourceLocation itemKey = ForgeRegistries.ITEMS.getKey(originalItem);
        if (itemKey != null && itemKey.getNamespace().equals(InfiniteResources.MOD_ID)) return ItemStack.EMPTY;
        for (String material : ModItems.MATERIALS) {
            for (String form : FORMS) {
                if (!ModConfig.isItemEnabled(material, form)) continue;
                String tagLocation = getMaterialTagLocation(material, form);
                if (tagLocation == null) continue;
                if (hasTag(originalItem, tagLocation)) {
                    Item targetItem = getRegistryItem(material, form);
                    if (targetItem != null) return new ItemStack(targetItem, originalStack.getCount());
                }
            }
        }
        if (hasTag(originalItem, "forge:silicon")) return new ItemStack(ModItems.SILICON.get(), originalStack.getCount());
        return ItemStack.EMPTY;
    }

    private static String getMaterialTagLocation(String material, String form) {
        return switch (form) {
            case "gem" -> "forge:gems/" + material;
            case "raw" -> "forge:raw_materials/" + material;
            case "ingot" -> "forge:ingots/" + material;
            case "nugget" -> "forge:nuggets/" + material;
            case "dust" -> "forge:dusts/" + material;
            case "plate" -> "forge:plates/" + material;
            case "rod" -> "forge:rods/" + material;
            case "wire" -> "forge:wires/" + material;
            case "gear" -> "forge:gears/" + material;
            case "double_plate" -> "forge:double_plates/" + material;
            default -> null;
        };
    }

    private static boolean hasTag(Item item, String tagLocation) {
        TagKey<Item> tagKey = TAG_KEY_CACHE.computeIfAbsent(tagLocation, location -> ItemTags.create(new ResourceLocation(location)));
        ITag<Item> tag = Objects.requireNonNull(ForgeRegistries.ITEMS.tags()).getTag(tagKey);
        return !tag.isEmpty() && tag.contains(item);
    }

    private static Item getRegistryItem(String material, String form) {
        return switch (form) {
            case "gem" -> ModItems.GEMS.containsKey(material) ? ModItems.GEMS.get(material).get() : null;
            case "ingot" -> ModItems.INGOTS.containsKey(material) ? ModItems.INGOTS.get(material).get() : null;
            case "nugget" -> ModItems.NUGGETS.containsKey(material) ? ModItems.NUGGETS.get(material).get() : null;
            case "dust" -> ModItems.DUSTS.containsKey(material) ? ModItems.DUSTS.get(material).get() : null;
            case "plate" -> ModItems.PLATES.containsKey(material) ? ModItems.PLATES.get(material).get() : null;
            case "raw" -> ModItems.RAW_ORES.containsKey(material) ? ModItems.RAW_ORES.get(material).get() : null;
            case "rod" -> ModItems.RODS.containsKey(material) ? ModItems.RODS.get(material).get() : null;
            case "wire" -> ModItems.WIRES.containsKey(material) ? ModItems.WIRES.get(material).get() : null;
            case "gear" -> ModItems.GEARS.containsKey(material) ? ModItems.GEARS.get(material).get() : null;
            case "double_plate" -> ModItems.DOUBLE_PLATES.containsKey(material) ? ModItems.DOUBLE_PLATES.get(material).get() : null;
            default -> null;
        };
    }
}
