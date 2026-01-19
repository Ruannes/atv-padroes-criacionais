package br.edu.ifpb.ads.padroes.atv1.rpg.factory;

import br.edu.ifpb.ads.padroes.atv1.rpg.Arma;
import br.edu.ifpb.ads.padroes.atv1.rpg.Armadura;
import br.edu.ifpb.ads.padroes.atv1.rpg.Personagem;

public interface PersonagemFactory {
    Arma criarArma();
    Armadura criarArmadura();
    String[] criarHabilidades();
    // Recebe o builder pra preencher os atributos numéricos (Força, vida, etc)
    void configurarAtributos(Personagem.Builder builder);
}
