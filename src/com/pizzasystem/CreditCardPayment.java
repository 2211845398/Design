package com.pizzasystem;

/**
 * CreditCardPayment - Concrete Strategy (Strategy Pattern - Behavioral)
 * 
 * استراتيجية الدفع بالبطاقة الائتمانية
 * 
 * Strategy Pattern: Concrete Strategy
 */
public class CreditCardPayment implements PaymentStrategy {
    
    /**
     * تنفيذ عملية الدفع بالبطاقة الائتمانية
     * 
     * @param amount المبلغ المراد دفعه
     */
    @Override
    public void pay(double amount) {
        System.out.println("Paid $" + String.format("%.2f", amount) + " using Credit Card.");
    }
}

