package com.lld.coffeemachine.beverages.decorators;

import com.lld.coffeemachine.beverages.Beverage;
import com.lld.coffeemachine.enums.Ingredient;

import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;

public class MilkDecorator extends BeverageDecorator{

    public MilkDecorator(Beverage beverage) {
        super(beverage);
    }

    @Override
    public String getDescription() {
        return beverage.getDescription() + " + milk";
    }

    @Override
    public double getCost() {
        return beverage.getCost() + 20;
    }

    @Override
    public Map<Ingredient, Integer> getRecipe() {
        Map<Ingredient, Integer> recipe = new EnumMap<>(beverage.getRecipe());
        recipe.merge(Ingredient.MILK, 50, Integer::sum);
        return Collections.unmodifiableMap(recipe);
    }
}
