package org.example.bigo.record;

import java.util.List;

public record DadosPessoaCadastra(
        String nome,
        int idade,
        List<String> telefone
) {
}
