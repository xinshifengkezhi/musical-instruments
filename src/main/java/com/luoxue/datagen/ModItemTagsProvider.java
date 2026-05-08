package com.luoxue.datagen;

import com.luoxue.block.ModBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.ItemTags;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModItemTagsProvider extends FabricTagProvider.ItemTagProvider {

    public ModItemTagsProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> completableFuture) {
        super(output, completableFuture);
    }

    @Override
    protected void configure(RegistryWrapper.WrapperLookup lookup) {
        getOrCreateTagBuilder(ItemTags.PLANKS)
                .add(ModBlocks.PRIN_PLANKS.asItem())
                .add(ModBlocks.PINE_PLANKS.asItem());
        getOrCreateTagBuilder(ItemTags.LOGS)
                .add(ModBlocks.PRIN_LOG.asItem())
                .add(ModBlocks.PINE_LOG.asItem());
        getOrCreateTagBuilder(ItemTags.LEAVES)
                .add(ModBlocks.PRIN_LEAVES.asItem())
                .add(ModBlocks.PINE_LEAVES.asItem());
        getOrCreateTagBuilder(ItemTags.LOGS_THAT_BURN)
                .add(ModBlocks.PRIN_PLANKS.asItem())
                .add(ModBlocks.PRIN_LOG.asItem())
                .add(ModBlocks.PRIN_LEAVES.asItem())
                .add(ModBlocks.PINE_PLANKS.asItem())
                .add(ModBlocks.PINE_LEAVES.asItem())
                .add(ModBlocks.PINE_LOG.asItem());
    }
}
