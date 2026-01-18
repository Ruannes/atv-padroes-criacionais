package com.ecommerce.mocks;

public class PagSeguroSDK {
    public void executarCobranca(double valor) {
        System.out.println("[PagSeguro API] Processando crédito de R$ " + valor);
    }
}
