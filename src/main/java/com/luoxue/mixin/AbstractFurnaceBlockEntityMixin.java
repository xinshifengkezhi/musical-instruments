package com.luoxue.mixin;

import com.luoxue.block.ModBlocks;
import com.luoxue.item.ModItems;
import net.minecraft.block.entity.AbstractFurnaceBlockEntity;
import net.minecraft.item.Item;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Map;

@Mixin(AbstractFurnaceBlockEntity.class)
public class AbstractFurnaceBlockEntityMixin {
    @Inject(method = "createFuelTimeMap", at = @At("TAIL"))
    private static void addFuelItems(CallbackInfoReturnable<Map<Item, Integer>> cir){
        cir.getReturnValue().put(ModBlocks.PRIN_PLANKS.asItem(), 300);
        cir.getReturnValue().put(ModBlocks.PINE_PLANKS.asItem(), 300);
    }
}
