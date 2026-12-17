
package me.kctops6.infiniteresources;

import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, InfiniteResources.MOD_ID);

    private static final Map<String, RegistryObject<Item>> INGOT_ITEMS = new LinkedHashMap<>();
    private static final Map<String, RegistryObject<Item>> NUGGET_ITEMS = new LinkedHashMap<>();
    private static final Map<String, RegistryObject<Item>> DUST_ITEMS = new LinkedHashMap<>();
    private static final Map<String, RegistryObject<Item>> PLATE_ITEMS = new LinkedHashMap<>();
    private static final Map<String, RegistryObject<Item>> RAW_ORE_ITEMS = new LinkedHashMap<>();
    private static final Map<String, RegistryObject<Item>> GEM_ITEMS = new LinkedHashMap<>();
    private static final Map<String, RegistryObject<Item>> ROD_ITEMS = new LinkedHashMap<>();
    private static final Map<String, RegistryObject<Item>> WIRE_ITEMS = new LinkedHashMap<>();
    private static final Map<String, RegistryObject<Item>> GEAR_ITEMS = new LinkedHashMap<>();
    private static final Map<String, RegistryObject<Item>> DOUBLE_PLATE_ITEMS = new LinkedHashMap<>();

    public static final Map<String, RegistryObject<Item>> INGOTS = Collections.unmodifiableMap(INGOT_ITEMS);
    public static final Map<String, RegistryObject<Item>> NUGGETS = Collections.unmodifiableMap(NUGGET_ITEMS);
    public static final Map<String, RegistryObject<Item>> DUSTS = Collections.unmodifiableMap(DUST_ITEMS);
    public static final Map<String, RegistryObject<Item>> PLATES = Collections.unmodifiableMap(PLATE_ITEMS);
    public static final Map<String, RegistryObject<Item>> RAW_ORES = Collections.unmodifiableMap(RAW_ORE_ITEMS);
    public static final Map<String, RegistryObject<Item>> GEMS = Collections.unmodifiableMap(GEM_ITEMS);
    public static final Map<String, RegistryObject<Item>> RODS = Collections.unmodifiableMap(ROD_ITEMS);
    public static final Map<String, RegistryObject<Item>> WIRES = Collections.unmodifiableMap(WIRE_ITEMS);
    public static final Map<String, RegistryObject<Item>> GEARS = Collections.unmodifiableMap(GEAR_ITEMS);
    public static final Map<String, RegistryObject<Item>> DOUBLE_PLATES = Collections.unmodifiableMap(DOUBLE_PLATE_ITEMS);

    public static final RegistryObject<Item> COAL_COKE = ITEMS.register("coal_coke", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> SILICON = ITEMS.register("silicon", () -> new Item(new Item.Properties()));

    public static final List<String> MODDED_ORES = List.of(
            "tin",
            "lead",
            "silver",
            "nickel",
            "aluminum",
            "zinc",
            "osmium",
            "uranium",
            "platinum"
    );

    public static final List<String> ALLOYS = List.of(
            "steel",
            "brass",
            "bronze",
            "invar",
            "electrum",
            "constantan",
            "lumium",
            "signalum",
            "enderium"
    );

    public static final List<String> GEMS_WITH_NUGGETS = List.of(
            "diamond",
            "emerald",
            "lapis"
    );

    public static final List<String> OTHER_VANILLA = List.of(
            "iron",
            "gold",
            "copper",
            "obsidian",
            "coal",
            "charcoal",
            "netherite",
            "ender_pearl",
            "quartz"
    );

    public static final List<String> MODDED_GEMS = List.of(
            "ruby",
            "sapphire",
            "topaz",
            "opal",
            "aquamarine",
            "peridot",
            "garnet",
            "jade",
            "tourmaline",
            "citrine",
            "tanzanite",
            "amber",
            "malachite",
            "onyx",
            "jasper",
            "agate",
            "turquoise",
            "tigerseye",
            "moonstone",
            "sunstone",
            "morganite",
            "iolite",
            "alexandrite",
            "carnelian",
            "apatite",
            "cinnabar",
            "niter",
            "sulfur"
    );

    public static final List<String> MATERIALS = buildMaterials();
    private static final List<String> METAL_MATERIALS = buildMetalMaterials();

    static {
        registerModdedOres();
        registerAlloys();
        registerModdedGems();
        registerGemsWithNuggets();
        registerOtherVanillaMaterials();
        registerMetalForms();
    }

    private static List<String> buildMaterials() {
        Set<String> materials = new LinkedHashSet<>();
        materials.addAll(MODDED_ORES);
        materials.addAll(ALLOYS);
        materials.addAll(MODDED_GEMS);
        materials.addAll(GEMS_WITH_NUGGETS);
        materials.addAll(OTHER_VANILLA);
        return List.copyOf(materials);
    }

    private static List<String> buildMetalMaterials() {
        Set<String> materials = new LinkedHashSet<>();
        materials.addAll(MODDED_ORES);
        materials.addAll(ALLOYS);
        materials.addAll(OTHER_VANILLA);
        materials.remove("coal");
        materials.remove("charcoal");
        materials.remove("ender_pearl");
        materials.remove("quartz");
        return List.copyOf(materials);
    }

    private static void registerMaterialItem(Map<String, RegistryObject<Item>> targetMap, String material, String registryName) {
        if (targetMap.containsKey(material)) throw new IllegalStateException("Duplicate material registration: " + material + " (" + registryName + ")");
        RegistryObject<Item> item = ITEMS.register(registryName, () -> new Item(new Item.Properties()));
        targetMap.put(material, item);
    }

    private static void registerModdedOres() {
        for (String material : MODDED_ORES) {
            registerMaterialItem(INGOT_ITEMS, material, material + "_ingot");
            registerMaterialItem(NUGGET_ITEMS, material, material + "_nugget");
            registerMaterialItem(DUST_ITEMS, material, material + "_dust");
            registerMaterialItem(PLATE_ITEMS, material, material + "_plate");
            registerMaterialItem(RAW_ORE_ITEMS, material, "raw_" + material);
        }
    }

    private static void registerAlloys() {
        for (String material : ALLOYS) {
            registerMaterialItem(INGOT_ITEMS, material, material + "_ingot");
            registerMaterialItem(NUGGET_ITEMS, material, material + "_nugget");
            registerMaterialItem(DUST_ITEMS, material, material + "_dust");
            registerMaterialItem(PLATE_ITEMS, material, material + "_plate");
        }
    }

    private static void registerModdedGems() {
        for (String material : MODDED_GEMS) {
            registerMaterialItem(GEM_ITEMS, material, material + "_gem");
            registerMaterialItem(NUGGET_ITEMS, material, material + "_nugget");
            registerMaterialItem(DUST_ITEMS, material, material + "_dust");
            registerMaterialItem(PLATE_ITEMS, material, material + "_plate");
        }
    }

    private static void registerGemsWithNuggets() {
        for (String material : GEMS_WITH_NUGGETS) {
            registerMaterialItem(NUGGET_ITEMS, material, material + "_nugget");
            registerMaterialItem(DUST_ITEMS, material, material + "_dust");
            registerMaterialItem(PLATE_ITEMS, material, material + "_plate");
            registerMaterialItem(GEAR_ITEMS, material, material + "_gear");
        }
    }

    private static void registerOtherVanillaMaterials() {
        for (String material : OTHER_VANILLA) {
            registerMaterialItem(DUST_ITEMS, material, material + "_dust");
            if (!material.equals("coal") && !material.equals("charcoal") && !material.equals("ender_pearl") && !material.equals("quartz")) registerMaterialItem(PLATE_ITEMS, material, material + "_plate");
            if (material.equals("copper") || material.equals("netherite")) registerMaterialItem(NUGGET_ITEMS, material, material + "_nugget");
        }
    }

    private static void registerMetalForms() {
        for (String material : METAL_MATERIALS) {
            registerMaterialItem(ROD_ITEMS, material, material + "_rod");
            registerMaterialItem(WIRE_ITEMS, material, material + "_wire");
            registerMaterialItem(GEAR_ITEMS, material, material + "_gear");
            registerMaterialItem(DOUBLE_PLATE_ITEMS, material, "double_" + material + "_plate");
        }
    }

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
