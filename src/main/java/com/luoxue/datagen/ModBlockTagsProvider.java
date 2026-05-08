package com.luoxue.datagen;

import com.luoxue.block.ModBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.BlockTags;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagsProvider extends FabricTagProvider.BlockTagProvider {

    public ModBlockTagsProvider(FabricDataOutput output,
                                CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void configure(RegistryWrapper.WrapperLookup lookup) {
        getOrCreateTagBuilder(BlockTags.PICKAXE_MINEABLE)
                .add(ModBlocks.STEEL_BLOCK);
        getOrCreateTagBuilder(BlockTags.NEEDS_IRON_TOOL)
                .add(ModBlocks.STEEL_BLOCK);
        getOrCreateTagBuilder(BlockTags.WOODEN_FENCES)
                .add(ModBlocks.PRIN_FENCE)
                .add(ModBlocks.PINE_FENCE);
        getOrCreateTagBuilder(BlockTags.FENCE_GATES)
                .add(ModBlocks.PRIN_FENCE_GATE)
                .add(ModBlocks.PINE_FENCE_GATE);
        getOrCreateTagBuilder((BlockTags.LOGS_THAT_BURN))
                .add(ModBlocks.PRIN_PLANKS)
                .add(ModBlocks.PRIN_LOG)
                .add(ModBlocks.PRIN_LEAVES)
                .add(ModBlocks.PINE_PLANKS)
                .add(ModBlocks.PINE_LEAVES)
                .add(ModBlocks.PINE_LOG);
    }
}
