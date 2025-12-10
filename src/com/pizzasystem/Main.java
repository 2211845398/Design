package com.pizzasystem;

import java.util.Scanner;

/**
 * Main - واجهة التطبيق الرئيسية
 * 
 * تحاكي نظام طلب البيتزا في المطعم مع استخدام جميع أنماط التصميم:
 * - Builder: إنشاء البيتزا الأساسية (الحجم/العجين/الصوص)
 * - Decorator: إضافات التزيين بعد البناء
 * - Singleton: RevenueTracker
 * - Strategy: Payment methods
 */
public class Main {
    
    private static Scanner scanner = new Scanner(System.in);
    private static RevenueTracker revenueTracker = RevenueTracker.getInstance();
    
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("   Smart Pizza Ordering System");
        System.out.println("========================================\n");
        
        boolean continueOrdering = true;
        
        while (continueOrdering) {
            // Ask user if they want to order
            System.out.print("Do you want to order a pizza? (1. Yes, 0. Exit): ");
            int orderChoice = scanner.nextInt();
            
            if (orderChoice == 0) {
                continueOrdering = false;
                break;
            }
            
            if (orderChoice == 1) {
                System.out.println("\n--- Build Your Base Pizza (Builder) ---");
                PizzaBuilder builder = new PizzaBuilder();
                
                builder.setSize(selectSize());
                builder.setDough(selectDough());
                builder.setSauce(selectSauce());
                
                // Builder finishes here: pizza core is constructed
                Pizza pizza = builder.build();
                
                // Decorator begins here: wrap built pizza with optional toppings
                System.out.print("Add Extra Cheese (+$2.0)? (y/n): ");
                if (isYes(scanner.next())) {
                    pizza = new CheeseTopping(pizza);
                    System.out.println("Extra Cheese added");
                }
                
                System.out.print("Add Pepperoni (+$3.0)? (y/n): ");
                if (isYes(scanner.next())) {
                    pizza = new PepperoniTopping(pizza);
                    System.out.println("Pepperoni added");
                }
                
                // Display final description and cost
                System.out.println("\n========================================");
                System.out.println("          Order Summary");
                System.out.println("========================================");
                System.out.println("Description: " + pizza.getDescription());
                System.out.println("Cost: $" + String.format("%.2f", pizza.getCost()));
                System.out.println("========================================\n");
                
                // Select payment method using Strategy Pattern
                System.out.print("Select Payment Method (1. Cash, 2. Credit Card): ");
                int paymentChoice = scanner.nextInt();
                
                PaymentStrategy paymentStrategy;
                
                if (paymentChoice == 1) {
                    // Using Strategy Pattern - Cash Payment
                    paymentStrategy = new CashPayment();
                } else if (paymentChoice == 2) {
                    // Using Strategy Pattern - Credit Card Payment
                    paymentStrategy = new CreditCardPayment();
                } else {
                    System.out.println("Invalid choice! Using Cash payment by default.");
                    paymentStrategy = new CashPayment();
                }
                
                // Execute payment
                paymentStrategy.pay(pizza.getCost());
                
                // Update total sales using Singleton Pattern
                revenueTracker.addToTotal(pizza.getCost());
                
                System.out.println("\nThank you! Your order has been received successfully.\n");
            } else {
                System.out.println("Invalid choice! Please try again.\n");
            }
        }
        
        // Print total sales report on exit
        revenueTracker.printTotalSales();
        
        System.out.println("Thank you for using Smart Pizza Ordering System!");
        scanner.close();
    }

    private static boolean isYes(String input) {
        if (input == null) {
            return false;
        }
        String normalized = input.trim().toLowerCase();
        return normalized.equals("y") || normalized.equals("yes");
    }

    private static String selectSize() {
        System.out.println("Select Size:");
        System.out.println("1. Small ($8.0)");
        System.out.println("2. Medium ($10.0)");
        System.out.println("3. Large ($12.0)");
        System.out.print("Choice: ");
        int choice = scanner.nextInt();
        switch (choice) {
            case 1:
                return "Small";
            case 3:
                return "Large";
            default:
                return "Medium";
        }
    }

    private static String selectDough() {
        System.out.println("Select Dough:");
        System.out.println("1. Thin (+$0.0)");
        System.out.println("2. Thick (+$1.0)");
        System.out.print("Choice: ");
        int choice = scanner.nextInt();
        return choice == 2 ? "Thick" : "Thin";
    }

    private static String selectSauce() {
        System.out.println("Select Sauce:");
        System.out.println("1. Tomato (+$0.0)");
        System.out.println("2. BBQ (+$0.5)");
        System.out.print("Choice: ");
        int choice = scanner.nextInt();
        return choice == 2 ? "BBQ" : "Tomato";
    }
}

