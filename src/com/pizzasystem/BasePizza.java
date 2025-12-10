package com.pizzasystem;

/**
 * BasePizza - Product built via Builder Pattern (Creational)
 *
 * يمثل البيتزا الأساسية التي يتم إنشاؤها خطوة بخطوة عبر PizzaBuilder
 * قبل إضافة أي إضافات (Decorators).
 */
public class BasePizza implements Pizza {

    private final String size;   // Small / Medium / Large
    private final String dough;  // Thin / Thick
    private final String sauce;  // Tomato / BBQ
    private final double baseCost;

    public BasePizza(String size, String dough, String sauce, double baseCost) {
        this.size = size;
        this.dough = dough;
        this.sauce = sauce;
        this.baseCost = baseCost;
    }

    @Override
    public String getDescription() {
        return size + " " + dough + " Pizza with " + sauce + " Sauce";
    }

    @Override
    public double getCost() {
        return baseCost;
    }
}


