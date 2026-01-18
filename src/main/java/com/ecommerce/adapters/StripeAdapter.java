package com.ecommerce.adapters;

import com.ecommerce.core.PagamentoGateway;
import com.ecommerce.mocks.StripeSDK;

public class StripeAdapter implements PagamentoGateway {

    private StripeSDK stripeSDK;

    public StripeAdapter() {
        this.stripeSDK = new StripeSDK();
    }

    @Override
    public void processarPagamento(double valor) {
        this.stripeSDK.charge(valor);
    }
}