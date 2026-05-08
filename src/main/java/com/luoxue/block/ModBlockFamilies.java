package com.luoxue.block;

import com.google.common.collect.Maps;
import net.minecraft.block.Block;
import net.minecraft.data.family.BlockFamily;
import net.minecraft.registry.Registries;

import java.util.Map;
import java.util.stream.Stream;

public class ModBlockFamilies {


    private static final Map<Block, BlockFamily> BASE_BLOCKS_TO_FAMILIES = Maps.newHashMap();

    public static final BlockFamily PRINCESS = register(ModBlocks.PRIN_PLANKS)
            .stairs(ModBlocks.PRIN_STAIRS)
            .slab(ModBlocks.PRIN_SLAB)
            .button(ModBlocks.PRIN_BUTTON)
            .pressurePlate(ModBlocks.PRIN_PRESSURE_PLATE)
            .fence(ModBlocks.PRIN_FENCE)
            .fenceGate(ModBlocks.PRIN_FENCE_GATE)
            .door(ModBlocks.PRIN_DOOR)
            .trapdoor(ModBlocks.PRIN_TRAPDOOR)
            .sign(ModBlocks.PRIN_SIGN, ModBlocks.PRIN_WALL_SIGN)
            .group("wooden")
            .unlockCriterionName("has_planks")
            .build();

    public static final BlockFamily PINE = register(ModBlocks.PINE_PLANKS)
            .stairs(ModBlocks.PINE_STAIRS)
            .slab(ModBlocks.PINE_SLAB)
            .button(ModBlocks.PINE_BUTTON)
            .pressurePlate(ModBlocks.PINE_PRESSURE_PLATE)
            .fence(ModBlocks.PINE_FENCE)
            .fenceGate(ModBlocks.PINE_FENCE_GATE)
            .door(ModBlocks.PINE_DOOR)
            .trapdoor(ModBlocks.PINE_TRAPDOOR)
            .sign(ModBlocks.PINE_SIGN, ModBlocks.PINE_WALL_SIGN)
            .group("wooden")
            .unlockCriterionName("has_planks")
            .build();

    public static BlockFamily.Builder register(Block baseBlock) {
        BlockFamily.Builder builder = new BlockFamily.Builder(baseBlock);
        BlockFamily blockFamily = (BlockFamily)BASE_BLOCKS_TO_FAMILIES.put(baseBlock, builder.build());
        if (blockFamily != null) {
            throw new IllegalStateException("Duplicate family definition for " + Registries.BLOCK.getId(baseBlock));
        } else {
            return builder;
        }
    }

    public static Stream<BlockFamily> getFamilies() {
        return BASE_BLOCKS_TO_FAMILIES.values().stream();
    }


}
