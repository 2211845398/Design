package com.pizzasystem;

/**
 * Pizza - Component Interface (Decorator Pattern - Structural)
 * 
 * الواجهة الأساسية للبيتزا التي تحدد العمليات المشتركة
 * بين البيتزا الأساسية والبيتزا المزينة (Decorated)
 * 
 * Decorator Pattern: Component Interface
 */
public interface Pizza {
    
    /**
     * الحصول على وصف البيتزا
     * 
     * @return وصف البيتزا
     */
    String getDescription();
    
    /**
     * الحصول على تكلفة البيتزا
     * 
     * @return تكلفة البيتزا
     */
    double getCost();
}

