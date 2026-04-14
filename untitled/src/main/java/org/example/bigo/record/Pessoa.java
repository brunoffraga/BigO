package org.example.bigo.record;

import java.util.List;

public class Pessoa {

    private String nome;
    private int idade;
    private List<String> telefone;

    public Pessoa(String nome, int idade, List<String> telefone) {
        this.nome = nome;
        this.idade = idade;
        this.telefone = telefone;
    }

    public String nome() {
        return nome;
    }

    public int idade() {
        return idade;
    }

    public List<String> telefone() {
        return telefone;
    }
}
