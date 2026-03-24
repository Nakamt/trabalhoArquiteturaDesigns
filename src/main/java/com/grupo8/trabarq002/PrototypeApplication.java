package com.grupo8.trabarq002;

class Personagem implements Cloneable {
    private String nome;
    private String classe;
    private int nivel;
    private int vida;
    private int ataque;

    public Personagem(String nome, String classe, int nivel, int vida, int ataque) {
        this.nome = nome;
        this.classe = classe;
        this.nivel = nivel;
        this.vida = vida;
        this.ataque = ataque;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    @Override
    public Personagem clone() {
        try {
            return (Personagem) super.clone();
        } catch (CloneNotSupportedException e) {
            return null;
        }
    }

    @Override
    public String toString() {
        return "Personagem:" + "\n- Nome: " + nome + "\n- Classe: " + classe + "\n- Nível: " + nivel + "\n- Vida: " + vida + "\n- Ataque: " + ataque;
    }
}

public class PrototypeApplication {
    public static void main(String[] args) {
        Personagem personagemBase = new Personagem("Piazinho Base", "ChimarraoMagico", 1, 100, 20);

        Personagem clone1 = personagemBase.clone();
        clone1.setNome("Mitsuo");

        Personagem clone2 = personagemBase.clone();
        clone2.setNome("TerereMortal");

        Personagem clone3 = personagemBase.clone();
        clone3.setNome("PiaDoDjanho");

        System.out.println("PERSONAGEM BASE:");
        System.out.println(personagemBase);

        System.out.println("\n=== Clone 1 ===");
        System.out.println(clone1);

        System.out.println("\n=== Clone 2 ===");
        System.out.println(clone2);

        System.out.println("\n=== Clone 3 ===");
        System.out.println(clone3);
    }
}
