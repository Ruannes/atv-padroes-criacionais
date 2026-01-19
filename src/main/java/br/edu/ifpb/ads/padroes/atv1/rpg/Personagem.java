package br.edu.ifpb.ads.padroes.atv1.rpg;


public class Personagem implements Cloneable {

    private String nome;
    private String raca;
    private String classe;
    private int forca;
    private int inteligencia;
    private int agilidade;
    private int vida;
    private int mana;
    private Arma arma;
    private Armadura armadura;
    private String[] habilidades;


    // O construtor fica privado e recebe o Builder
    private Personagem(Builder builder) {

        this.nome = builder.nome;
        this.raca = builder.raca;
        this.classe = builder.classe;
        this.forca = builder.forca;
        this.inteligencia = builder.inteligencia;
        this.agilidade = builder.agilidade;
        this.vida = builder.vida;
        this.mana = builder.mana;
        this.arma = builder.arma;
        this.armadura = builder.armadura;
        this.habilidades = builder.habilidades;

    }

    public void setArma(Arma arma) {
        this.arma = arma;
    }

    public void setVida(int vida) {
        this.vida = vida;
    }


    // Implementação do Padrão Builder
    public static class Builder {

        private String nome;
        private String raca;
        private String classe;
        private int forca;
        private int inteligencia;
        private int agilidade;
        private int vida;
        private int mana;
        private Arma arma;
        private Armadura armadura;
        private String[] habilidades;

        public Builder nome(String nome) { this.nome = nome; return this; }

        public Builder raca(String raca) { this.raca = raca; return this; }

        public Builder classe(String classe) { this.classe = classe; return this; }


        // Helper para setar atributos de uma vez
        public Builder atributos(int forca, int inteligencia, int agilidade, int vida, int mana) {

            this.forca = forca;
            this.inteligencia = inteligencia;
            this.agilidade = agilidade;
            this.vida = vida;
            this.mana = mana;
            return this;
        }



        public Builder equipamento(Arma arma, Armadura armadura) {

            this.arma = arma;

            this.armadura = armadura;

            return this;

        }


        public Builder habilidades(String[] habilidades) {

            this.habilidades = habilidades;
            return this;
        }


        public Personagem build() {

            return new Personagem(this);
        }

    }


    public String getNome() {
        return nome;
    }

    public String getRaca() {
        return raca;
    }

    public String getClasse() {
        return classe;
    }

    public int getForca() {
        return forca;
    }

    public int getInteligencia() {
        return inteligencia;
    }

    public int getAgilidade() {
        return agilidade;
    }

    public int getVida() {
        return vida;
    }

    public int getMana() {
        return mana;
    }

    public Arma getArma() {
        return arma;
    }

    public Armadura getArmadura() {
        return armadura;
    }

    public String[] getHabilidades() {
        return habilidades;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }


    @Override

    public String toString() {

        return String.format("%s - %s %s (F:%d, I:%d, A:%d, V:%d, M:%d)",
                nome, raca, classe, forca, inteligencia, agilidade, vida, mana);
    }


    // Método clone para o Prototype
    @Override

    public Personagem clone() {

        try {
            return (Personagem) super.clone();

        } catch (CloneNotSupportedException e) {

            throw new RuntimeException("Erro ao clonar personagem", e);
        }
    }

}