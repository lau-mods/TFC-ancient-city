package net.claustra01.tfcancientcity.gametest;

import net.claustra01.tfcancientcity.TfcAncientCity;
import net.claustra01.tfcancientcity.registry.ModRocks;
import net.claustra01.tfcancientcity.registry.ModStructureProcessors;
import java.util.List;
import net.dries007.tfc.common.TFCCreativeTabs;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestAssertException;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.neoforged.fml.ModList;
import net.neoforged.neoforgespi.language.IModInfo;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

@GameTestHolder(TfcAncientCity.MOD_ID)
@PrefixGameTestTemplate(false)
public final class ModRegistrationGameTests {
    @GameTest(template = "empty")
    public static void serverLoadsWithOverdims(GameTestHelper helper) {
        require(ModList.get().isLoaded(TfcAncientCity.MOD_ID), "TFC Ancient City was not loaded");
        require(ModList.get().isLoaded("tfc"), "TerraFirmaCraft was not loaded");
        require(ModList.get().isLoaded("tfcoverdims"), "TFC Overdims API dependency was not loaded");
        require(ModRocks.DEEPSLATE.looseBlock().isBound(), "Loose Deepslate block was not registered");
        require(ModRocks.DEEPSLATE.looseItem().isBound(), "Loose Deepslate item was not registered");
        require(ModRocks.DEEPSLATE.brickItem().isBound(), "Deepslate Brick was not registered");
        require(ModStructureProcessors.TFC_BLOCK_REPLACEMENT.isBound(), "replacement processor was not registered");
        helper.succeed();
    }

    @GameTest(template = "empty")
    public static void metadataAndStableIds(GameTestHelper helper) {
        var modInfo = ModList.get().getModContainerById(TfcAncientCity.MOD_ID)
            .orElseThrow()
            .getModInfo();
        String version = modInfo.getVersion().toString();
        require(version.equals("0.2.0"), "Expected version 0.2.0, got " + version);
        var minecraftDependency = modInfo.getDependencies().stream()
            .filter(dependency -> dependency.getModId().equals("minecraft"))
            .findFirst()
            .orElseThrow();
        var minecraftRestrictions = minecraftDependency.getVersionRange().getRestrictions();
        require(minecraftRestrictions.size() == 1, "Minecraft dependency must have one exact restriction");
        var minecraftRestriction = minecraftRestrictions.getFirst();
        require(minecraftRestriction.getLowerBound().toString().equals("1.21.1")
            && minecraftRestriction.getUpperBound().toString().equals("1.21.1")
            && minecraftRestriction.isLowerBoundInclusive()
            && minecraftRestriction.isUpperBoundInclusive(), "Minecraft dependency must be exactly 1.21.1");
        var tfcDependency = modInfo.getDependencies().stream()
            .filter(dependency -> dependency.getModId().equals("tfc"))
            .findFirst()
            .orElseThrow();
        require(tfcDependency.getType() == IModInfo.DependencyType.REQUIRED, "TFC dependency was not required");
        require(tfcDependency.getOrdering() == IModInfo.Ordering.AFTER, "TFC dependency ordering was not AFTER");
        require(tfcDependency.getSide() == IModInfo.DependencySide.BOTH, "TFC dependency was not declared for both sides");
        var overdimsDependency = modInfo.getDependencies().stream()
            .filter(dependency -> dependency.getModId().equals("tfcoverdims"))
            .findFirst()
            .orElseThrow();
        require(overdimsDependency.getType() == IModInfo.DependencyType.REQUIRED,
            "TFC Overdims dependency was not required");
        require(overdimsDependency.getOrdering() == IModInfo.Ordering.AFTER,
            "TFC Overdims dependency ordering was not AFTER");
        require(BuiltInRegistries.BLOCK.containsKey(id("rock/loose/deepslate")), "Loose Deepslate block ID is missing");
        require(BuiltInRegistries.ITEM.containsKey(id("rock/loose/deepslate")), "Loose Deepslate item ID is missing");
        require(BuiltInRegistries.ITEM.containsKey(id("brick/deepslate")), "Deepslate Brick ID is missing");
        require(BuiltInRegistries.STRUCTURE_PROCESSOR.containsKey(id("tfc_block_replacement")), "processor ID is missing");
        helper.succeed();
    }

    @GameTest(template = "empty")
    public static void itemsAppearInTfcCreativeTabs(GameTestHelper helper) {
        CreativeModeTab.ItemDisplayParameters parameters = new CreativeModeTab.ItemDisplayParameters(
            helper.getLevel().enabledFeatures(), true, helper.getLevel().registryAccess()
        );
        CreativeModeTab natural = TFCCreativeTabs.TFC_NATURAL_BLOCKS.tab().get();
        CreativeModeTab ingredients = TFCCreativeTabs.TFC_METALS_INGREDIENTS.tab().get();
        natural.buildContents(parameters);
        ingredients.buildContents(parameters);
        require(contains(natural, ModRocks.DEEPSLATE.looseItem().get()), "Loose Deepslate is missing from the TFC natural blocks tab");
        require(contains(ingredients, ModRocks.DEEPSLATE.brickItem().get()), "Deepslate Brick is missing from the TFC metals and ingredients tab");
        require(!contains(natural, ModRocks.DEEPSLATE.brickItem().get()) && !contains(ingredients, ModRocks.DEEPSLATE.looseItem().get()),
            "Items were added to an unexpected TFC tab");
        for (Item item : List.of(ModRocks.DEEPSLATE.looseItem().get(), ModRocks.DEEPSLATE.brickItem().get())) {
            require(natural.getSearchTabDisplayItems().stream().anyMatch(stack -> stack.is(item))
                || ingredients.getSearchTabDisplayItems().stream().anyMatch(stack -> stack.is(item)), "Item is not searchable: " + item);
        }
        helper.succeed();
    }

    private static boolean contains(CreativeModeTab tab, Item item) {
        return tab.getDisplayItems().stream().anyMatch(stack -> stack.is(item));
    }

    private static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(TfcAncientCity.MOD_ID, path);
    }

    private static void require(boolean condition, String message) {
        if (!condition) {
            throw new GameTestAssertException(message);
        }
    }

    private ModRegistrationGameTests() {
    }
}
