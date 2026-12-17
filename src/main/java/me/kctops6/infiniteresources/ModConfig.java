
package me.kctops6.infiniteresources;

import me.kctops6.infiniteresources.style.GemStyle;
import me.kctops6.infiniteresources.style.NuggetStyle;
import me.kctops6.infiniteresources.style.RawOreStyle;
import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.fml.event.config.ModConfigEvent;

import java.util.HashMap;
import java.util.Map;

public class ModConfig {
    public static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();
    public static final ForgeConfigSpec SPEC;
    private static final Map<String, ForgeConfigSpec.BooleanValue> TOGGLES = new HashMap<>();
    private static final Map<String, ForgeConfigSpec.EnumValue<NuggetStyle>> NUGGET_STYLES = new HashMap<>();
    private static final Map<String, ForgeConfigSpec.EnumValue<RawOreStyle>> RAW_ORE_STYLES = new HashMap<>();
    private static final Map<String, ForgeConfigSpec.EnumValue<GemStyle>> GEM_STYLES = new HashMap<>();
    private static boolean configLoaded = false;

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

    static {
        BUILDER.comment("Infinite Resources Configuration Profile").push("materials");
        for (String material : ModItems.MATERIALS) {
            BUILDER.push(material);
            for (String form : FORMS) {
                if (!isFormRegistered(material, form)) continue;
                registerForm(material, form);
            }
            BUILDER.pop();
        }
        BUILDER.pop();
        SPEC = BUILDER.build();
    }

    private static void registerForm(String material, String form) {
        String compositeKey = material + "_" + form;
        boolean defaultValue = getDefaultValue(material, form);
        TOGGLES.put(compositeKey, BUILDER.comment("Enable or disable " + material + " " + form + ".").define(getEnableConfigName(form), defaultValue));
        if (form.equals("nugget")) NUGGET_STYLES.put(material, BUILDER.comment("Texture style for " + material + " nugget. Options: IRON, GOLD, COPPER.").defineEnum("nugget_texture_style", NuggetStyle.IRON));
        if (form.equals("raw")) RAW_ORE_STYLES.put(material, BUILDER.comment("Texture style for raw " + material + ". Options: IRON, GOLD, COPPER.").defineEnum("raw_ore_texture_style", RawOreStyle.IRON));
        if (form.equals("gem")) GEM_STYLES.put(material, BUILDER.comment("Texture silhouette layout for " + material + " gem. Options: DIAMOND, EMERALD, QUARTZ, AMETHYST, LAPIS.").defineEnum("gem_texture_style", getReasonableGemDefault(material)));
    }

    private static boolean isFormRegistered(String material, String form) {
        return switch (form) {
            case "gem" -> ModItems.GEMS.containsKey(material);
            case "ingot" -> ModItems.INGOTS.containsKey(material);
            case "nugget" -> ModItems.NUGGETS.containsKey(material);
            case "dust" -> ModItems.DUSTS.containsKey(material);
            case "plate" -> ModItems.PLATES.containsKey(material);
            case "raw" -> ModItems.RAW_ORES.containsKey(material);
            case "rod" -> ModItems.RODS.containsKey(material);
            case "wire" -> ModItems.WIRES.containsKey(material);
            case "gear" -> ModItems.GEARS.containsKey(material);
            case "double_plate" -> ModItems.DOUBLE_PLATES.containsKey(material);
            default -> false;
        };
    }

    private static String getEnableConfigName(String form) {
        return "enable_" + form;
    }

    private static boolean getDefaultValue(String material, String form) {
        if (isSulfurNiterApatiteCinnabar(material)) return !form.equals("nugget") && !form.equals("plate");
        return true;
    }

    private static boolean isSulfurNiterApatiteCinnabar(String material) {
        return material.equals("sulfur") || material.equals("niter") || material.equals("apatite") || material.equals("cinnabar");
    }

    private static GemStyle getReasonableGemDefault(String material) {
        return switch (material) {
            case "ruby", "sapphire", "peridot", "jade", "alexandrite" -> GemStyle.EMERALD;
            case "opal", "aquamarine", "citrine", "agate", "sunstone" -> GemStyle.QUARTZ;
            case "amethyst", "tanzanite", "moonstone", "iolite" -> GemStyle.AMETHYST;
            case "amber", "malachite", "jasper", "turquoise", "tigerseye" -> GemStyle.LAPIS;
            default -> GemStyle.DIAMOND;
        };
    }

    public static void onConfigLoad(final ModConfigEvent event) {
        if (event.getConfig().getSpec() == SPEC) configLoaded = true;
    }

    public static boolean isItemEnabled(String material, String form) {
        if (!configLoaded) return true;
        String compositeKey = material + "_" + form;
        ForgeConfigSpec.BooleanValue toggle = TOGGLES.get(compositeKey);
        return toggle == null || toggle.get();
    }

    public static GemStyle getGemStyle(String material) {
        if (!configLoaded || !GEM_STYLES.containsKey(material)) return GemStyle.DIAMOND;
        return GEM_STYLES.get(material).get();
    }

    public static NuggetStyle getNuggetStyle(String material) {
        if (!configLoaded || !NUGGET_STYLES.containsKey(material)) return NuggetStyle.IRON;
        return NUGGET_STYLES.get(material).get();
    }

    public static RawOreStyle getRawOreStyle(String material) {
        if (!configLoaded || !RAW_ORE_STYLES.containsKey(material)) return RawOreStyle.IRON;
        return RAW_ORE_STYLES.get(material).get();
    }
}
