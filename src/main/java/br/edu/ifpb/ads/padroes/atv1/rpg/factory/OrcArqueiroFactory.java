package br.edu.ifpb.ads.padroes.atv1.rpg.factory;

import br.edu.ifpb.ads.padroes.atv1.rpg.Arma;
import br.edu.ifpb.ads.padroes.atv1.rpg.Armadura;
import br.edu.ifpb.ads.padroes.atv1.rpg.Personagem;

public class OrcArqueiroFactory implements  PersonagemFactory{
    @Override
    public Arma criarArma() {
        return new Arma("Arco de Osso", 24, "Arco");
    }

    @Override
    public Armadura criarArmadura() {
        return new Armadura("Couro de Besta",  16, "Média");
    }

    @Override
    public String[] criarHabilidades() {
        return new String[]{"Tiro Brutal", "Intimidação"};
    }

    @Override
    public void configurarAtributos(Personagem.Builder builder) {
        builder.atributos(14, 8, 12, 120, 40);
    }
}
