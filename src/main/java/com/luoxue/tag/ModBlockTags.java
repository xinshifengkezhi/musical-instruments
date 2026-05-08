package com.luoxue.tag;

import com.luoxue.MusicalInstruments;
import net.minecraft.block.Block;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;

public class ModBlockTags {

    public static final TagKey<Block> PRINCESS = of("material/princess_planks");
    public static final TagKey<Block> PINE = of("material/pine_planks");
    public static final TagKey<Block> PICKAXE_AXE = of("pickaxe_axe");

    private static TagKey<Block> of(String id){
        return TagKey.of(RegistryKeys.BLOCK, new Identifier(MusicalInstruments.MOD_ID, id));
    }

}
