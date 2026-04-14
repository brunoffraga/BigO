package org.example.bigo.o;

/*
    O(1)
    O(log n)
    O(n)
    O(n log n)
    O(n2)
    NxM
 */

public class O2NouON {
    private static int[] array;
    private static int[] array2;

    public static void main(String[] args) {
        quantidadeDoArray(1, 100);
        quantidadeDoArray2(100, 200);
        int meio = 6;
        System.out.println(buscaBinaria(150));
    }

    private static void quantidadeDoArray(int inicial, int valorArray) {
        array = new int[valorArray];

        for (int i = inicial; i < valorArray; i++)
            array[i] = i;


        System.out.println("Quantidade do array 1: " + array.length);
    }

    private static void quantidadeDoArray2(int inicial, int valorArray) {
        array2 = new int[valorArray];

        for (int i = inicial; i < valorArray; i++)
            array2[i] = i;


        System.out.println("Quantidade do array 2: " + array2.length);
    }



    private static int buscaBinaria(int alvo) {
        int inicial = 0;
        int fim =  array.length - 1;
        int fim2 =  array2.length - 1;

        while (inicial != fim) {
            System.out.println(inicial ++);

            if (array[inicial] == alvo)
                return alvo;

        }

        System.out.println("Fim de uma vetor");

        while (inicial != fim2) {
            System.out.println(inicial ++);

            if (array2[inicial] == 150)
                return alvo;

        }

        return -1;
    }
}
