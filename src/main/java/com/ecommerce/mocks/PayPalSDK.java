package com.ecommerce.mocks;

public class PayPalSDK {
    public void sendPayment(double amount, String currency) {
        System.out.println("[PayPal API] Enviando pagamento de " + amount + " " + currency);
    }
}
