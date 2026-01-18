package com.ecommerce.mocks;

public class StripeSDK {
    public void charge(double amount) {
        System.out.println("[Stripe API] Cobrança realizada no valor de: " + amount);
    }
}
