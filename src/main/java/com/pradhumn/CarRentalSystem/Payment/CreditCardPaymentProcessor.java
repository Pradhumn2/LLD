package com.pradhumn.CarRentalSystem.Payment;

public class CreditCardPaymentProcessor implements PaymentProcessor {

    @Override
    public boolean processPayment(double amount) {
        System.out.println("Payment done through credit card");
        return true;
    }
}
