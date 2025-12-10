package com.pizzasystem;

/**
 * PaymentStrategy - Strategy Interface (Strategy Pattern - Behavioral)
 * 
 * الواجهة التي تحدد طريقة الدفع
 * تسمح بتبديل طرق الدفع المختلفة بشكل ديناميكي
 * 
 * Strategy Pattern: Strategy Interface
 */
public interface PaymentStrategy {
    
    /**
     * تنفيذ عملية الدفع
     * 
     * @param amount المبلغ المراد دفعه
     */
    void pay(double amount);
}

