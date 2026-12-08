package net.claustra01.tfcancientcity.datagen;

import java.util.List;

import net.claustra01.tfcoverdims.api.datagen.TfcDataGenerator;
import net.claustra01.tfcoverdims.api.datagen.TfcRockDataOptions;
import net.claustra01.tfcoverdims.api.datagen.TfcRockDataOptions.CraftingRule;
import net.claustra01.tfcancientcity.TfcAncientCity;
import net.claustra01.tfcancientcity.registry.ModRocks;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.data.event.GatherDataEvent;

public final class TfcAncientCityData {
    private static final List<String> DISABLED_VANILLA_RECIPES = List.of(
        "chiseled_deepslate",
        "chiseled_deepslate_from_cobbled_deepslate_stonecutting",
        "cobbled_deepslate_slab_from_cobbled_deepslate_stonecutting",
        "cobbled_deepslate_stairs_from_cobbled_deepslate_stonecutting",
        "cobbled_deepslate_wall_from_cobbled_deepslate_stonecutting",
        "cracked_deepslate_bricks",
        "cracked_deepslate_tiles",
        "deepslate",
        "deepslate_brick_slab_from_cobbled_deepslate_stonecutting",
        "deepslate_brick_slab_from_deepslate_bricks_stonecutting",
        "deepslate_brick_slab_from_polished_deepslate_stonecutting",
        "deepslate_brick_stairs_from_cobbled_deepslate_stonecutting",
        "deepslate_brick_stairs_from_deepslate_bricks_stonecutting",
        "deepslate_brick_stairs_from_polished_deepslate_stonecutting",
        "deepslate_brick_wall_from_cobbled_deepslate_stonecutting",
        "deepslate_brick_wall_from_deepslate_bricks_stonecutting",
        "deepslate_brick_wall_from_polished_deepslate_stonecutting",
        "deepslate_bricks",
        "deepslate_bricks_from_cobbled_deepslate_stonecutting",
        "deepslate_bricks_from_polished_deepslate_stonecutting",
        "deepslate_tile_slab_from_cobbled_deepslate_stonecutting",
        "deepslate_tile_slab_from_deepslate_bricks_stonecutting",
        "deepslate_tile_slab_from_deepslate_tiles_stonecutting",
        "deepslate_tile_slab_from_polished_deepslate_stonecutting",
        "deepslate_tile_stairs_from_cobbled_deepslate_stonecutting",
        "deepslate_tile_stairs_from_deepslate_bricks_stonecutting",
        "deepslate_tile_stairs_from_deepslate_tiles_stonecutting",
        "deepslate_tile_stairs_from_polished_deepslate_stonecutting",
        "deepslate_tile_wall_from_cobbled_deepslate_stonecutting",
        "deepslate_tile_wall_from_deepslate_bricks_stonecutting",
        "deepslate_tile_wall_from_deepslate_tiles_stonecutting",
        "deepslate_tile_wall_from_polished_deepslate_stonecutting",
        "deepslate_tiles_from_cobbled_deepslate_stonecutting",
        "deepslate_tiles_from_deepslate_bricks_stonecutting",
        "deepslate_tiles_from_polished_deepslate_stonecutting",
        "polished_deepslate",
        "polished_deepslate_from_cobbled_deepslate_stonecutting",
        "polished_deepslate_slab_from_cobbled_deepslate_stonecutting",
        "polished_deepslate_slab_from_polished_deepslate_stonecutting",
        "polished_deepslate_stairs_from_cobbled_deepslate_stonecutting",
        "polished_deepslate_stairs_from_polished_deepslate_stonecutting",
        "polished_deepslate_wall_from_cobbled_deepslate_stonecutting",
        "polished_deepslate_wall_from_polished_deepslate_stonecutting"
    );

    private TfcAncientCityData() {
    }

    public static void gather(GatherDataEvent event) {
        if (!event.getMods().contains(TfcAncientCity.MOD_ID)) {
            return;
        }
        TfcDataGenerator.forMod(TfcAncientCity.MOD_ID)
            .rock(ModRocks.DEEPSLATE, TfcRockDataOptions.builder()
                .onlyRules(
                    CraftingRule.LOOSE_COMPRESSION,
                    CraftingRule.BRICK_CHISELING,
                    CraftingRule.BRICKS_MORTAR,
                    CraftingRule.CRACKED_BRICKS_HAMMERING,
                    CraftingRule.SMOOTH_CHISELING,
                    CraftingRule.CHISELED_BRICKS_CHISELING,
                    CraftingRule.IN_WORLD_CHISEL
                )
                .rawDropsLoose(false)
                .collapse(false)
                .build())
            .disableRecipes(DISABLED_VANILLA_RECIPES.stream()
                .map(ResourceLocation::withDefaultNamespace)
                .toArray(ResourceLocation[]::new))
            .register(event);
    }
}
