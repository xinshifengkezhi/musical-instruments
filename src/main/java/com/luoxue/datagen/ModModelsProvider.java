package com.luoxue.datagen;

import com.luoxue.block.ModBlockFamilies;
import com.luoxue.block.ModBlocks;
import com.luoxue.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.minecraft.data.client.BlockStateModelGenerator;
import net.minecraft.data.client.ItemModelGenerator;
import net.minecraft.data.client.Models;
import net.minecraft.data.family.BlockFamily;

public class ModModelsProvider extends FabricModelProvider {
    public ModModelsProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockStateModelGenerator blockStateModelGenerator) {
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.GUZHENG);
//        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.PRIN_PLANKS);
        ModBlockFamilies.getFamilies()
                .filter(BlockFamily::shouldGenerateModels)
                .forEach(family -> blockStateModelGenerator
                        .registerCubeAllModelTexturePool(family.getBaseBlock()).family(family));
        blockStateModelGenerator.registerLog(ModBlocks.PRIN_LOG).log(ModBlocks.PRIN_LOG);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.PRIN_LEAVES);
        blockStateModelGenerator.registerLog(ModBlocks.PINE_LOG).log(ModBlocks.PINE_LOG);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.PINE_LEAVES);
        blockStateModelGenerator.registerTintableCross(ModBlocks.PRIN_TREE_SAPLING,
                BlockStateModelGenerator.TintType.NOT_TINTED);
        blockStateModelGenerator.registerTintableCross(ModBlocks.PINE_TREE_SAPLING,
                BlockStateModelGenerator.TintType.NOT_TINTED);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.STEEL_BLOCK);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.PRIN_WALL_HANGING_SIGN);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.PRIN_HANGING_SIGN);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.PINE_WALL_HANGING_SIGN);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.PINE_HANGING_SIGN);
    }

    @Override
    public void generateItemModels(ItemModelGenerator itemModelGenerator) {
        itemModelGenerator.register(ModItems.NYLON, Models.GENERATED);
        itemModelGenerator.register(ModItems.STEELNUGGET, Models.GENERATED);
        itemModelGenerator.register(ModItems.STEELWIRE, Models.GENERATED);
        itemModelGenerator.register(ModItems.RAWSFSEED, Models.GENERATED);
        itemModelGenerator.register(ModItems.RIPESFSEED, Models.GENERATED);
        itemModelGenerator.register(ModItems.ZHUDI, Models.GENERATED);
        itemModelGenerator.register(ModItems.PRIN_HANGING_SIGN, Models.GENERATED);
        itemModelGenerator.register(ModItems.PINE_HANGING_SIGN, Models.GENERATED);
        itemModelGenerator.register(ModItems.STEEL_INGOT, Models.GENERATED);

        itemModelGenerator.register(ModItems.STEEL_SWORD, Models.HANDHELD);
    }
}
