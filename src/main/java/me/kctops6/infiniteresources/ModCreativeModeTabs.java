
package me.kctops6.infiniteresources;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

import java.util.Map;

public class ModCreativeModeTabs {

    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, InfiniteResources.MOD_ID);

    // ============================================================
    // ITEM TABS
    // ============================================================

    public static final RegistryObject<CreativeModeTab> GEMS_TAB =
            CREATIVE_MODE_TABS.register("infinite_gems",
                    () -> CreativeModeTab.builder()
                            .icon(() -> getItemIcon(ModItems.GEMS, "gem", "ruby"))
                            .title(Component.translatable("creativetab.infinite_gems"))
                            .displayItems((parameters, output) ->
                                    addItems(output, ModItems.GEMS, "gem"))
                            .build());

    public static final RegistryObject<CreativeModeTab> INGOTS_TAB =
            CREATIVE_MODE_TABS.register("infinite_ingots",
                    () -> CreativeModeTab.builder()
                            .icon(() -> getItemIcon(ModItems.INGOTS, "ingot", "steel"))
                            .title(Component.translatable("creativetab.infinite_ingots"))
                            .displayItems((parameters, output) ->
                                    addItems(output, ModItems.INGOTS, "ingot"))
                            .build());

    public static final RegistryObject<CreativeModeTab> NUGGETS_TAB =
            CREATIVE_MODE_TABS.register("infinite_nuggets",
                    () -> CreativeModeTab.builder()
                            .icon(() -> getItemIcon(ModItems.NUGGETS, "nugget", "steel"))
                            .title(Component.translatable("creativetab.infinite_nuggets"))
                            .displayItems((parameters, output) ->
                                    addItems(output, ModItems.NUGGETS, "nugget"))
                            .build());

    public static final RegistryObject<CreativeModeTab> DUSTS_TAB =
            CREATIVE_MODE_TABS.register("infinite_dusts",
                    () -> CreativeModeTab.builder()
                            .icon(() -> getItemIcon(ModItems.DUSTS, "dust", "steel"))
                            .title(Component.translatable("creativetab.infinite_dusts"))
                            .displayItems((parameters, output) ->
                                    addItems(output, ModItems.DUSTS, "dust"))
                            .build());

    public static final RegistryObject<CreativeModeTab> PLATES_TAB =
            CREATIVE_MODE_TABS.register("infinite_plates",
                    () -> CreativeModeTab.builder()
                            .icon(() -> getItemIcon(ModItems.PLATES, "plate", "steel"))
                            .title(Component.translatable("creativetab.infinite_plates"))
                            .displayItems((parameters, output) ->
                                    addItems(output, ModItems.PLATES, "plate"))
                            .build());

    public static final RegistryObject<CreativeModeTab> RAW_ORES_TAB =
            CREATIVE_MODE_TABS.register("infinite_raw_ores",
                    () -> CreativeModeTab.builder()
                            .icon(() -> getItemIcon(ModItems.RAW_ORES, "raw", "tin"))
                            .title(Component.translatable("creativetab.infinite_raw_ores"))
                            .displayItems((parameters, output) ->
                                    addItems(output, ModItems.RAW_ORES, "raw"))
                            .build());

    public static final RegistryObject<CreativeModeTab> RODS_TAB =
            CREATIVE_MODE_TABS.register("infinite_rods",
                    () -> CreativeModeTab.builder()
                            .icon(() -> getItemIcon(ModItems.RODS, "rod", "steel"))
                            .title(Component.translatable("creativetab.infinite_rods"))
                            .displayItems((parameters, output) ->
                                    addItems(output, ModItems.RODS, "rod"))
                            .build());

    public static final RegistryObject<CreativeModeTab> WIRES_TAB =
            CREATIVE_MODE_TABS.register("infinite_wires",
                    () -> CreativeModeTab.builder()
                            .icon(() -> getItemIcon(ModItems.WIRES, "wire", "steel"))
                            .title(Component.translatable("creativetab.infinite_wires"))
                            .displayItems((parameters, output) ->
                                    addItems(output, ModItems.WIRES, "wire"))
                            .build());

    public static final RegistryObject<CreativeModeTab> GEARS_TAB =
            CREATIVE_MODE_TABS.register("infinite_gears",
                    () -> CreativeModeTab.builder()
                            .icon(() -> getItemIcon(ModItems.GEARS, "gear", "steel"))
                            .title(Component.translatable("creativetab.infinite_gears"))
                            .displayItems((parameters, output) ->
                                    addItems(output, ModItems.GEARS, "gear"))
                            .build());

    public static final RegistryObject<CreativeModeTab> DOUBLE_PLATES_TAB =
            CREATIVE_MODE_TABS.register("infinite_double_plates",
                    () -> CreativeModeTab.builder()
                            .icon(() -> getItemIcon(ModItems.DOUBLE_PLATES, "double_plate", "steel"))
                            .title(Component.translatable("creativetab.infinite_double_plates"))
                            .displayItems((parameters, output) ->
                                    addItems(output, ModItems.DOUBLE_PLATES, "double_plate"))
                            .build());

    // ============================================================
    // BLOCK TABS
    // ============================================================

    public static final RegistryObject<CreativeModeTab> GEM_BLOCKS_TAB =
            CREATIVE_MODE_TABS.register("infinite_gem_blocks",
                    () -> CreativeModeTab.builder()
                            .icon(() -> getStorageBlockIcon(true, "ruby"))
                            .title(Component.translatable("creativetab.infinite_gem_blocks"))
                            .displayItems((parameters, output) ->
                                    addStorageBlocks(output, true))
                            .build());

    public static final RegistryObject<CreativeModeTab> STORAGE_BLOCKS_TAB =
            CREATIVE_MODE_TABS.register("infinite_storage_blocks",
                    () -> CreativeModeTab.builder()
                            .icon(() -> getStorageBlockIcon(false, "steel"))
                            .title(Component.translatable("creativetab.infinite_storage_blocks"))
                            .displayItems((parameters, output) ->
                                    addStorageBlocks(output, false))
                            .build());

    public static final RegistryObject<CreativeModeTab> RAW_STORAGE_BLOCKS_TAB =
            CREATIVE_MODE_TABS.register("infinite_raw_storage_blocks",
                    () -> CreativeModeTab.builder()
                            .icon(() -> getRawStorageBlockIcon("tin"))
                            .title(Component.translatable("creativetab.infinite_raw_storage_blocks"))
                            .displayItems((parameters, output) ->
                                    addRawStorageBlocks(output))
                            .build());

    // ============================================================
    // MISCELLANEOUS ITEM TAB
    // ============================================================

    public static final RegistryObject<CreativeModeTab> MISC_TAB =
            CREATIVE_MODE_TABS.register("infinite_misc",
                    () -> CreativeModeTab.builder()
                            .icon(() -> new ItemStack(ModItems.SILICON.get()))
                            .title(Component.translatable("creativetab.infinite_misc"))
                            .displayItems((parameters, output) -> {
                                output.accept(ModItems.SILICON.get());
                                output.accept(ModItems.COAL_COKE.get());
                            })
                            .build());

    // ============================================================
    // MISCELLANEOUS BLOCK TAB
    // ============================================================

    public static final RegistryObject<CreativeModeTab> MISC_BLOCKS_TAB =
            CREATIVE_MODE_TABS.register("infinite_misc_blocks",
                    () -> CreativeModeTab.builder()
                            .icon(() -> new ItemStack(ModBlocks.COAL_COKE_BLOCK_ITEM.get()))
                            .title(Component.translatable("creativetab.infinite_misc_blocks"))
                            .displayItems((parameters, output) ->
                                    output.accept(ModBlocks.COAL_COKE_BLOCK_ITEM.get()))
                            .build());

    /**
     * Adds enabled items from a material-form map.
     * Iterating through MATERIALS preserves the project's defined
     * material ordering instead of relying on map iteration order.
     */
    private static void addItems(CreativeModeTab.Output output, Map<String, RegistryObject<Item>> items, String form) {
        for (String material : ModItems.MATERIALS) {
            RegistryObject<Item> item = items.get(material);
            if (item == null) continue;
            if (!ModConfig.isItemEnabled(material, form)) continue;
            output.accept(item.get());
        }
    }

    /**
     * Selects an enabled item for a tab icon.
     * The preferred material is used when it exists and is enabled.
     * Otherwise, the first enabled material is selected.
     * A barrier is returned if the category has no enabled items.
     */
    private static ItemStack getItemIcon(Map<String, RegistryObject<Item>> items, String form, String preferredMaterial) {
        RegistryObject<Item> preferredItem = items.get(preferredMaterial);
        if (preferredItem != null && ModConfig.isItemEnabled(preferredMaterial, form)) return new ItemStack(preferredItem.get());
        for (String material : ModItems.MATERIALS) {
            RegistryObject<Item> item = items.get(material);
            if (item == null) continue;
            if (!ModConfig.isItemEnabled(material, form)) continue;
            return new ItemStack(item.get());
        }
        return new ItemStack(Items.BARRIER);
    }

    /**
     * Adds storage blocks to the appropriate block tab.
     * Gem storage blocks are identified by the existence of a
     * corresponding registered gem item.
     * Gem storage blocks use the gem configuration toggle.
     * Other storage blocks use the ingot configuration toggle.
     */
    private static void addStorageBlocks(CreativeModeTab.Output output, boolean gemstones) {
        for (String material : ModItems.MATERIALS) {
            RegistryObject<Item> blockItem = ModBlocks.STORAGE_BLOCK_ITEMS.get(material);
            if (blockItem == null) continue;
            boolean isGem = ModItems.GEMS.containsKey(material);
            if (isGem != gemstones) continue;
            String configForm = gemstones ? "gem" : "ingot";
            if (!ModConfig.isItemEnabled(material, configForm)) continue;
            output.accept(blockItem.get());
        }
    }

    /**
     * Selects an enabled storage block for a block tab icon.
     */
    private static ItemStack getStorageBlockIcon(boolean gemstones, String preferredMaterial) {
        RegistryObject<Item> preferredItem = ModBlocks.STORAGE_BLOCK_ITEMS.get(preferredMaterial);
        if (preferredItem != null && ModItems.GEMS.containsKey(preferredMaterial) == gemstones && ModConfig.isItemEnabled(preferredMaterial, gemstones ? "gem" : "ingot")) return new ItemStack(preferredItem.get());
        for (String material : ModItems.MATERIALS) {
            RegistryObject<Item> blockItem = ModBlocks.STORAGE_BLOCK_ITEMS.get(material);
            if (blockItem == null) continue;
            if (ModItems.GEMS.containsKey(material) != gemstones) continue;
            String configForm = gemstones ? "gem" : "ingot";
            if (!ModConfig.isItemEnabled(material, configForm)) continue;
            return new ItemStack(blockItem.get());
        }
        return new ItemStack(Items.BARRIER);
    }

    /**
     * Adds configured raw storage blocks.
     */
    private static void addRawStorageBlocks(CreativeModeTab.Output output) {
        for (String material : ModItems.MATERIALS) {
            RegistryObject<Item> blockItem = ModBlocks.RAW_STORAGE_BLOCK_ITEMS.get(material);
            if (blockItem == null) continue;
            if (!ModConfig.isItemEnabled(material, "raw")) continue;
            output.accept(blockItem.get());
        }
    }

    /**
     * Selects an enabled raw storage block for the tab icon.
     */
    private static ItemStack getRawStorageBlockIcon(String preferredMaterial) {
        RegistryObject<Item> preferredItem = ModBlocks.RAW_STORAGE_BLOCK_ITEMS.get(preferredMaterial);
        if (preferredItem != null && ModConfig.isItemEnabled(preferredMaterial, "raw")) return new ItemStack(preferredItem.get());
        for (String material : ModItems.MATERIALS) {
            RegistryObject<Item> blockItem = ModBlocks.RAW_STORAGE_BLOCK_ITEMS.get(material);
            if (blockItem == null) continue;
            if (!ModConfig.isItemEnabled(material, "raw")) continue;
            return new ItemStack(blockItem.get());
        }
        return new ItemStack(Items.BARRIER);
    }

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
