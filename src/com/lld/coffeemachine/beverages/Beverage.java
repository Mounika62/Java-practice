package com.lld.coffeemachine.beverages;

import com.lld.coffeemachine.enums.Ingredient;

import java.util.Map;

public interface Beverage {
    String getDescription();
    double getCost();
    Map<Ingredient, Integer> getRecipe();
}
