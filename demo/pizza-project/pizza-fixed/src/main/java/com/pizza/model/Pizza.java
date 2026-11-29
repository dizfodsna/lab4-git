package com.pizza.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Абстрактный класс, представляющий пиццу.
 * Содержит основные характеристики и список ингредиентов (композиция).
 */
public abstract class Pizza {
    private double price;
    private double weight;
    private double diameter;
    private int calories;
    private List<Ingredient> ingredients;

    /**
     * Конструктор пиццы.
     * @param price Цена.
     * @param weight Вес.
     * @param diameter Диаметр.
     * @param calories Калорийность.
     */
    public Pizza(double price, double weight, double diameter, int calories) {
        this.price = price;
        this.weight = weight;
        this.diameter = diameter;
        this.calories = calories;
        this.ingredients = new ArrayList<>();
    }

    /**
     * Добавляет ингредиент в пиццу.
     * @param ingredient Ингредиент.
     */
    public void addIngredient(Ingredient ingredient) {
        ingredients.add(ingredient);
    }

    public double getPrice() { return price; }
    public double getWeight() { return weight; }
    public double getDiameter() { return diameter; }
    public int getCalories() { return calories; }

    /**
     * Возвращает описание пиццы (полиморфный метод).
     * @return Строка с названием типа пиццы.
     */
    public abstract String getDescription();
}