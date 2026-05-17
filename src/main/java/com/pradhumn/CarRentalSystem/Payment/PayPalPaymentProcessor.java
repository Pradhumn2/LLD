package com.pradhumn.CarRentalSystem.Payment;

public class PayPalPaymentProcessor implements PaymentProcessor {

    @Override
    public boolean processPayment(double amount) {
        System.out.println("Payment done through pay pal");
        return true;
    }
    
}
