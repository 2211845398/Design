package com.pizzasystem;

/**
 * CheeseTopping - Concrete Decorator (Decorator Pattern - Structural)
 * 
 * إضافة الجبن الإضافي إلى البيتزا
 * يضيف $2.0 إلى التكلفة و " + Extra Cheese" إلى الوصف
 * 
 * Decorator Pattern: Concrete Decorator
 */
public class CheeseTopping extends PizzaDecorator {
    
    private static final double TOPPING_COST = 2.0;
    private static final String TOPPING_DESCRIPTION = " + Extra Cheese";
    
    /**
     * Constructor - يأخذ كائن Pizza ويضيف عليه الجبن
     * 
     * @param pizza كائن البيتزا المراد إضافة الجبن إليه
     */
    public CheeseTopping(Pizza pizza) {
        super(pizza);
    }
    
    /**
     * إرجاع وصف البيتزا مع إضافة الجبن
     * 
     * @return وصف البيتزا مع الجبن الإضافي
     */
    @Override
    public String getDescription() {
        return pizza.getDescription() + TOPPING_DESCRIPTION;
    }
    
    /**
     * إرجاع تكلفة البيتزا مع إضافة تكلفة الجبن
     * 
     * @return تكلفة البيتزا + $2.0
     */
    @Override
    public double getCost() {
        return pizza.getCost() + TOPPING_COST;
    }
}

