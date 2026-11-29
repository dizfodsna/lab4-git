package com.pizza.app;

import com.pizza.model.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Создаем список для хранения всех пицц
        List<Pizza> pizzas = new ArrayList<>();

        // Создаем не менее 3 экземпляров каждого класса пицц
        pizzas.add(new PepperoniPizza(500, 400, 30, 1200));
        pizzas.add(new PepperoniPizza(600, 450, 35, 1350));
        pizzas.add(new PepperoniPizza(450, 350, 25, 1000));

        pizzas.add(new CheesePizza(400, 380, 30, 900));
        pizzas.add(new CheesePizza(550, 420, 35, 1100));
        pizzas.add(new CheesePizza(420, 390, 30, 950));

        pizzas.add(new MeatPizza(700, 500, 35, 1500));
        pizzas.add(new MeatPizza(650, 480, 30, 1400));
        pizzas.add(new MeatPizza(750, 550, 40, 1600));

        // Выводим все пиццы
        System.out.println("=== СПИСОК ВСЕХ ПИЦЦ ===");
        for (int i = 0; i < pizzas.size(); i++) {
            Pizza p = pizzas.get(i);
            System.out.printf("%d. %-25s | Цена: %4.0f руб. | Вес: %3.0f г. | Диаметр: %2.0f см. | Ккал: %4d%n",
                    i + 1, p.getDescription(), p.getPrice(), p.getWeight(), p.getDiameter(), p.getCalories());
        }
        System.out.println();

        // Инициализируем сканер для ввода с клавиатуры
        Scanner scanner = new Scanner(System.in);

        // Запрашиваем параметры у пользователя
        System.out.print("Введите минимальный вес (в граммах) для поиска: ");
        double targetWeight = scanner.nextDouble();

        System.out.print("Введите минимальный диаметр (в см) для поиска: ");
        double targetDiameter = scanner.nextDouble();
        System.out.println();
        
        // Выводим количество пицц, вес которых превышает заданный
        long countHeavyPizzas = pizzas.stream()
                .filter(p -> p.getWeight() > targetWeight)
                .count();
        System.out.println("--- РЕЗУЛЬТАТЫ ---");
        System.out.println("Количество пицц с весом больше " + targetWeight + " г: " + countHeavyPizzas);

        // Выводим цену каждой пиццы, диаметр которой превышает заданный
        System.out.println("Цены пицц с диаметром больше " + targetDiameter + " см:");
        
        boolean foundByDiameter = false;
        for (Pizza p : pizzas) {
            if (p.getDiameter() > targetDiameter) {
                System.out.printf("- %s: %.0f руб.%n", p.getDescription(), p.getPrice());
                foundByDiameter = true;
            }
        }
        
        // Если не нашли ни одной подходящей пиццы по диаметру, сообщаем об этом
        if (!foundByDiameter) {
            System.out.println("- Нет пицц с таким диаметром.");
        }

        scanner.close();
    }
}