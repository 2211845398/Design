package com.pizzasystem;

/**
 * RevenueTracker - Singleton Pattern (Creational)
 * 
 * يضمن وجود نسخة واحدة فقط من هذه الفئة لتتبع إجمالي المبيعات اليومية
 * عبر جميع الطلبات في النظام.
 * 
 * Singleton Pattern Implementation:
 * - Private static instance: instance
 * - Private constructor: يمنع إنشاء نسخ إضافية من خارج الفئة
 * - Public static getInstance(): طريقة للحصول على النسخة الوحيدة
 */
public class RevenueTracker {
    
    // Private static instance - النسخة الوحيدة من الفئة
    private static RevenueTracker instance;
    
    // إجمالي المبيعات اليومية
    private double totalSales;
    
    /**
     * Private constructor - يمنع إنشاء نسخ من خارج الفئة
     */
    private RevenueTracker() {
        this.totalSales = 0.0;
    }
    
    /**
     * Public static method للحصول على النسخة الوحيدة من RevenueTracker
     * يستخدم Lazy Initialization
     * 
     * @return النسخة الوحيدة من RevenueTracker
     */
    public static RevenueTracker getInstance() {
        if (instance == null) {
            instance = new RevenueTracker();
        }
        return instance;
    }
    
    /**
     * إضافة مبلغ إلى إجمالي المبيعات
     * 
     * @param amount المبلغ المراد إضافته
     */
    public void addToTotal(double amount) {
        this.totalSales += amount;
        System.out.println("Added $" + String.format("%.2f", amount) + " to total sales");
    }
    
    /**
     * طباعة تقرير إجمالي المبيعات اليومية
     */
    public void printTotalSales() {
        System.out.println("\n========================================");
        System.out.println("     Daily Sales Report");
        System.out.println("========================================");
        System.out.println("Total Sales: $" + String.format("%.2f", totalSales));
        System.out.println("========================================\n");
    }
    
    /**
     * الحصول على إجمالي المبيعات (للاستخدام الداخلي إذا لزم الأمر)
     * 
     * @return إجمالي المبيعات
     */
    public double getTotalSales() {
        return totalSales;
    }
}

