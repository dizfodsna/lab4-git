package com.pizza.model;

/**
 * Пицца Мясная.
 */
public class MeatPizza extends Pizza {
    public MeatPizza(double price, double weight, double diameter, int calories) {
        super(price, weight, diameter, calories);
    }

    @Override
    public String getDescription() {
        return "Мясная";
    }
}