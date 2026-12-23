package com.lld.coffeemachine.beverages.decorators;

import com.lld.coffeemachine.beverages.Beverage;
import com.lld.coffeemachine.enums.Ingredient;

import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;

public  class ChocolateDecorator extends BeverageDecorator {

    public ChocolateDecorator(Beverage beverage) {
        super(beverage);
    }

    @Override
    public String getDescription() {
        return beverage.getDescription() + " + chocolate";
    }

    @Override
    public double getCost() {
        return beverage.getCost() + 30;
    }

    @Override
    public Map<Ingredient, Integer> getRecipe() {
        Map<Ingredient, Integer> recipe = new EnumMap<>(beverage.getRecipe());
        recipe.merge(Ingredient.CHOCOLATE, 30, Integer::sum);
        return Collections.unmodifiableMap(recipe);
    }
}
