package com.pizza.model;

/**
 * Пицца Сырная.
 */
public class CheesePizza extends Pizza {
    public CheesePizza(double price, double weight, double diameter, int calories) {
        super(price, weight, diameter, calories);
    }

    @Override
    public String getDescription() {
        return "Сырная";
    }
}