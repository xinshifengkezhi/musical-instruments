package com.luoxue.item;

import com.luoxue.MusicalInstruments;
import com.luoxue.block.ModBlocks;
import com.luoxue.item.custom.ModSwordItem;
import com.luoxue.sound.ModSoundEvents;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroupEntries;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.*;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.Identifier;

//物品注册
public class ModItems {

    public static final Item NYLON = register("material/nylon",
            new Item(new Item.Settings()));
    public static final Item ZHUDI = register("music_instruments/zhu_di",
            new Item(new Item.Settings()));
    public static final Item STEELNUGGET = register("material/steel_nugget",
            new Item(new Item.Settings()));
    public static final Item STEELWIRE = register("material/steel_wire",
            new Item(new Item.Settings()));
    public static final Item RAWSFSEED = register("foods/raw_sunflower_seed",
            new Item(new Item.Settings()));
    public static final Item RIPESFSEED = register("foods/ripe_sunflower_seed",
            new Item(new Item.Settings().food(ModFoodComponents.RISFS)));
//    public static final Item LASTREMOTE = register("last_remote",
//            new MusicDiscItem(15, ModSoundEvents.LAST_REMOTE, new Item.Settings().maxCount(1), 234));
    public static final Item PRIN_SIGN = register("material/princess_sign",
            new SignItem(new Item.Settings().maxCount(16), ModBlocks.PRIN_SIGN, ModBlocks.PRIN_WALL_SIGN));
    public static final Item PRIN_HANGING_SIGN = register("material/princess_hanging_sign",
            new HangingSignItem(ModBlocks.PRIN_HANGING_SIGN, ModBlocks.PRIN_WALL_HANGING_SIGN, new Item.Settings().maxCount(16)));
    public static final Item PINE_SIGN = register("material/pine_sign",
            new SignItem(new Item.Settings().maxCount(16), ModBlocks.PINE_SIGN, ModBlocks.PINE_WALL_SIGN));
    public static final Item PINE_HANGING_SIGN = register("material/pine_hanging_sign",
            new HangingSignItem(ModBlocks.PINE_HANGING_SIGN, ModBlocks.PINE_WALL_HANGING_SIGN, new Item.Settings().maxCount(16)));
    public static final Item STEEL_INGOT = register("material/steel_ingot",
            new Item(new Item.Settings()));
    public static final Item STEEL_SWORD = register("tool/steel_sword",
            new ModSwordItem(ModToolMaterials.STEEL, 2, -2.4F, new Item.Settings()));

    public static Item register(String id, Item item){
        return register(new Identifier(MusicalInstruments.MOD_ID, id), item);
    }

    public static Item register(Identifier id, Item item){
        return register(RegistryKey.of(Registries.ITEM.getKey(), id), item);
    }

    public static Item register(RegistryKey<Item> key, Item item){
        if(item instanceof BlockItem){
            ((BlockItem)item).appendBlocks(Item.BLOCK_ITEMS, item);
        }

        return Registry.register(Registries.ITEM, key, item);
    }

    private static void  addINGRGroup(FabricItemGroupEntries entries){

    }

    private static void addFOODGroup(FabricItemGroupEntries entries){

    }

    public static void register(){
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS)
                .register(ModItems::addINGRGroup);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK)
                .register(ModItems::addFOODGroup);
    }
}
