package com.pizza.model;

/**
 * Пицца Пепперони.
 */
public class PepperoniPizza extends Pizza {
    public PepperoniPizza(double price, double weight, double diameter, int calories) {
        super(price, weight, diameter, calories);
    }

    @Override
    public String getDescription() {
        return "Пепперони";
    }
}