package com.pizzasystem;

/**
 * CashPayment - Concrete Strategy (Strategy Pattern - Behavioral)
 * 
 * استراتيجية الدفع النقدي
 * 
 * Strategy Pattern: Concrete Strategy
 */
public class CashPayment implements PaymentStrategy {
    
    /**
     * تنفيذ عملية الدفع النقدي
     * 
     * @param amount المبلغ المراد دفعه
     */
    @Override
    public void pay(double amount) {
        System.out.println("Paid $" + String.format("%.2f", amount) + " using Cash.");
    }
}

