package com.pizza;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("==== PIZZA BILL GENERATOR ====");

        System.out.print("Select Pizza Type (veg/nonveg): ");
        boolean isVeg = sc.next().equalsIgnoreCase("veg");

        System.out.print("Select Size (regular/medium/large): ");
        String size = sc.next().toLowerCase();

        Pizza pizza = new Pizza(isVeg, size);

        System.out.print("Add Extra Cheese? (yes/no): ");
        if (sc.next().equalsIgnoreCase("yes")) pizza.addExtraCheese();

        System.out.print("Add Extra Toppings? (yes/no): ");
        if (sc.next().equalsIgnoreCase("yes")) pizza.addExtraToppings();

        System.out.print("Take Away? (yes/no): ");
        if (sc.next().equalsIgnoreCase("yes")) pizza.addTakeAway();

        System.out.println(pizza.getBill());
    }
}
