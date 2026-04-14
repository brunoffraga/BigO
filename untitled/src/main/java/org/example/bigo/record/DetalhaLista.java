package org.example.bigo.record;

import java.util.List;
import java.util.stream.Collectors;

public record DetalhaLista(List<Pessoa> listaPessoa) {

    @Override
    public String toString() {
        return listaPessoa.stream()
                .filter(p -> p.idade() >= 18)
                .map(p -> p.nome() + " - " + p.idade() + " - \nTelefone" + p.telefone())
                .collect(Collectors.joining(", \n\n", "Maiores: ", ""));
    }

}
