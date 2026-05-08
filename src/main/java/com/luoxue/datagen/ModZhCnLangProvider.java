package com.luoxue.datagen;

import com.luoxue.block.ModBlocks;
import com.luoxue.item.ModItemGroups;
import com.luoxue.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;

public class ModZhCnLangProvider extends FabricLanguageProvider {

    public ModZhCnLangProvider(FabricDataOutput dataOutput) {
        super(dataOutput, "zh_cn");
    }

    @Override
    public void generateTranslations(TranslationBuilder translationBuilder) {

        translationBuilder.add(ModItemGroups.MUSICIAL_GROUP, "乐器");

        translationBuilder.add(ModItems.NYLON,"尼龙");
        translationBuilder.add(ModItems.STEELNUGGET, "钢粒");
        translationBuilder.add(ModItems.STEELWIRE, "钢丝");
        translationBuilder.add(ModItems.RAWSFSEED, "生向日葵籽");
        translationBuilder.add(ModItems.RIPESFSEED, "熟向日葵籽");
        translationBuilder.add(ModItems.ZHUDI, "竹笛");
        translationBuilder.add(ModItems.PRIN_SIGN, "泡桐告示牌");
        translationBuilder.add(ModItems.PRIN_HANGING_SIGN, "泡桐悬挂告示牌");
        translationBuilder.add(ModItems.PINE_SIGN, "松木告示牌");
        translationBuilder.add(ModItems.PINE_HANGING_SIGN, "松木悬挂告示牌");
        translationBuilder.add(ModItems.STEEL_INGOT, "钢锭");
        translationBuilder.add(ModItems.STEEL_SWORD, "钢剑");

        translationBuilder.add(ModBlocks.GUZHENG, "古筝");
        translationBuilder.add(ModBlocks.STEEL_BLOCK, "钢块");

        translationBuilder.add(ModBlocks.PRIN_LOG, "泡桐原木");
        translationBuilder.add(ModBlocks.PRIN_PLANKS, "泡桐木板");
        translationBuilder.add(ModBlocks.PRIN_LEAVES, "泡桐树叶");
        translationBuilder.add(ModBlocks.PRIN_STAIRS, "泡桐楼梯");
        translationBuilder.add(ModBlocks.PRIN_SLAB, "泡桐台阶");
        translationBuilder.add(ModBlocks.PRIN_BUTTON, "泡桐按钮");
        translationBuilder.add(ModBlocks.PRIN_PRESSURE_PLATE, "泡桐压力板");
        translationBuilder.add(ModBlocks.PRIN_FENCE, "泡桐栅栏");
        translationBuilder.add(ModBlocks.PRIN_FENCE_GATE, "泡桐栅栏门");
        translationBuilder.add(ModBlocks.PRIN_DOOR, "泡桐门");
        translationBuilder.add(ModBlocks.PRIN_TRAPDOOR, "泡桐活板门");
        translationBuilder.add(ModBlocks.PRIN_TREE_SAPLING, "泡桐树苗");

        translationBuilder.add(ModBlocks.PINE_LOG, "松木原木");
        translationBuilder.add(ModBlocks.PINE_PLANKS, "松木木板");
        translationBuilder.add(ModBlocks.PINE_LEAVES, "松树叶");
        translationBuilder.add(ModBlocks.PINE_STAIRS, "松木楼梯");
        translationBuilder.add(ModBlocks.PINE_SLAB, "松木台阶");
        translationBuilder.add(ModBlocks.PINE_BUTTON, "松木按钮");
        translationBuilder.add(ModBlocks.PINE_PRESSURE_PLATE, "松木压力板");
        translationBuilder.add(ModBlocks.PINE_FENCE, "松木栅栏");
        translationBuilder.add(ModBlocks.PINE_FENCE_GATE, "松木栅栏门");
        translationBuilder.add(ModBlocks.PINE_DOOR, "松木门");
        translationBuilder.add(ModBlocks.PINE_TRAPDOOR, "松木活板门");
        translationBuilder.add(ModBlocks.PINE_TREE_SAPLING, "松木树苗");

    }
}
