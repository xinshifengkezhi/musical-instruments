package com.luoxue.datagen;

import com.luoxue.block.ModBlocks;
import com.luoxue.item.ModItemGroups;
import com.luoxue.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;

public class ModEnUsLangProvider extends FabricLanguageProvider {

    public ModEnUsLangProvider(FabricDataOutput dataOutput) {
        super(dataOutput, "en_us");
    }

    @Override
    public void generateTranslations(TranslationBuilder translationBuilder) {

        translationBuilder.add(ModItemGroups.MUSICIAL_GROUP, "musicial group");

        translationBuilder.add(ModItems.NYLON,"nylon");
        translationBuilder.add(ModItems.STEELNUGGET, "steel nuggrt");
        translationBuilder.add(ModItems.STEELWIRE, "steel wire");
        translationBuilder.add(ModItems.RAWSFSEED, "raw sunflower seed");
        translationBuilder.add(ModItems.RIPESFSEED, "ripe sunflower seed");
        translationBuilder.add(ModItems.ZHUDI, "zhu di");
        translationBuilder.add(ModItems.PRIN_SIGN, "princess sign");
        translationBuilder.add(ModItems.PRIN_HANGING_SIGN, "princess hanging sign");
        translationBuilder.add(ModItems.PINE_SIGN, "pine sign");
        translationBuilder.add(ModItems.PINE_HANGING_SIGN, "pine hanging sign");
        translationBuilder.add(ModItems.STEEL_INGOT, "steel ingot");
        translationBuilder.add(ModItems.STEEL_SWORD, "steel sword");

        translationBuilder.add(ModBlocks.GUZHENG, "gu zheng");
        translationBuilder.add(ModBlocks.STEEL_BLOCK, "steel block");

        translationBuilder.add(ModBlocks.PRIN_LOG, "princess log");
        translationBuilder.add(ModBlocks.PRIN_PLANKS, "princess planks");
        translationBuilder.add(ModBlocks.PRIN_LEAVES, "princess leaves");
        translationBuilder.add(ModBlocks.PRIN_STAIRS, "princess stairs");
        translationBuilder.add(ModBlocks.PRIN_SLAB, "princess slab");
        translationBuilder.add(ModBlocks.PRIN_BUTTON, "princess button");
        translationBuilder.add(ModBlocks.PRIN_PRESSURE_PLATE, "princess plate");
        translationBuilder.add(ModBlocks.PRIN_FENCE, "princess fence");
        translationBuilder.add(ModBlocks.PRIN_FENCE_GATE, "princess fence gate");
        translationBuilder.add(ModBlocks.PRIN_DOOR, "princess door");
        translationBuilder.add(ModBlocks.PRIN_TRAPDOOR, "princess trapdoor");
        translationBuilder.add(ModBlocks.PRIN_TREE_SAPLING, "princess tree sapling");

        translationBuilder.add(ModBlocks.PINE_LOG, "pine log");
        translationBuilder.add(ModBlocks.PINE_PLANKS, "pine planks");
        translationBuilder.add(ModBlocks.PINE_LEAVES, "pine leaves");
        translationBuilder.add(ModBlocks.PINE_STAIRS, "pine stairs");
        translationBuilder.add(ModBlocks.PINE_SLAB, "pine slab");
        translationBuilder.add(ModBlocks.PINE_BUTTON, "pine button");
        translationBuilder.add(ModBlocks.PINE_PRESSURE_PLATE, "pine plate");
        translationBuilder.add(ModBlocks.PINE_FENCE, "pine fence");
        translationBuilder.add(ModBlocks.PINE_FENCE_GATE, "pine fence gate");
        translationBuilder.add(ModBlocks.PINE_DOOR, "pine door");
        translationBuilder.add(ModBlocks.PINE_TRAPDOOR, "pine trapdoor");
        translationBuilder.add(ModBlocks.PINE_TREE_SAPLING, "pine tree sapling");

    }
}
