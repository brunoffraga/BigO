package org.example.bigo.record;

import java.util.List;

public class cadastrarPessoa {

    Pessoa pessoa;

    public static void main(String[] args) {

        Pessoa pessoa0 = new Pessoa("Bruno", 32,
                List.of("1111")
        );
        Pessoa pessoa1 = new Pessoa("Marta", 37,
                List.of("2222", "2223")
        );
        Pessoa pessoa2 = new Pessoa("Chaves", 11,
                List.of("3333", "3334", "3335")
        );
        Pessoa pessoa3 = new Pessoa("Juliano", 1,
                List.of("4444")
        );
        Pessoa pessoa4 = new Pessoa("Baltazar", 1,
                List.of("5555", "5556")
        );

        List<Pessoa> listaPessoa = List.of(pessoa0, pessoa1, pessoa2, pessoa3, pessoa4);
        DetalhaLista lista = new DetalhaLista(listaPessoa);

        System.out.println(lista);

    }
}
