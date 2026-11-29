package com.pizza.model;

/**
 * Класс, представляющий ингредиент пиццы.
 * Используется для демонстрации композиции.
 */
public class Ingredient {
    private String name;

    /**
     * Конструктор ингредиента.
     * @param name Название ингредиента.
     */
    public Ingredient(String name) {
        this.name = name;
    }

    /**
     * Возвращает название ингредиента.
     * @return Название.
     */
    public String getName() {
        return name;
    }
}