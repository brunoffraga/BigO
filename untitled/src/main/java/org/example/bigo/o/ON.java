package org.example.bigo.o;

import java.util.*;

public class ON {

    private static Set<Integer> array = new HashSet<>();

    public static void main(String[] args) {

        Random random = new Random();
        for (int i = 0; i < 10; i++) {
            int j = random.nextInt(25);
            System.out.print(j + ", ");
            array.add(j);
        }

        Optional<Integer> alvo = array.stream()
                .filter(i -> i == 15)
                .findFirst();

        if (alvo.isPresent()) {
            System.out.println("Número encontrado: " + alvo);
        } else {
            System.out.println("Número não encontrado.");
        }
    }
}
