package com.luoxue.world;

import com.luoxue.MusicalInstruments;
import com.luoxue.block.ModBlocks;
import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryEntryLookup;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.world.gen.feature.ConfiguredFeature;
import net.minecraft.world.gen.feature.PlacedFeature;
import net.minecraft.world.gen.feature.PlacedFeatures;
import net.minecraft.world.gen.feature.VegetationPlacedFeatures;

public class ModPlacedFeatures {

    public static final RegistryKey<PlacedFeature> PRIN_TREE_PLACED_KEY = of("princess_tree_placed");
    public static final RegistryKey<PlacedFeature> PINE_TREE_PLACED_KEY = of("pine_tree_placed");

    public static void bootstrap(Registerable<PlacedFeature> featureRegistryKey){
        RegistryEntryLookup<ConfiguredFeature<?, ?>> registryEntryLookup =
                featureRegistryKey.getRegistryLookup(RegistryKeys.CONFIGURED_FEATURE);
        PlacedFeatures.register(featureRegistryKey, PRIN_TREE_PLACED_KEY,
                registryEntryLookup.getOrThrow(ModConfiguredFeatures.PRIN_TREE_KEY),
                VegetationPlacedFeatures.treeModifiersWithWouldSurvive(
                        PlacedFeatures.createCountExtraModifier(1, 0.1f, 1),
                        ModBlocks.PRIN_TREE_SAPLING
                ));
        PlacedFeatures.register(featureRegistryKey, PINE_TREE_PLACED_KEY,
                registryEntryLookup.getOrThrow(ModConfiguredFeatures.PINE_TREE_KEY),
                VegetationPlacedFeatures.treeModifiersWithWouldSurvive(
                        PlacedFeatures.createCountExtraModifier(1, 0.1f, 1),
                        ModBlocks.PINE_TREE_SAPLING
                ));
    }

    public static RegistryKey<PlacedFeature> of(String id){
        return RegistryKey.of(RegistryKeys.PLACED_FEATURE, new Identifier(MusicalInstruments.MOD_ID, id));
    }

}
