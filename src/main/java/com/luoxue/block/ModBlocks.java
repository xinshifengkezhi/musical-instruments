package com.luoxue.block;

import com.luoxue.MusicalInstruments;
import com.luoxue.world.tree.PineTreeGenerator;
import com.luoxue.world.tree.PrincessTreeGenerator;
import com.terraformersmc.terraform.sign.block.TerraformHangingSignBlock;
import com.terraformersmc.terraform.sign.block.TerraformSignBlock;
import com.terraformersmc.terraform.sign.block.TerraformWallHangingSignBlock;
import com.terraformersmc.terraform.sign.block.TerraformWallSignBlock;
import net.minecraft.block.*;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModBlocks {

    public static final Block GUZHENG = register("music_instruments/gu_zheng",
            new Block(AbstractBlock.Settings.create().strength(0.2f, 0.2f)));
    public static final Block STEEL_BLOCK = register("material/steel_block",
            new Block(AbstractBlock.Settings.copy(Blocks.IRON_BLOCK)));

    public static final Block PRIN_LOG = register("material/princess_log",
            new PillarBlock(AbstractBlock.Settings.copy(Blocks.OAK_LOG)));
    public static final Block PRIN_PLANKS = register("material/princess_planks",
            new Block(AbstractBlock.Settings.copy(Blocks.OAK_PLANKS)));
    public static final Block PRIN_LEAVES = register("material/princess_leaves",
            new PillarBlock(AbstractBlock.Settings.copy(Blocks.OAK_LEAVES).nonOpaque()));
    public static final Block PRIN_STAIRS = register("material/princess_stairs",
            new StairsBlock(PRIN_PLANKS.getDefaultState(), AbstractBlock.Settings.copy(PRIN_PLANKS)));
    public static final Block PRIN_SLAB = register("material/princess_slab",
            new SlabBlock(AbstractBlock.Settings.copy(PRIN_PLANKS)));
    public static final Block PRIN_BUTTON = register("material/princess_button",
            new ButtonBlock(AbstractBlock.Settings.copy(PRIN_PLANKS), BlockSetType.OAK,
                    60, true));
    public static final Block PRIN_PRESSURE_PLATE = register("material/princess_pressure_plate",
            new PressurePlateBlock(PressurePlateBlock.ActivationRule.EVERYTHING,
                    AbstractBlock.Settings.copy(PRIN_PLANKS), BlockSetType.OAK));
    public static final Block PRIN_FENCE = register("material/princess_fence",
            new FenceBlock(AbstractBlock.Settings.copy(PRIN_PLANKS)));
    public static final Block PRIN_FENCE_GATE = register("material/princess_fence_gate",
            new FenceGateBlock(AbstractBlock.Settings.copy(PRIN_PLANKS), WoodType.OAK));
    public static final Block PRIN_DOOR = register("material/princess_door",
            new DoorBlock(AbstractBlock.Settings.copy(PRIN_PLANKS), BlockSetType.OAK));
    public static final Block PRIN_TRAPDOOR = register("material/princess_trapdoor",
            new TrapdoorBlock(AbstractBlock.Settings.copy(PRIN_PLANKS), BlockSetType.OAK));

    public static final Block PINE_LOG = register("material/pine_log",
            new PillarBlock(AbstractBlock.Settings.copy(Blocks.OAK_LOG)));
    public static final Block PINE_PLANKS = register("material/pine_planks",
            new Block(AbstractBlock.Settings.copy(Blocks.OAK_PLANKS)));
    public static final Block PINE_LEAVES = register("material/pine_leaves",
            new PillarBlock(AbstractBlock.Settings.copy(Blocks.OAK_LEAVES).nonOpaque()));
    public static final Block PINE_STAIRS = register("material/pine_stairs",
            new StairsBlock(PINE_PLANKS.getDefaultState(), AbstractBlock.Settings.copy(PINE_PLANKS)));
    public static final Block PINE_SLAB = register("material/pine_slab",
            new SlabBlock(AbstractBlock.Settings.copy(PINE_PLANKS)));
    public static final Block PINE_BUTTON = register("material/pine_button",
            new ButtonBlock(AbstractBlock.Settings.copy(PINE_PLANKS), BlockSetType.OAK,
                    60, true));
    public static final Block PINE_PRESSURE_PLATE = register("material/pine_pressure_plate",
            new PressurePlateBlock(PressurePlateBlock.ActivationRule.EVERYTHING,
                    AbstractBlock.Settings.copy(PINE_PLANKS), BlockSetType.OAK));
    public static final Block PINE_FENCE = register("material/pine_fence",
            new FenceBlock(AbstractBlock.Settings.copy(PINE_PLANKS)));
    public static final Block PINE_FENCE_GATE = register("material/pine_fence_gate",
            new FenceGateBlock(AbstractBlock.Settings.copy(PINE_PLANKS), WoodType.OAK));
    public static final Block PINE_DOOR = register("material/pine_door",
            new DoorBlock(AbstractBlock.Settings.copy(PINE_PLANKS).nonOpaque(), BlockSetType.OAK));
    public static final Block PINE_TRAPDOOR = register("material/pine_trapdoor",
            new TrapdoorBlock(AbstractBlock.Settings.copy(PINE_PLANKS).nonOpaque(), BlockSetType.OAK));

    public static final Identifier PRIN_SIGN_TEXTURE = new Identifier(MusicalInstruments.MOD_ID,"entity/signs/princess");
    public static final Identifier PRIN_HANGING_SIGN_TEXTURE = new Identifier(MusicalInstruments.MOD_ID,"entity/signs/hanging/princess");
    public static final Identifier PRIN_HANGING_SIGN_GUI = new Identifier(MusicalInstruments.MOD_ID,"textures/gui/hanging_signs/princess");
    public static final Identifier PINE_SIGN_TEXTURE = new Identifier(MusicalInstruments.MOD_ID,"entity/signs/pine");
    public static final Identifier PINE_HANGING_SIGN_TEXTURE = new Identifier(MusicalInstruments.MOD_ID,"entity/signs/hanging/pine");
    public static final Identifier PINE_HANGING_SIGN_GUI = new Identifier(MusicalInstruments.MOD_ID,"textures/gui/hanging_signs/pine");

    public static final Block PRIN_SIGN  = Registry.register(Registries.BLOCK,
            new Identifier(MusicalInstruments.MOD_ID, "material/princess_sign"),
            new TerraformSignBlock(PRIN_SIGN_TEXTURE, AbstractBlock.Settings.copy(Blocks.OAK_SIGN)));
    public static final Block PRIN_WALL_SIGN  = Registry.register(Registries.BLOCK,
            new Identifier(MusicalInstruments.MOD_ID, "material/princess_wall_sign"),
            new TerraformWallSignBlock(PRIN_SIGN_TEXTURE, AbstractBlock.Settings.copy(Blocks.OAK_WALL_SIGN)));
    public static final Block PRIN_HANGING_SIGN  = Registry.register(Registries.BLOCK,
            new Identifier(MusicalInstruments.MOD_ID, "material/princess_hanging_sign"),
            new TerraformHangingSignBlock(PRIN_HANGING_SIGN_TEXTURE, PRIN_HANGING_SIGN_GUI,
                    AbstractBlock.Settings.copy(Blocks.OAK_HANGING_SIGN)));
    public static final Block PRIN_WALL_HANGING_SIGN  = Registry.register(Registries.BLOCK,
            new Identifier(MusicalInstruments.MOD_ID, "material/princess_wall_hanging_sign"),
            new TerraformWallHangingSignBlock(PRIN_HANGING_SIGN_TEXTURE, PRIN_HANGING_SIGN_GUI,
                    AbstractBlock.Settings.copy(Blocks.OAK_HANGING_SIGN)));
    public static final Block PINE_SIGN  = Registry.register(Registries.BLOCK,
            new Identifier(MusicalInstruments.MOD_ID, "material/pine_sign"),
            new TerraformSignBlock(PINE_SIGN_TEXTURE, AbstractBlock.Settings.copy(Blocks.OAK_SIGN)));
    public static final Block PINE_WALL_SIGN  = Registry.register(Registries.BLOCK,
            new Identifier(MusicalInstruments.MOD_ID, "material/pine_wall_sign"),
            new TerraformWallSignBlock(PINE_SIGN_TEXTURE, AbstractBlock.Settings.copy(Blocks.OAK_WALL_SIGN)));
    public static final Block PINE_HANGING_SIGN  = Registry.register(Registries.BLOCK,
            new Identifier(MusicalInstruments.MOD_ID, "material/pine_hanging_sign"), 
            new TerraformHangingSignBlock(PINE_HANGING_SIGN_TEXTURE, PINE_HANGING_SIGN_GUI,
                    AbstractBlock.Settings.copy(Blocks.OAK_HANGING_SIGN)));
    public static final Block PINE_WALL_HANGING_SIGN  = Registry.register(Registries.BLOCK,
            new Identifier(MusicalInstruments.MOD_ID, "material/pine_wall_hanging_sign"),
            new TerraformWallHangingSignBlock(PINE_HANGING_SIGN_TEXTURE, PINE_HANGING_SIGN_GUI,
                    AbstractBlock.Settings.copy(Blocks.OAK_HANGING_SIGN)));
    public static final Block PRIN_TREE_SAPLING = register("material/princess_sapling",
            new SaplingBlock(new PrincessTreeGenerator(), AbstractBlock.Settings.copy(Blocks.OAK_SAPLING).nonOpaque()));
    public static final Block PINE_TREE_SAPLING = register("material/pine_sapling",
            new SaplingBlock(new PineTreeGenerator(), AbstractBlock.Settings.copy(Blocks.OAK_SAPLING).nonOpaque()));

    public static Block register(String id, Block block){
        registerBlockItems(id, block);
        return Registry.register(Registries.BLOCK,
                new Identifier(MusicalInstruments.MOD_ID, id), block);
    }

    public static void registerBlockItems(String id, Block block){
        Registry.register(Registries.ITEM, new Identifier(MusicalInstruments.MOD_ID, id),
                new BlockItem(block, new Item.Settings()));
    }

    public static void registerModBlocks(){

    }
}
