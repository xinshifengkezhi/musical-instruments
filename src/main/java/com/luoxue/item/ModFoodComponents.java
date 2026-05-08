package com.luoxue.item;

import net.minecraft.item.FoodComponent;
import net.minecraft.item.FoodComponents;

public class ModFoodComponents {
    public static final FoodComponent RISFS =
            new FoodComponent.Builder().hunger(1).saturationModifier(0.3F).snack().build();
}
