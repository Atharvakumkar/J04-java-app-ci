package com.cicd;

public class OrderCalculator {

    public double calculateSubtotal(double unitPrice, int quantity) {
        if (unitPrice < 0 || quantity < 0) {
            throw new IllegalArgumentException("Price and quantity must be non-negative");
        }
        return Math.round(unitPrice * quantity * 100.0) / 100.0;
    }

    public double applyTax(double amount, double taxRatePercent) {
        if (amount < 0 || taxRatePercent < 0) {
            throw new IllegalArgumentException("Amount and tax rate must be non-negative");
        }
        double total = amount * (1.0 + taxRatePercent / 100.0);
        return Math.round(total * 100.0) / 100.0;
    }

    public static void main(String[] args) {
        OrderCalculator calc = new OrderCalculator();
        double subtotal = calc.calculateSubtotal(49.99, 2);
        double total = calc.applyTax(subtotal, 18.0);
        System.out.println("Order total with 18% tax: " + total);
    }
}
