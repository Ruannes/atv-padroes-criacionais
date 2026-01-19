package br.edu.ifpb.ads.padroes.atv1.rpg.factory;

import br.edu.ifpb.ads.padroes.atv1.rpg.Arma;
import br.edu.ifpb.ads.padroes.atv1.rpg.Armadura;
import br.edu.ifpb.ads.padroes.atv1.rpg.Personagem;

public class OrcMagoFactory implements PersonagemFactory {
    @Override
    public Arma criarArma() {
        return new Arma("Cajado Tribal", 12, "Cajado");
    }

    @Override
    public Armadura criarArmadura() {
        return new Armadura("Vestes Xamânicas", 6, "Leve");
    }

    @Override
    public String[] criarHabilidades() {
        return new String[]{"Magia Sombria", "Invocação"};
    }

    @Override
    public void configurarAtributos(Personagem.Builder builder) {
        builder.atributos(10, 14, 6, 100, 120);
    }
}
