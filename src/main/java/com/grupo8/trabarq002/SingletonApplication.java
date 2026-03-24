package com.grupo8.trabarq002;

import java.util.ArrayList;
import java.util.List;

class Aluno {
    private String nome;
    private int idade;

    public Aluno(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    @Override
    public String toString() {
        return "Nome: " + nome + "\nIdade: " + idade + "\n";
    }
}

class BancoDeDados {
    private static BancoDeDados instancia;
    private List<Aluno> alunos;

    private BancoDeDados() {
        alunos = new ArrayList<>();
    }

    public static BancoDeDados getInstance() {
        if (instancia == null) {
            instancia = new BancoDeDados();
        }
        return instancia;
    }

    public void adicionarAluno(String nome, int idade) {
        alunos.add(new Aluno(nome, idade));
    }

    public void listarAlunos() {
        System.out.println("Lista de alunos:");
        for (Aluno aluno : alunos) {
            System.out.println(aluno);
        }
    }
}

public class SingletonApplication {
    public static void main(String[] args) {
        BancoDeDados db1 = BancoDeDados.getInstance();
        BancoDeDados db2 = BancoDeDados.getInstance();

        db1.adicionarAluno("Ana", 20);
        db2.adicionarAluno("Carlos", 22);

        db1.listarAlunos();

        System.out.println("\ndb1 e db2 apontam para o mesmo objeto? " + (db1 == db2));
    }
}
