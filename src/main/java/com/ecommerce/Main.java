package com.ecommerce;

import com.ecommerce.adapters.*;
import com.ecommerce.core.PagamentoGateway;
import com.ecommerce.core.PagamentoService;
import org.picocontainer.DefaultPicoContainer;
import org.picocontainer.MutablePicoContainer;

public class Main {
    public static void main(String[] args) {

        MutablePicoContainer pico = new DefaultPicoContainer();

        // Registra a classe de serviço
        pico.addComponent(PagamentoService.class);

        System.out.println("=== CENÁRIO 1: Pagando com PayPal ===");
        // Configura o container para usar PayPal como a implementação de PagamentoGateway
        pico.addComponent(PagamentoGateway.class, PayPalAdapter.class);

        // Obtém o serviço
        PagamentoService servicoPayPal = pico.getComponent(PagamentoService.class);
        servicoPayPal.pagar(150.00);

        //  Trocando a implementação em tempo de execução

        System.out.println("=== CENÁRIO 2: Pagando com Stripe ===");
        // Remove a implementação antiga e adiciona a nova
        pico.removeComponent(PagamentoGateway.class);
        pico.addComponent(PagamentoGateway.class, StripeAdapter.class);

        PagamentoService servicoStripe = pico.getComponent(PagamentoService.class);
        servicoStripe.pagar(200.50);

        // Trocando novamente

        System.out.println("=== CENÁRIO 3: Pagando com PagSeguro ===");
        pico.removeComponent(PagamentoGateway.class);
        pico.addComponent(PagamentoGateway.class, PagSeguroAdapter.class);

        PagamentoService servicoPagSeguro = pico.getComponent(PagamentoService.class);
        servicoPagSeguro.pagar(89.90);
    }
}
