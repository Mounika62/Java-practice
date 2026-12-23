package com.lld.coffeemachine.service;

import com.lld.coffeemachine.beverages.Beverage;
import com.lld.coffeemachine.beverages.decorators.ChocolateDecorator;
import com.lld.coffeemachine.beverages.decorators.MilkDecorator;
import com.lld.coffeemachine.beverages.decorators.SugarDecorator;
import com.lld.coffeemachine.enums.CoffeeType;
import com.lld.coffeemachine.enums.Ingredient;
import com.lld.coffeemachine.exceptions.InvalidCoffeeTypeException;
import com.lld.coffeemachine.inventory.InventoryManager;

import java.util.List;
import java.util.Map;

public class CoffeeMachineService {
    private final CoffeeFactory coffeeFactory;
    private final InventoryManager inventoryManager;

    public CoffeeMachineService (CoffeeFactory coffeeFactory, InventoryManager inventoryManager) {
        this.coffeeFactory = coffeeFactory;
        this.inventoryManager = inventoryManager;
    }

    public Beverage prepareCoffee(CoffeeType coffeeType, List<Ingredient> toppings) {
        Beverage beverage = coffeeFactory.createCoffee(coffeeType);
        if(beverage == null) {
            throw new InvalidCoffeeTypeException("Invalid coffee Type");
        }
        if(toppings != null) {
            for (Ingredient ingredient : toppings) {
                beverage = switch (ingredient) {
                    case SUGAR -> new SugarDecorator(beverage);
                    case MILK -> new MilkDecorator(beverage);
                    case CHOCOLATE -> new ChocolateDecorator(beverage);
                    default -> throw new RuntimeException("Invalid Topping!");
                };
            }
        }
        inventoryManager.checkAndConsume(beverage.getRecipe());
        return beverage;
    }
}
