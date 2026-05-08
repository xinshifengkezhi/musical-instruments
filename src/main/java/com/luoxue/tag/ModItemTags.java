package com.luoxue.tag;

import com.luoxue.MusicalInstruments;
import net.minecraft.item.Item;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;

public class ModItemTags {



    private static TagKey<Item> of(String id){
        return TagKey.of(RegistryKeys.ITEM, new Identifier(MusicalInstruments.MOD_ID, id));
    }

}
