package com.luoxue.datagen;

import com.luoxue.MusicalInstruments;
import com.luoxue.block.ModBlocks;
import com.luoxue.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.data.server.recipe.RecipeJsonProvider;
import net.minecraft.data.server.recipe.ShapedRecipeJsonBuilder;
import net.minecraft.data.server.recipe.ShapelessRecipeJsonBuilder;
import net.minecraft.item.*;
import net.minecraft.recipe.RecipeSerializer;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.util.Identifier;

import java.util.List;
import java.util.function.Consumer;

public class ModRecipesProvider extends FabricRecipeProvider {

    public ModRecipesProvider(FabricDataOutput output) {
        super(output);
    }

    public static final List<ItemConvertible> RIPE = List.of(ModItems.RAWSFSEED);
    public static final List<ItemConvertible> STEEL = List.of(ModItems.STEELNUGGET);
    @Override
    public void generate(Consumer<RecipeJsonProvider> exporter) {
        offerSmelting(exporter, RIPE, RecipeCategory.FOOD, ModItems.RIPESFSEED,
                0.0f, 40,"sunflower");
        offerBlasting(exporter, STEEL, RecipeCategory.MISC, ModItems.STEELWIRE,
                0.7f, 200, "steel_wire");

        ShapelessRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.NYLON, 1)
                .input(Items.STRING)
                .criterion(hasItem(Items.STRING), conditionsFromItem(Items.STRING))
                .offerTo(exporter, new Identifier(MusicalInstruments.MOD_ID, "nylog"));

        ShapelessRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PRIN_PLANKS.asItem(),4)
                .input(ModBlocks.PRIN_LOG.asItem())
                .criterion(hasItem(ModBlocks.PRIN_LOG.asItem()), conditionsFromItem(ModBlocks.PRIN_LOG.asItem()))
                .offerTo(exporter, new Identifier(MusicalInstruments.MOD_ID, "princess_planks"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PRIN_STAIRS.asItem(),4)
                .pattern("#  ")
                .pattern("## ")
                .pattern("###")
                .input('#',ModBlocks.PRIN_PLANKS.asItem())
                .criterion(hasItem(ModBlocks.PRIN_PLANKS.asItem()), conditionsFromItem(ModBlocks.PRIN_PLANKS.asItem()))
                .offerTo(exporter, new Identifier(MusicalInstruments.MOD_ID, "princess_stairs"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PRIN_SLAB.asItem(),6)
                .pattern("###")
                .input('#',ModBlocks.PRIN_PLANKS.asItem())
                .criterion(hasItem(ModBlocks.PRIN_PLANKS.asItem()), conditionsFromItem(ModBlocks.PRIN_PLANKS.asItem()))
                .offerTo(exporter, new Identifier(MusicalInstruments.MOD_ID, "princess_slab"));
        ShapelessRecipeJsonBuilder.create(RecipeCategory.REDSTONE, ModBlocks.PRIN_BUTTON.asItem(),1)
                .input(ModBlocks.PRIN_PLANKS.asItem())
                .criterion(hasItem(ModBlocks.PRIN_PLANKS.asItem()), conditionsFromItem(ModBlocks.PRIN_PLANKS.asItem()))
                .offerTo(exporter, new Identifier(MusicalInstruments.MOD_ID, "princess_button"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.REDSTONE, ModBlocks.PRIN_PRESSURE_PLATE.asItem(),1)
                .pattern("##")
                .input('#',ModBlocks.PRIN_PLANKS.asItem())
                .criterion(hasItem(ModBlocks.PRIN_PLANKS.asItem()), conditionsFromItem(ModBlocks.PRIN_PLANKS.asItem()))
                .offerTo(exporter, new Identifier(MusicalInstruments.MOD_ID, "princess_pressure_plate"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PRIN_FENCE.asItem(),3)
                .pattern("#X#")
                .pattern("#X#")
                .input('#', ModBlocks.PRIN_PLANKS.asItem())
                .input('X', Items.STICK)
                .criterion(hasItem(ModBlocks.PRIN_PLANKS.asItem()), conditionsFromItem(ModBlocks.PRIN_PLANKS.asItem()))
                .offerTo(exporter, new Identifier(MusicalInstruments.MOD_ID, "princess_fence"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PRIN_FENCE_GATE.asItem(),1)
                .pattern("X#X")
                .pattern("X#X")
                .input('#', ModBlocks.PRIN_PLANKS.asItem())
                .input('X', Items.STICK)
                .criterion(hasItem(ModBlocks.PRIN_PLANKS.asItem()), conditionsFromItem(ModBlocks.PRIN_PLANKS.asItem()))
                .offerTo(exporter, new Identifier(MusicalInstruments.MOD_ID, "princess_fence_gate"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PRIN_DOOR.asItem(),3)
                .pattern("##")
                .pattern("##")
                .pattern("##")
                .input('#', ModBlocks.PRIN_PLANKS.asItem())
                .criterion(hasItem(ModBlocks.PRIN_PLANKS.asItem()), conditionsFromItem(ModBlocks.PRIN_PLANKS.asItem()))
                .offerTo(exporter, new Identifier(MusicalInstruments.MOD_ID, "princess_door"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PRIN_TRAPDOOR.asItem(),2)
                .pattern("###")
                .pattern("###")
                .input('#', ModBlocks.PRIN_PLANKS.asItem())
                .criterion(hasItem(ModBlocks.PRIN_PLANKS.asItem()), conditionsFromItem(ModBlocks.PRIN_PLANKS.asItem()))
                .offerTo(exporter, new Identifier(MusicalInstruments.MOD_ID, "princess_trapdoor"));

        ShapelessRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PINE_PLANKS.asItem(),4)
                .input(ModBlocks.PINE_LOG.asItem())
                .criterion(hasItem(ModBlocks.PINE_LOG.asItem()), conditionsFromItem(ModBlocks.PINE_LOG.asItem()))
                .offerTo(exporter, new Identifier(MusicalInstruments.MOD_ID, "pine_planks"));
        ShapelessRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.STEEL_INGOT,9)
                .input(ModBlocks.STEEL_BLOCK.asItem())
                .criterion(hasItem(ModItems.STEEL_INGOT), conditionsFromItem(ModItems.STEEL_INGOT))
                .offerTo(exporter, new Identifier(MusicalInstruments.MOD_ID, "steel_ingot_from_block"));
        ShapelessRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.STEELNUGGET,9)
                .input(ModItems.STEEL_INGOT)
                .criterion(hasItem(ModItems.STEEL_INGOT), conditionsFromItem(ModItems.STEEL_INGOT))
                .offerTo(exporter, new Identifier(MusicalInstruments.MOD_ID, "steel_nugget_from_ingot"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModBlocks.STEEL_BLOCK.asItem(),1)
                .pattern("###")
                .pattern("###")
                .pattern("###")
                .input('#', ModItems.STEEL_INGOT)
                .criterion(hasItem(ModItems.STEEL_INGOT), conditionsFromItem(ModItems.STEEL_INGOT))
                .offerTo(exporter, new Identifier(MusicalInstruments.MOD_ID, "steel_block_from_ingot"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.STEEL_INGOT,1)
                .pattern("###")
                .pattern("###")
                .pattern("###")
                .input('#', ModItems.STEELNUGGET)
                .criterion(hasItem(ModItems.STEEL_INGOT), conditionsFromItem(ModItems.STEEL_INGOT))
                .offerTo(exporter, new Identifier(MusicalInstruments.MOD_ID, "steel_ingot_from_nugget"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PINE_STAIRS.asItem(),4)
                .pattern("#  ")
                .pattern("## ")
                .pattern("###")
                .input('#', ModBlocks.PINE_PLANKS.asItem())
                .criterion(hasItem(ModBlocks.PINE_PLANKS.asItem()), conditionsFromItem(ModBlocks.PINE_PLANKS.asItem()))
                .offerTo(exporter, new Identifier(MusicalInstruments.MOD_ID, "pine_stairs"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModItems.PRIN_SIGN,3)
                .pattern("###")
                .pattern("###")
                .pattern(" X ")
                .input('#', ModBlocks.PRIN_PLANKS.asItem())
                .input('X', Items.STICK)
                .criterion(hasItem(ModBlocks.PRIN_PLANKS.asItem()), conditionsFromItem(ModBlocks.PRIN_PLANKS.asItem()))
                .offerTo(exporter, new Identifier(MusicalInstruments.MOD_ID, "princess_sign"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModItems.PRIN_HANGING_SIGN,6)
                .pattern("X X")
                .pattern("###")
                .pattern("###")
                .input('#', ModBlocks.PRIN_LOG.asItem())
                .input('X', Items.CHAIN)
                .criterion(hasItem(ModBlocks.PRIN_LOG.asItem()), conditionsFromItem(ModBlocks.PRIN_LOG.asItem()))
                .offerTo(exporter, new Identifier(MusicalInstruments.MOD_ID, "princess_hanging_sign"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModItems.PINE_SIGN,3)
                .pattern("###")
                .pattern("###")
                .pattern(" X ")
                .input('#', ModBlocks.PINE_PLANKS.asItem())
                .input('X', Items.STICK)
                .criterion(hasItem(ModBlocks.PINE_PLANKS.asItem()), conditionsFromItem(ModBlocks.PINE_PLANKS.asItem()))
                .offerTo(exporter, new Identifier(MusicalInstruments.MOD_ID, "pine_sign"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModItems.PINE_HANGING_SIGN,6)
                .pattern("X X")
                .pattern("###")
                .pattern("###")
                .input('#', ModBlocks.PINE_LOG.asItem())
                .input('X', Items.CHAIN)
                .criterion(hasItem(ModBlocks.PINE_LOG.asItem()), conditionsFromItem(ModBlocks.PINE_LOG.asItem()))
                .offerTo(exporter, new Identifier(MusicalInstruments.MOD_ID, "pine_hanging_sign"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PINE_SLAB.asItem(),6)
                .pattern("###")
                .input('#',ModBlocks.PINE_PLANKS.asItem())
                .criterion(hasItem(ModBlocks.PINE_PLANKS.asItem()), conditionsFromItem(ModBlocks.PINE_PLANKS.asItem()))
                .offerTo(exporter, new Identifier(MusicalInstruments.MOD_ID, "pine_slab"));
        ShapelessRecipeJsonBuilder.create(RecipeCategory.REDSTONE, ModBlocks.PINE_BUTTON.asItem(),1)
                .input(ModBlocks.PINE_PLANKS.asItem())
                .criterion(hasItem(ModBlocks.PINE_PLANKS.asItem()), conditionsFromItem(ModBlocks.PINE_PLANKS.asItem()))
                .offerTo(exporter, new Identifier(MusicalInstruments.MOD_ID, "pine_button"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.REDSTONE, ModBlocks.PINE_PRESSURE_PLATE.asItem(),1)
                .pattern("##")
                .input('#',ModBlocks.PINE_PLANKS.asItem())
                .criterion(hasItem(ModBlocks.PINE_PLANKS.asItem()), conditionsFromItem(ModBlocks.PINE_PLANKS.asItem()))
                .offerTo(exporter, new Identifier(MusicalInstruments.MOD_ID, "pine_pressure_plate"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PINE_FENCE.asItem(),3)
                .pattern("#X#")
                .pattern("#X#")
                .input('#', ModBlocks.PINE_PLANKS.asItem())
                .input('X', Items.STICK)
                .criterion(hasItem(ModBlocks.PINE_PLANKS.asItem()), conditionsFromItem(ModBlocks.PINE_PLANKS.asItem()))
                .offerTo(exporter, new Identifier(MusicalInstruments.MOD_ID, "pine_fence"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PINE_FENCE_GATE.asItem(),1)
                .pattern("X#X")
                .pattern("X#X")
                .input('#', ModBlocks.PINE_PLANKS.asItem())
                .input('X', Items.STICK)
                .criterion(hasItem(ModBlocks.PINE_PLANKS.asItem()), conditionsFromItem(ModBlocks.PINE_PLANKS.asItem()))
                .offerTo(exporter, new Identifier(MusicalInstruments.MOD_ID, "pine_fence_gate"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PINE_DOOR.asItem(),3)
                .pattern("##")
                .pattern("##")
                .pattern("##")
                .input('#', ModBlocks.PINE_PLANKS.asItem())
                .criterion(hasItem(ModBlocks.PINE_PLANKS.asItem()), conditionsFromItem(ModBlocks.PINE_PLANKS.asItem()))
                .offerTo(exporter, new Identifier(MusicalInstruments.MOD_ID, "pine_door"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PINE_TRAPDOOR.asItem(),2)
                .pattern("###")
                .pattern("###")
                .input('#', ModBlocks.PINE_PLANKS.asItem())
                .criterion(hasItem(ModBlocks.PINE_PLANKS.asItem()), conditionsFromItem(ModBlocks.PINE_PLANKS.asItem()))
                .offerTo(exporter, new Identifier(MusicalInstruments.MOD_ID, "pine_trapdoor"));

        ShapelessRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.RAWSFSEED, 8)
                .input(Items.SUNFLOWER)
                .input(Items.COBBLESTONE)
                .criterion(hasItem(Items.SUNFLOWER), conditionsFromItem(Items.SUNFLOWER))
                .offerTo(exporter, new Identifier(MusicalInstruments.MOD_ID, "raw_sunflower_seed"));
        ShapelessRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.STEEL_INGOT, 4)
                .input(Items.IRON_INGOT)
                .input(Items.IRON_INGOT)
                .input(Items.IRON_INGOT)
                .input(Items.IRON_INGOT)
                .input(Items.COAL)
                .criterion(hasItem(Items.IRON_INGOT), conditionsFromItem(Items.IRON_INGOT))
                .offerTo(exporter, new Identifier(MusicalInstruments.MOD_ID, "steel_ingot"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModBlocks.GUZHENG, 1)
                .pattern("XXX")
                .pattern("X#X")
                .pattern("XXX")
                .input('X', ModItems.NYLON)
                .input('#', ModItems.STEELWIRE)
                .criterion(hasItem(ModItems.NYLON), conditionsFromItem(ModItems.NYLON))
                .offerTo(exporter, new Identifier(MusicalInstruments.MOD_ID, "gu_zheng"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.STEEL_SWORD, 1)
                .pattern("#")
                .pattern("#")
                .pattern("X")
                .input('X', Items.STICK)
                .input('#', ModItems.STEEL_INGOT)
                .criterion(hasItem(ModItems.STEEL_INGOT), conditionsFromItem(ModItems.STEEL_INGOT))
                .offerTo(exporter, new Identifier(MusicalInstruments.MOD_ID, "steel_sword"));
        offerFoodCookingRecipe(exporter, "campfire_cooking", RecipeSerializer.CAMPFIRE_COOKING,
                40, ModItems.RAWSFSEED, ModItems.RIPESFSEED, 0.0f);
    }

}
