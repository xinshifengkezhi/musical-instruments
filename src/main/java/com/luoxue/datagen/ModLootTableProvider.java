package com.luoxue.datagen;

import com.luoxue.block.ModBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;
import net.minecraft.block.Block;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.item.Item;
import net.minecraft.loot.LootTable;
import net.minecraft.loot.entry.ItemEntry;
import net.minecraft.loot.entry.LootPoolEntry;
import net.minecraft.loot.function.ApplyBonusLootFunction;
import net.minecraft.loot.function.SetCountLootFunction;
import net.minecraft.loot.provider.number.UniformLootNumberProvider;

public class ModLootTableProvider extends FabricBlockLootTableProvider {
    public ModLootTableProvider(FabricDataOutput dataOutput) {
        super(dataOutput);
    }

    @Override
    public void generate() {
        addDrop(ModBlocks.GUZHENG);

        addDrop(ModBlocks.PRIN_LOG);
        addDrop(ModBlocks.PRIN_PLANKS);
        addDrop(ModBlocks.PRIN_SLAB, slabDrops(ModBlocks.PRIN_SLAB));
        addDrop(ModBlocks.PRIN_BUTTON);
        addDrop(ModBlocks.PRIN_PRESSURE_PLATE);
        addDrop(ModBlocks.PRIN_FENCE);
        addDrop(ModBlocks.PRIN_FENCE_GATE);
        addDrop(ModBlocks.PRIN_STAIRS);
        addDrop(ModBlocks.PRIN_DOOR, doorDrops(ModBlocks.PRIN_DOOR));
        addDrop(ModBlocks.PRIN_TRAPDOOR);

        addDrop(ModBlocks.PINE_LOG);
        addDrop(ModBlocks.PINE_PLANKS);
        addDrop(ModBlocks.PINE_SLAB, slabDrops(ModBlocks.PINE_SLAB));
        addDrop(ModBlocks.PINE_BUTTON);
        addDrop(ModBlocks.PINE_PRESSURE_PLATE);
        addDrop(ModBlocks.PINE_FENCE);
        addDrop(ModBlocks.PINE_FENCE_GATE);
        addDrop(ModBlocks.PINE_STAIRS);
        addDrop(ModBlocks.PINE_DOOR, doorDrops(ModBlocks.PINE_DOOR));
        addDrop(ModBlocks.PINE_TRAPDOOR);
        addDrop(ModBlocks.PRIN_TREE_SAPLING);
        addDrop(ModBlocks.PINE_TREE_SAPLING);
        addDrop(ModBlocks.PINE_SIGN);
        addDrop(ModBlocks.PRIN_SIGN);
        addDrop(ModBlocks.PINE_WALL_SIGN);
        addDrop(ModBlocks.PINE_WALL_HANGING_SIGN);
        addDrop(ModBlocks.PRIN_WALL_SIGN);
        addDrop(ModBlocks.PRIN_WALL_HANGING_SIGN);
        addDrop(ModBlocks.PINE_HANGING_SIGN);
        addDrop(ModBlocks.PRIN_HANGING_SIGN);
        addDrop(ModBlocks.STEEL_BLOCK);
    }

    public LootTable.Builder likeCopperOreDrops(Block drop, Item item, int min, int max){
        return dropsWithSilkTouch(
                drop,
                (LootPoolEntry.Builder<?>)this.applyExplosionDecay(
                        drop,
                        ItemEntry.builder(item)
                                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(min, max)))
                                .apply(ApplyBonusLootFunction.oreDrops(Enchantments.FORTUNE))
                )
        );
    }
}
