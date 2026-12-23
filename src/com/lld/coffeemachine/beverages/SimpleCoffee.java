package com.lld.coffeemachine.beverages;

import com.lld.coffeemachine.enums.Ingredient;

import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;

public class SimpleCoffee implements Beverage{
    private String type;
    private double cost;
    private Map<Ingredient, Integer> recipe;

    public SimpleCoffee(String type, double cost, Map<Ingredient, Integer> recipe) {
        this.cost = cost;
        this.type = type;
        this.recipe = new EnumMap<>(recipe);
    }

    @Override
    public String getDescription() {
        return type;
    }

    @Override
    public double getCost() {
        return cost;
    }

    @Override
    public Map<Ingredient, Integer> getRecipe() {
        return  Collections.unmodifiableMap(recipe);
    }
}
