
package me.kctops6.infiniteresources;

import com.mojang.logging.LogUtils;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.registration.IRecipeRegistration;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.RegistryObject;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@JeiPlugin
public class JEIPlugin implements IModPlugin {
    private static final Logger LOGGER = LogUtils.getLogger();
    private static final ResourceLocation PLUGIN_ID = new ResourceLocation(InfiniteResources.MOD_ID, "jei_plugin");

    @Override
    public @NotNull ResourceLocation getPluginUid() {
        return PLUGIN_ID;
    }

    @Override
    public void registerRecipes(@NotNull IRecipeRegistration registration) {
        List<ItemStack> itemsToHide = new ArrayList<>();
        addDisabledItems(itemsToHide, ModItems.GEMS, "gem");
        addDisabledItems(itemsToHide, ModItems.INGOTS, "ingot");
        addDisabledItems(itemsToHide, ModItems.NUGGETS, "nugget");
        addDisabledItems(itemsToHide, ModItems.DUSTS, "dust");
        addDisabledItems(itemsToHide, ModItems.PLATES, "plate");
        addDisabledItems(itemsToHide, ModItems.RAW_ORES, "raw");
        addDisabledItems(itemsToHide, ModItems.RODS, "rod");
        addDisabledItems(itemsToHide, ModItems.WIRES, "wire");
        addDisabledItems(itemsToHide, ModItems.GEARS, "gear");
        addDisabledItems(itemsToHide, ModItems.DOUBLE_PLATES, "double_plate");
        for (Map.Entry<String, RegistryObject<Item>> entry : ModBlocks.STORAGE_BLOCK_ITEMS.entrySet()) {
            String material = entry.getKey();
            String form = isGemstone(material) ? "gem" : "ingot";
            if (!ModConfig.isItemEnabled(material, form)) itemsToHide.add(new ItemStack(entry.getValue().get()));
        }
        for (Map.Entry<String, RegistryObject<Item>> entry : ModBlocks.RAW_STORAGE_BLOCK_ITEMS.entrySet()) {
            String material = entry.getKey();
            if (!ModConfig.isItemEnabled(material, "raw")) itemsToHide.add(new ItemStack(entry.getValue().get()));
        }
        if (!itemsToHide.isEmpty()) {
            registration.getIngredientManager().removeIngredientsAtRuntime(VanillaTypes.ITEM_STACK, itemsToHide);
            LOGGER.info("Infinite Resources: Hid {} config-disabled items from JEI.", itemsToHide.size());
        } else {
            LOGGER.info("Infinite Resources: No config-disabled items needed hiding from JEI.");
        }
    }

    private static void addDisabledItems(
            List<ItemStack> itemsToHide,
            Map<String, RegistryObject<Item>> items,
            String form
    ) {
        for (Map.Entry<String, RegistryObject<Item>> entry : items.entrySet()) {
            String material = entry.getKey();
            if (!ModConfig.isItemEnabled(material, form)) itemsToHide.add(new ItemStack(entry.getValue().get()));
        }
    }

    private static boolean isGemstone(String material) {
        for (String gem : ModItems.MODDED_GEMS) {
            if (gem.equals(material)) return true;
        }
        return false;
    }
}
