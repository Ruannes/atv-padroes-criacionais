package br.edu.ifpb.ads.padroes.atv1.rpg.factory;

import br.edu.ifpb.ads.padroes.atv1.rpg.Arma;
import br.edu.ifpb.ads.padroes.atv1.rpg.Armadura;
import br.edu.ifpb.ads.padroes.atv1.rpg.Personagem;

public class HumanoMagoFactory implements  PersonagemFactory{

    @Override
    public Arma criarArma() {
        return new Arma("Cajado Mágico", 15, "Cajado");
    }

    @Override
    public Armadura criarArmadura() {
        return new Armadura("Vestes Mágicas", 8, "Leve");
    }

    @Override
    public String[] criarHabilidades() {
        return new String[]{"Bola de Fogo", "Cura"};
    }

    @Override
    public void configurarAtributos(Personagem.Builder builder) {

        builder.atributos(6, 18, 8, 80, 150);
    }
}
