package com.lld.coffeemachine.inventory;

import com.lld.coffeemachine.enums.Ingredient;
import com.lld.coffeemachine.exceptions.OutOfStockException;

import java.util.EnumMap;
import java.util.Map;

public class InventoryManager {
    private final Map<Ingredient, Integer> stock = new EnumMap<>(Ingredient.class);

    public InventoryManager() {
        stock.putAll(Map.of(
                Ingredient.COFFEE_BEANS, 1000,
                Ingredient.WATER, 5000,
                Ingredient.MILK, 2000,
                Ingredient.SUGAR, 500,
                Ingredient.CHOCOLATE, 500
        ));
    }

    public synchronized void checkAndConsume(Map<Ingredient, Integer> recipe) {
        //check availability
        for(Map.Entry<Ingredient, Integer> entry: recipe.entrySet()) {
            Ingredient ingredient = entry.getKey();
            if(!stock.containsKey(ingredient) || stock.get(ingredient)- entry.getValue()<0) {
                throw new OutOfStockException("Insufficient stock.Sorry!!!");
            }
        }

        //consume or deduct
        for(Map.Entry<Ingredient, Integer> entry: recipe.entrySet()) {
            stock.merge(entry.getKey(), -entry.getValue(), Integer::sum);
        }

    }

    public synchronized void refill (Ingredient ingredient, int quantity ) {
        if(ingredient == null || quantity <=0) {
            throw new IllegalArgumentException("Invalid details provided to refill stock!");
        }
        stock.merge(ingredient, quantity, Integer::sum);
    }

    public synchronized int getAvailability(Ingredient ingredient) {
        if(ingredient == null) {
            throw new IllegalArgumentException("Invalid ingredient details!!");
        }
        return stock.getOrDefault(ingredient, 0);
    }

    public synchronized  void getStockStatus() {
        System.out.println("Stock availability Status:");
        stock.forEach((ingredient, integer) -> System.out.println(ingredient + " : " + integer));
    }
}
