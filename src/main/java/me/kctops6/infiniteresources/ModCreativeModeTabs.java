
package me.kctops6.infiniteresources;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

import java.util.Map;

public class ModCreativeModeTabs {

    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, InfiniteResources.MOD_ID);

    public static final RegistryObject<CreativeModeTab> GEMS_TAB =
            CREATIVE_MODE_TABS.register(
                    "infinite_gems",
                    () -> CreativeModeTab.builder()
                            .icon(() -> new ItemStack(ModItems.GEMS.get("ruby").get()))
                            .title(Component.translatable("creativetab.infinite_gems"))
                            .displayItems((parameters, output) -> {
                                addItems(output, ModItems.GEMS, "gem");
                            })
                            .build()
            );

    public static final RegistryObject<CreativeModeTab> INGOTS_TAB =
            CREATIVE_MODE_TABS.register(
                    "infinite_ingots",
                    () -> CreativeModeTab.builder()
                            .icon(() -> new ItemStack(ModItems.INGOTS.get("steel").get()))
                            .title(Component.translatable("creativetab.infinite_ingots"))
                            .displayItems((parameters, output) -> {
                                addItems(output, ModItems.INGOTS, "ingot");
                            })
                            .build()
            );

    public static final RegistryObject<CreativeModeTab> NUGGETS_TAB =
            CREATIVE_MODE_TABS.register(
                    "infinite_nuggets",
                    () -> CreativeModeTab.builder()
                            .icon(() -> new ItemStack(ModItems.NUGGETS.get("steel").get()))
                            .title(Component.translatable("creativetab.infinite_nuggets"))
                            .displayItems((parameters, output) -> {
                                addItems(output, ModItems.NUGGETS, "nugget");
                            })
                            .build()
            );

    public static final RegistryObject<CreativeModeTab> DUSTS_TAB =
            CREATIVE_MODE_TABS.register(
                    "infinite_dusts",
                    () -> CreativeModeTab.builder()
                            .icon(() -> new ItemStack(ModItems.DUSTS.get("steel").get()))
                            .title(Component.translatable("creativetab.infinite_dusts"))
                            .displayItems((parameters, output) -> {
                                addItems(output, ModItems.DUSTS, "dust");
                            })
                            .build()
            );

    public static final RegistryObject<CreativeModeTab> PLATES_TAB =
            CREATIVE_MODE_TABS.register(
                    "infinite_plates",
                    () -> CreativeModeTab.builder()
                            .icon(() -> new ItemStack(ModItems.PLATES.get("steel").get()))
                            .title(Component.translatable("creativetab.infinite_plates"))
                            .displayItems((parameters, output) -> {
                                addItems(output, ModItems.PLATES, "plate");
                            })
                            .build()
            );

    public static final RegistryObject<CreativeModeTab> RAW_ORES_TAB =
            CREATIVE_MODE_TABS.register(
                    "infinite_raw_ores",
                    () -> CreativeModeTab.builder()
                            .icon(() -> new ItemStack(ModItems.RAW_ORES.get("tin").get()))
                            .title(Component.translatable("creativetab.infinite_raw_ores"))
                            .displayItems((parameters, output) -> {
                                addItems(output, ModItems.RAW_ORES, "raw");
                            })
                            .build()
            );

    public static final RegistryObject<CreativeModeTab> RODS_TAB =
            CREATIVE_MODE_TABS.register(
                    "infinite_rods",
                    () -> CreativeModeTab.builder()
                            .icon(() -> new ItemStack(ModItems.RODS.get("steel").get()))
                            .title(Component.translatable("creativetab.infinite_rods"))
                            .displayItems((parameters, output) -> {
                                addItems(output, ModItems.RODS, "rod");
                            })
                            .build()
            );

    public static final RegistryObject<CreativeModeTab> WIRES_TAB =
            CREATIVE_MODE_TABS.register(
                    "infinite_wires",
                    () -> CreativeModeTab.builder()
                            .icon(() -> new ItemStack(ModItems.WIRES.get("steel").get()))
                            .title(Component.translatable("creativetab.infinite_wires"))
                            .displayItems((parameters, output) -> {
                                addItems(output, ModItems.WIRES, "wire");
                            })
                            .build()
            );

    public static final RegistryObject<CreativeModeTab> GEARS_TAB =
            CREATIVE_MODE_TABS.register(
                    "infinite_gears",
                    () -> CreativeModeTab.builder()
                            .icon(() -> new ItemStack(ModItems.GEARS.get("steel").get()))
                            .title(Component.translatable("creativetab.infinite_gears"))
                            .displayItems((parameters, output) -> {
                                addItems(output, ModItems.GEARS, "gear");
                            })
                            .build()
            );

    public static final RegistryObject<CreativeModeTab> DOUBLE_PLATES_TAB =
            CREATIVE_MODE_TABS.register(
                    "infinite_double_plates",
                    () -> CreativeModeTab.builder()
                            .icon(() -> new ItemStack(ModItems.DOUBLE_PLATES.get("steel").get()))
                            .title(Component.translatable("creativetab.infinite_double_plates"))
                            .displayItems((parameters, output) -> {
                                addItems(output, ModItems.DOUBLE_PLATES, "double_plate");
                            })
                            .build()
            );

    public static final RegistryObject<CreativeModeTab> GEM_BLOCKS_TAB =
            CREATIVE_MODE_TABS.register(
                    "infinite_gem_blocks",
                    () -> CreativeModeTab.builder()
                            .icon(() -> new ItemStack(ModBlocks.STORAGE_BLOCK_ITEMS.get("ruby").get()))
                            .title(Component.translatable("creativetab.infinite_gem_blocks"))
                            .displayItems((parameters, output) -> {
                                addStorageBlocks(output, true);
                            })
                            .build()
            );

    public static final RegistryObject<CreativeModeTab> STORAGE_BLOCKS_TAB =
            CREATIVE_MODE_TABS.register(
                    "infinite_storage_blocks",
                    () -> CreativeModeTab.builder()
                            .icon(() -> new ItemStack(ModBlocks.STORAGE_BLOCK_ITEMS.get("steel").get()))
                            .title(Component.translatable("creativetab.infinite_storage_blocks"))
                            .displayItems((parameters, output) -> {
                                addStorageBlocks(output, false);
                            })
                            .build()
            );

    public static final RegistryObject<CreativeModeTab> RAW_STORAGE_BLOCKS_TAB =
            CREATIVE_MODE_TABS.register(
                    "infinite_raw_storage_blocks",
                    () -> CreativeModeTab.builder()
                            .icon(() -> new ItemStack(ModBlocks.RAW_STORAGE_BLOCK_ITEMS.get("tin").get()))
                            .title(Component.translatable("creativetab.infinite_raw_storage_blocks"))
                            .displayItems((parameters, output) -> {
                                addRawStorageBlocks(output);
                            })
                            .build()
            );

    public static final RegistryObject<CreativeModeTab> MISC_TAB =
            CREATIVE_MODE_TABS.register(
                    "infinite_misc",
                    () -> CreativeModeTab.builder()
                            .icon(() -> new ItemStack(ModItems.SILICON.get()))
                            .title(Component.translatable("creativetab.infinite_misc"))
                            .displayItems((parameters, output) -> {
                                output.accept(ModItems.SILICON.get());
                                output.accept(ModItems.COAL_COKE.get());
                            })
                            .build()
            );

    public static final RegistryObject<CreativeModeTab> MISC_BLOCKS_TAB =
            CREATIVE_MODE_TABS.register(
                    "infinite_misc_blocks",
                    () -> CreativeModeTab.builder()
                            .icon(() -> new ItemStack(ModBlocks.COAL_COKE_BLOCK_ITEM.get()))
                            .title(Component.translatable("creativetab.infinite_misc_blocks"))
                            .displayItems((parameters, output) -> {
                                output.accept(ModBlocks.COAL_COKE_BLOCK_ITEM.get());
                            })
                            .build()
            );

    private static void addItems(CreativeModeTab.Output output, Map<String, RegistryObject<Item>> items, String form) {
        for (String material : ModItems.MATERIALS) {
            if (!items.containsKey(material)) continue;
            if (!ModConfig.isItemEnabled(material, form)) continue;
            output.accept(items.get(material).get());
        }
    }

    private static void addStorageBlocks(CreativeModeTab.Output output, boolean gemstones) {
        for (String material : ModItems.MATERIALS) {
            if (!ModBlocks.STORAGE_BLOCK_ITEMS.containsKey(material)) continue;
            if (isGemstone(material) != gemstones) continue;
            String configForm = gemstones ? "gem" : "ingot";
            if (!ModConfig.isItemEnabled(material, configForm)) continue;
            output.accept(ModBlocks.STORAGE_BLOCK_ITEMS.get(material).get());
        }
    }

    private static void addRawStorageBlocks(CreativeModeTab.Output output) {
        for (String material : ModItems.MATERIALS) {
            if (!ModBlocks.RAW_STORAGE_BLOCK_ITEMS.containsKey(material)) continue;
            if (!ModConfig.isItemEnabled(material, "raw")) continue;
            output.accept(ModBlocks.RAW_STORAGE_BLOCK_ITEMS.get(material).get());
        }
    }

    private static boolean isGemstone(String material) {
        for (String gem : ModItems.MODDED_GEMS) {
            if (gem.equals(material)) return true;
        }
        return false;
    }

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
