package com.pizzasystem;

/**
 * PizzaBuilder - Builder Pattern (Creational)
 *
 * يبني البيتزا الأساسية خطوة بخطوة (الحجم، نوع العجين، نوع الصوص)
 * ويحسب التكلفة الأساسية وفق الخيارات.
 */
public class PizzaBuilder {

    private String size = "Medium";
    private String dough = "Thin";
    private String sauce = "Tomato";

    public PizzaBuilder setSize(String size) {
        this.size = capitalize(size);
        return this;
    }

    public PizzaBuilder setDough(String dough) {
        this.dough = capitalize(dough);
        return this;
    }

    public PizzaBuilder setSauce(String sauce) {
        this.sauce = capitalize(sauce);
        return this;
    }

    /**
     * ينهي البناء ويعيد BasePizza جاهزة قبل التزيين.
     */
    public Pizza build() {
        double cost = calculateBaseCost();
        return new BasePizza(size, dough, sauce, cost);
    }

    private double calculateBaseCost() {
        double cost;
        switch (size.toLowerCase()) {
            case "small":
                cost = 8.0;
                break;
            case "large":
                cost = 12.0;
                break;
            default:
                cost = 10.0; // medium or fallback
        }

        if ("thick".equalsIgnoreCase(dough)) {
            cost += 1.0;
        }

        if ("bbq".equalsIgnoreCase(sauce)) {
            cost += 0.5;
        }
        return cost;
    }

    private String capitalize(String value) {
        if (value == null || value.isEmpty()) {
            return value;
        }
        String lower = value.toLowerCase();
        return Character.toUpperCase(lower.charAt(0)) + lower.substring(1);
    }
}


