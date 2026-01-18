package com.ecommerce.adapters;

import com.ecommerce.core.PagamentoGateway;
import com.ecommerce.mocks.PagSeguroSDK;

public class PagSeguroAdapter implements PagamentoGateway {

    private PagSeguroSDK pagSeguroSDK;

    public PagSeguroAdapter() {
        this.pagSeguroSDK = new PagSeguroSDK();
    }

    @Override
    public void processarPagamento(double valor) {
        this.pagSeguroSDK.executarCobranca(valor);
    }
}
