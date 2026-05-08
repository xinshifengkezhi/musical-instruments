package com.luoxue.world;

import com.luoxue.MusicalInstruments;
import com.luoxue.block.ModBlocks;
import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.intprovider.ConstantIntProvider;
import net.minecraft.world.gen.feature.ConfiguredFeature;
import net.minecraft.world.gen.feature.ConfiguredFeatures;
import net.minecraft.world.gen.feature.Feature;
import net.minecraft.world.gen.feature.TreeFeatureConfig;
import net.minecraft.world.gen.feature.size.TwoLayersFeatureSize;
import net.minecraft.world.gen.foliage.BlobFoliagePlacer;
import net.minecraft.world.gen.stateprovider.BlockStateProvider;
import net.minecraft.world.gen.trunk.StraightTrunkPlacer;

public class ModConfiguredFeatures {

    public static final RegistryKey<ConfiguredFeature<?, ?>> PRIN_TREE_KEY = of("princess_tree");
    public static final RegistryKey<ConfiguredFeature<?, ?>> PINE_TREE_KEY = of("pine_tree");

    public static void bootstrap(Registerable<ConfiguredFeature<?, ?>> featureRegisterable){
        ConfiguredFeatures.register(featureRegisterable, PRIN_TREE_KEY, Feature.TREE,
                new TreeFeatureConfig.Builder(
                        BlockStateProvider.of(ModBlocks.PRIN_LOG),
                        new StraightTrunkPlacer(6, 4, 2),
                        BlockStateProvider.of(ModBlocks.PRIN_LEAVES),
                        new BlobFoliagePlacer(ConstantIntProvider.create(4), ConstantIntProvider.create(3), 3),
                        new TwoLayersFeatureSize(1, 0, 2)
                ).build());
        ConfiguredFeatures.register(featureRegisterable, PINE_TREE_KEY, Feature.TREE,
                new TreeFeatureConfig.Builder(
                        BlockStateProvider.of(ModBlocks.PINE_LOG),
                        new StraightTrunkPlacer(7, 3, 2),
                        BlockStateProvider.of(ModBlocks.PINE_LEAVES),
                        new BlobFoliagePlacer(ConstantIntProvider.create(6), ConstantIntProvider.create(2), 3),
                        new TwoLayersFeatureSize(1, 0, 2)
                        ).build());
    }

    public static RegistryKey<ConfiguredFeature<?, ?>> of(String id){
        return RegistryKey.of(RegistryKeys.CONFIGURED_FEATURE, new Identifier(MusicalInstruments.MOD_ID, id));
    }

}
