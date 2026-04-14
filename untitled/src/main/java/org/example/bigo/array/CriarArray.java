package org.example.bigo.array;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

public class CriarArray {

    public static void main(String[] args) {
        Random random = new Random();

        //cria a lista e já insere o numéro.
        List<Integer> list = random
                .ints(5, 0, 10)
                .boxed()
                .collect(Collectors.toList());

        //imprime
        list.forEach(n -> System.out.print(n + " "));

    }
}
