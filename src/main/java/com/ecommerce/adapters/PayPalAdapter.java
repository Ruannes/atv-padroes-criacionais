package com.ecommerce.adapters;

import com.ecommerce.core.PagamentoGateway;
import com.ecommerce.mocks.PayPalSDK;

public class PayPalAdapter implements PagamentoGateway {

    private PayPalSDK payPalSDK;

    public PayPalAdapter() {
        this.payPalSDK = new PayPalSDK();
    }

    @Override
    public void processarPagamento(double valor) {
        this.payPalSDK.sendPayment(valor, "BRL");
    }
}