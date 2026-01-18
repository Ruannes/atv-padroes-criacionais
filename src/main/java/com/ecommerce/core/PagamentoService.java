package com.ecommerce.core;

public class PagamentoService {

    private final PagamentoGateway gateway;

    public PagamentoService(PagamentoGateway gateway) {
        this.gateway = gateway;
    }

    public void pagar(double valor) {
        System.out.println("--- Iniciando transação de compra ---");
        gateway.processarPagamento(valor);
        System.out.println("--- Transação finalizada ---\n");
    }
}
