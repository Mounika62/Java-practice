package com.lld.coffeemachine;

import com.lld.coffeemachine.beverages.Beverage;
import com.lld.coffeemachine.beverages.Expresso;
import com.lld.coffeemachine.beverages.decorators.MilkDecorator;
import com.lld.coffeemachine.beverages.decorators.SugarDecorator;
import com.lld.coffeemachine.enums.CoffeeType;
import com.lld.coffeemachine.enums.Ingredient;
import com.lld.coffeemachine.exceptions.InvalidCoffeeTypeException;
import com.lld.coffeemachine.inventory.InventoryManager;
import com.lld.coffeemachine.service.CoffeeFactory;
import com.lld.coffeemachine.service.CoffeeMachineService;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class CoffeeMachineDemo {
    public static void main(String[] args) {
        InventoryManager inventoryManager = new InventoryManager();

        CoffeeFactory coffeeFactory = new CoffeeFactory();

        CoffeeMachineService service = new CoffeeMachineService(coffeeFactory, inventoryManager);
        List<Ingredient> toppingsList = new ArrayList<>();
        CoffeeType coffeeType;
        System.out.println("Please order coffee with customised toppings::");
        try (Scanner sc = new Scanner(System.in)){


            System.out.println("Available Coffee Types: " + CoffeeType.values());
            System.out.print("Order a CoffeeType:");
            try {
                coffeeType = CoffeeType.valueOf(
                        sc.nextLine().trim().toUpperCase()
                );
            } catch (IllegalArgumentException e) {
                throw new InvalidCoffeeTypeException("Invalid Coffee Type!");
            }

            System.out.println("Available Toppings: " + Arrays.toString(
                    new Ingredient[]{Ingredient.MILK, Ingredient.SUGAR, Ingredient.CHOCOLATE}));
            System.out.print("Enter toppings (comma separated, or press Enter for none): ");

            String toppings = sc.nextLine().trim();
            toppingsList = Arrays.stream(toppings.split(","))
                    .map(String::trim).map(String::toUpperCase).map(Ingredient::valueOf).toList();
        }

        //List.of(Ingredient.SUGAR, Ingredient.MILK) - instead taking toppings from input.
        Beverage coffee1 = service.prepareCoffee(coffeeType, toppingsList);

        System.out.println("Order Details:::");
        System.out.println("Coffee: "+ coffee1.getDescription());
        System.out.println("Final Recipe contains: " + coffee1.getRecipe());
        System.out.println("Price: " + coffee1.getCost());

        inventoryManager.getStockStatus();
    }
}
