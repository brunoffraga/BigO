package org.example.bigo.lifofifo;

public class lifoFifo {

    // array interno
    int[] elemento;
    int topo;

    public lifoFifo (int capacidade) {
        elemento = new int[capacidade];
        topo = -1;
    }

    public void push (int valor) {
        if (topo == elemento.length - 1) {
            System.out.println( "Stack cheida!");
            return;
        }
        topo++;
        elemento[topo] = valor;
    }

    public int pop () {
        if (isEmpty()) {
            System.out.println( "Stack cheida!");
            return -1;
        }
        return elemento[topo--];
    }

    public int peek () {
        if (isEmpty()) {
            return -1;
        }
        return elemento[topo];
    }

    public boolean isEmpty () {
        return topo == -1;
    }

    public static void main(String[] args) {

        lifoFifo pilha = new lifoFifo(5);

        pilha.push(10);
        pilha.push(20);
        pilha.push(30);

        System.out.println("Topo: " + pilha.peek());
        System.out.println("Removido: " + pilha.pop());
        System.out.println("TopoTopo" + pilha.peek());
    }


}
