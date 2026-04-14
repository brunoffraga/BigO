package org.example.bigo.o;

public class O1 {

    private static int[] array = new int[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 0};

    public static void main(String[] args) {

        int alvo = numeroAlvo(9);
        if (alvo == -1) {
            System.out.println("Nenhum elemento encontrado");
            return;
        }
        System.out.println(alvo);

    }

    private static int numeroAlvo(int alvo) {
        int i = 0;

        while (i != array.length) {

            if (i == alvo)
                return array[i];

            i++;

        }

        return -1;
    }
}
