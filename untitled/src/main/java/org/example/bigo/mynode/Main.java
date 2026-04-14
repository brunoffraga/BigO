package org.example.bigo.mynode;

public class Main {

    public static void main(String[] args) {
        MyLinkedList list = new MyLinkedList();

        list.addFirst(3);
        list.addFirst(1);
        list.add(5);
        list.add(7);

        list.printList();
    }
}
