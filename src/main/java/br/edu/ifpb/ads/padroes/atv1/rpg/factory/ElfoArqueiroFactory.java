package br.edu.ifpb.ads.padroes.atv1.rpg.factory;

import br.edu.ifpb.ads.padroes.atv1.rpg.Arma;
import br.edu.ifpb.ads.padroes.atv1.rpg.Armadura;
import br.edu.ifpb.ads.padroes.atv1.rpg.Personagem;

public class ElfoArqueiroFactory implements PersonagemFactory{
    @Override
    public Arma criarArma() {
        return new Arma("Arco Longo Élfico", 28, "Arco");
    }

    @Override
    public Armadura criarArmadura() {
        return new Armadura("Armadura de Couro Élfico",  14, "Média");
    }

    @Override
    public String[] criarHabilidades() {
        return new String[]{"Tiro Múltiplo", "Camuflagem"};
    }

    @Override
    public void configurarAtributos(Personagem.Builder builder) {
        builder.atributos(8, 16, 20, 90, 100);
    }
}
