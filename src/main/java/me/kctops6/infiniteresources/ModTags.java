
package me.kctops6.infiniteresources;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;


public class ModTags {

    public static class Items {
        public static final TagKey<Item> GEMS = forgeTag("gems");
        public static final TagKey<Item> INGOTS = forgeTag("ingots");
        public static final TagKey<Item> NUGGETS = forgeTag("nuggets");
        public static final TagKey<Item> DUSTS = forgeTag("dusts");
        public static final TagKey<Item> PLATES = forgeTag("plates");
        public static final TagKey<Item> RAW_MATERIALS = forgeTag("raw_materials");
        public static final TagKey<Item> RODS = forgeTag("rods");
        public static final TagKey<Item> WIRES = forgeTag("wires");
        public static final TagKey<Item> GEARS = forgeTag("gears");
        public static final TagKey<Item> DOUBLE_PLATES = forgeTag("double_plates");

        private static TagKey<Item> forgeTag(String name) {
            return ItemTags.create(new ResourceLocation("forge", name));
        }
    }
}
