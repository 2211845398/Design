package com.pizzasystem;

/**
 * PepperoniTopping - Concrete Decorator (Decorator Pattern - Structural)
 *
 * يضيف البيبروني إلى البيتزا
 * يضيف $3.0 إلى التكلفة و " + Pepperoni" إلى الوصف
 */
public class PepperoniTopping extends PizzaDecorator {

    private static final double TOPPING_COST = 3.0;
    private static final String TOPPING_DESCRIPTION = " + Pepperoni";

    public PepperoniTopping(Pizza pizza) {
        super(pizza);
    }

    @Override
    public String getDescription() {
        return pizza.getDescription() + TOPPING_DESCRIPTION;
    }

    @Override
    public double getCost() {
        return pizza.getCost() + TOPPING_COST;
    }
}


