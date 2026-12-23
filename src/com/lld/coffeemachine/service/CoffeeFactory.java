package com.lld.coffeemachine.service;

import com.lld.coffeemachine.beverages.Beverage;
import com.lld.coffeemachine.beverages.Expresso;
import com.lld.coffeemachine.beverages.SimpleCoffee;
import com.lld.coffeemachine.enums.CoffeeType;
import com.lld.coffeemachine.enums.Ingredient;

import java.util.Map;

public class CoffeeFactory {

    public Beverage createCoffee(CoffeeType coffeeType) {
        return switch (coffeeType) {
            case ESPRESSO ->
                 new SimpleCoffee("Expresso", 100,
                         Map.of(Ingredient.COFFEE_BEANS, 20,
                                 Ingredient.WATER, 30));

            case CAPPUCCINO ->
                new SimpleCoffee("Cappuccino", 150,
                        Map.of(Ingredient.COFFEE_BEANS, 20,
                                Ingredient.WATER, 30,
                                Ingredient.MILK, 100));
            case AMERICANO ->
                new SimpleCoffee("Americano", 120,
                        Map.of(Ingredient.COFFEE_BEANS, 20,
                                Ingredient.WATER, 100));

        };
    }
}
