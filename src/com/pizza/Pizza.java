package com.pizza;

public class Pizza {

    private boolean isVeg;
    private String size;
    private boolean extraCheese;
    private boolean extraToppings;
    private boolean takeAway;

    private int basePrice;
    private int cheesePrice = 80;
    private int toppingsPrice = 120;
    private int takeAwayPrice = 20;

    public Pizza(boolean isVeg, String size) {
        this.isVeg = isVeg;
        this.size = size;

        // Set base price
        if (isVeg) {
            if (size.equals("regular")) basePrice = 150;
            else if (size.equals("medium")) basePrice = 200;
            else basePrice = 250;
        } else {
            if (size.equals("regular")) basePrice = 200;
            else if (size.equals("medium")) basePrice = 250;
            else basePrice = 300;
        }
    }

    public void addExtraCheese() {
        extraCheese = true;
    }

    public void addExtraToppings() {
        extraToppings = true;
    }

    public void addTakeAway() {
        takeAway = true;
    }

    public int calculateBill() {
        int total = basePrice;

        if (extraCheese) total += cheesePrice;
        if (extraToppings) total += toppingsPrice;
        if (takeAway) total += takeAwayPrice;

        return total;
    }

    public String getBill() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n--------- PIZZA BILL ---------\n");
        sb.append("Pizza Type: ").append(isVeg ? "Veg" : "Non-Veg").append("\n");
        sb.append("Size       : ").append(size).append("\n");
        sb.append("Base Price : ₹").append(basePrice).append("\n");

        if (extraCheese) sb.append("Extra Cheese : ₹80\n");
        if (extraToppings) sb.append("Extra Toppings : ₹120\n");
        if (takeAway) sb.append("Take Away Charges : ₹20\n");

        sb.append("--------------------------------\n");
        sb.append("TOTAL AMOUNT: ₹").append(calculateBill()).append("\n");
        sb.append("--------------------------------\n");

        return sb.toString();
    }
}
