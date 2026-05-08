package com.luoxue.item;

import com.luoxue.MusicalInstruments;
import com.luoxue.block.ModBlocks;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class ModItemGroups {
    public static final RegistryKey<ItemGroup> MUSICIAL_GROUP = register("musicial_group");

    private static RegistryKey<ItemGroup> register(String id){
        return RegistryKey.of(RegistryKeys.ITEM_GROUP,
                new Identifier(MusicalInstruments.MOD_ID, id));
    }

    public static void registerGroups(){
        Registry.register(
                Registries.ITEM_GROUP,
                MUSICIAL_GROUP,
                ItemGroup.create(ItemGroup.Row.TOP, 7)
                        .displayName(Text.translatable("itemGroup.musicial_group"))
                        .icon(() -> new ItemStack(ModItems.ZHUDI))
                        .entries((displayContext, entries) -> {
                            entries.add(ModItems.ZHUDI);
                            entries.add(ModBlocks.GUZHENG);
                            entries.add(ModBlocks.PRIN_PLANKS);
                            entries.add(ModItems.NYLON);
                            entries.add(ModItems.STEELNUGGET);
                            entries.add(ModItems.STEELWIRE);
                            entries.add(ModItems.RAWSFSEED);
                            entries.add(ModItems.RIPESFSEED);
                            entries.add(ModBlocks.PRIN_STAIRS);
                            entries.add(ModBlocks.PRIN_SLAB);
                            entries.add(ModBlocks.PRIN_BUTTON);
                            entries.add(ModBlocks.PRIN_PRESSURE_PLATE);
                            entries.add(ModBlocks.PRIN_FENCE);
                            entries.add(ModBlocks.PRIN_FENCE_GATE);
                            entries.add(ModBlocks.PRIN_DOOR);
                            entries.add(ModBlocks.PRIN_TRAPDOOR);
                            entries.add(ModBlocks.PINE_PLANKS);
                            entries.add(ModBlocks.PINE_STAIRS);
                            entries.add(ModBlocks.PINE_SLAB);
                            entries.add(ModBlocks.PINE_BUTTON);
                            entries.add(ModBlocks.PINE_PRESSURE_PLATE);
                            entries.add(ModBlocks.PINE_FENCE);
                            entries.add(ModBlocks.PINE_FENCE_GATE);
                            entries.add(ModBlocks.PINE_DOOR);
                            entries.add(ModBlocks.PINE_TRAPDOOR);
                            entries.add(ModBlocks.PRIN_LOG);
                            entries.add(ModBlocks.PRIN_LEAVES);
                            entries.add(ModBlocks.PINE_LOG);
                            entries.add(ModBlocks.PINE_LEAVES);
                            entries.add(ModItems.PRIN_SIGN);
                            entries.add(ModItems.PRIN_HANGING_SIGN);
                            entries.add(ModItems.PINE_SIGN);
                            entries.add(ModItems.PINE_HANGING_SIGN);
                            entries.add(ModBlocks.PRIN_TREE_SAPLING);
                            entries.add(ModBlocks.PINE_TREE_SAPLING);
                            entries.add(ModBlocks.STEEL_BLOCK);
                            entries.add(ModItems.STEEL_INGOT);
                            entries.add(ModItems.STEEL_SWORD);
                        }).build());
    }

}
