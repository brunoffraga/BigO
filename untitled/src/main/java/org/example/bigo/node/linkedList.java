package org.example.bigo.node;

public class linkedList {

    private static Node inicio;
    private static Node fim;

    public static void main(String[] args) {

        delete();

        for( int i = 0; i <= 10; i++ ){
            enfileirar(i * 10);
        }

        delete();
        mostraPrimeiroFila();
        System.out.println();
        delete();
        mostrar();

    }

    private static void enfileirar(int valor) {
        Node novo = new Node(valor);

        if(isEmpty()) {
            inicio = novo;
            fim = novo;
            return;
        }

        fim.proximo = novo;
        fim = novo;
    }

    private static void mostraPrimeiroFila() {
        Node primeiro = inicio;
        System.out.println("Primeiro Fila: " + primeiro.valor);
    }

    private static void mostrar() {
        Node atual = inicio;

        while (atual != null) {
            System.out.println(atual.valor + " -> ");
            atual = atual.proximo;
        }

        System.out.println("null");
    }

    private static void delete() {

        if (inicio == null) {
            System.out.println("Nenhum elemento encontrado");
            return;
        }

        inicio = inicio.proximo;

        if (inicio == null) {
            fim = null;
        }
    }

    public static boolean isEmpty(){
        return inicio == null;
    }

    private static class Node {
        int valor;
        Node proximo;

        public Node(int valor) {
            this.valor = valor;
        }
    }

}


