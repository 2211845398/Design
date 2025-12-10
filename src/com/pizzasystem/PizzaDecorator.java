package com.pizzasystem;

/**
 * PizzaDecorator - Abstract Decorator (Decorator Pattern - Structural)
 * 
 * الفئة المجردة التي تعمل كـ Decorator الأساسي
 * تحتفظ بمرجع إلى كائن Pizza وتمكن من إضافة سلوكيات جديدة
 * 
 * Decorator Pattern: Abstract Decorator
 */
public abstract class PizzaDecorator implements Pizza {
    
    // المراجع إلى كائن Pizza (Component)
    protected Pizza pizza;
    
    /**
     * Constructor - يأخذ كائن Pizza كمعامل
     * 
     * @param pizza كائن البيتزا المراد تزيينه
     */
    public PizzaDecorator(Pizza pizza) {
        this.pizza = pizza;
    }
    
    /**
     * إرجاع وصف البيتزا (سيتم تخصيصه في الفئات الفرعية)
     * 
     * @return وصف البيتزا
     */
    @Override
    public String getDescription() {
        return pizza.getDescription();
    }
    
    /**
     * إرجاع تكلفة البيتزا (سيتم تخصيصه في الفئات الفرعية)
     * 
     * @return تكلفة البيتزا
     */
    @Override
    public double getCost() {
        return pizza.getCost();
    }
}

