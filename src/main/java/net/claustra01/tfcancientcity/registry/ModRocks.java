package net.claustra01.tfcancientcity.registry;

import net.claustra01.tfcancientcity.block.DeepslateLooseRockBlock;

import net.claustra01.tfcoverdims.api.rock.TfcRockApi;
import net.claustra01.tfcoverdims.api.rock.TfcRockNaming;
import net.claustra01.tfcoverdims.api.rock.TfcRockSet;
import net.claustra01.tfcoverdims.api.rock.TfcRockSpec;
import net.dries007.tfc.common.blocks.rock.Rock;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.material.MapColor;

public final class ModRocks {
    public static final TfcRockSet<DeepslateLooseRockBlock> DEEPSLATE = TfcRockApi.register(
        ModRegistries.BLOCKS,
        ModRegistries.ITEMS,
        TfcRockSpec.builder("deepslate", Rock.SLATE, DeepslateLooseRockBlock::new)
            .naming(TfcRockNaming.TFC)
            .mapColor(MapColor.DEEPSLATE)
            .existingBlock(Rock.BlockType.RAW, Blocks.DEEPSLATE)
            .existingBlock(Rock.BlockType.COBBLE, Blocks.COBBLED_DEEPSLATE)
            .existingBlock(Rock.BlockType.SMOOTH, Blocks.POLISHED_DEEPSLATE)
            .existingBlock(Rock.BlockType.BRICKS, Blocks.DEEPSLATE_BRICKS)
            .existingBlock(Rock.BlockType.CRACKED_BRICKS, Blocks.CRACKED_DEEPSLATE_BRICKS)
            .existingBlock(Rock.BlockType.CHISELED, Blocks.CHISELED_DEEPSLATE)
            .withLooseRock()
            .withBrickItem()
            .build()
    );

    private ModRocks() {
    }

    public static void init() {
    }
}
