package br.edu.ifpb.ads.padroes.atv1.rpg;

import br.edu.ifpb.ads.padroes.atv1.rpg.factory.*;

public class CriadorPersonagem {

    // Usando o Factory Method pra encapsular a escolha da fábrica
    private static PersonagemFactory selecionarFactory(String raca, String classe) {
        if (raca.equals("Humano")) {
            if (classe.equals("Guerreiro")) return new HumanoGuerreiroFactory();
            if (classe.equals("Mago")) return new HumanoMagoFactory();
            if (classe.equals("Arqueiro")) return new HumanoArqueiroFactory();
        } else if (raca.equals("Elfo")) {
            if (classe.equals("Guerreiro")) return new ElfoGuerreiroFactory();
            if (classe.equals("Mago")) return new ElfoMagoFactory();
            if (classe.equals("Arqueiro")) return new ElfoArqueiroFactory();
        } else if (raca.equals("Orc")) {
            if (classe.equals("Guerreiro")) return new OrcGuerreiroFactory();
            if (classe.equals("Mago")) return new OrcMagoFactory();
            if (classe.equals("Arqueiro")) return new OrcArqueiroFactory();
        }

        throw new IllegalArgumentException("Combinação inválida de Raça e Classe");
    }

    public static Personagem criarPersonagem(String nome, String raca, String classe) {
        // Obtém a factory correta pra a família de objetos
        PersonagemFactory factory = selecionarFactory(raca, classe);

        // Cria o Builder
        Personagem.Builder builder = new Personagem.Builder()
                .nome(nome)
                .raca(raca)
                .classe(classe);

        // Usa a factory pra preencher os dados (substitui todos os if/else de antes)
        factory.configurarAtributos(builder);

        builder.equipamento(factory.criarArma(), factory.criarArmadura())
                .habilidades(factory.criarHabilidades());

        // Retorna o objeto construído
        return builder.build();
    }

    // Refatoração usando Prototype (Clonagem)
    public static Personagem criarPersonagemEspecial(String nome, String raca, String classe) {
        // Cria um personagem base normal
        Personagem base = criarPersonagem(nome, raca, classe);

        // Clona o personagem
        Personagem especial = base.clone();

        // Aplica as modificações do "Lendário"
        especial.setNome(nome + " o Lendário");

        // Lógica específica pra upgrades
        if (raca.equals("Humano") && classe.equals("Guerreiro")) {
            especial.setVida(140);
            especial.setArma(new Arma("Excalibur", 35, "Espada"));
        }

        return especial;
    }
}