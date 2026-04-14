package org.example.bigo.mynode;

public class MyLinkedList {

    private Node head;

    public void addFirst (int value) {
        Node newNode = new Node(value);
        newNode.setNext(head);
        head = newNode;
    }

    public void add (int value) {
        Node newNode = new Node(value);

        if (head == null) {
            head = newNode;
            return;
        }

        Node current = head;

        while (current.getNext() != null) {
            current = current.getNext();
        }
        current.setNext(newNode);
    }

    public void printList() {
        Node current = head;
        while (current != null) {
            System.out.print(current.getValue() + " -> ");
            current = current.getNext();
        }
        System.out.println("null");
    }
}
