package br.edu.ifpb.ads.padroes.atv1.rpg.config;

public class ConfiguracaoJogo {

    // Instância estática privada (Singleton)
    private static ConfiguracaoJogo instance;

    private int nivelDificuldade;

    // Construtor privado pra evitar 'new ConfiguracaoJogo()' externo
    private ConfiguracaoJogo() {
        this.nivelDificuldade = 1;
    }

    // Método de acesso global
    public static synchronized ConfiguracaoJogo getInstance() {
        if (instance == null) {
            instance = new ConfiguracaoJogo();
        }
        return instance;
    }

    public int getNivelDificuldade() {
        return nivelDificuldade;
    }

    public void setNivelDificuldade(int nivel) {
        this.nivelDificuldade = nivel;
    }
}
