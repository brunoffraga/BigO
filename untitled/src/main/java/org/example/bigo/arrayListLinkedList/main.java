package org.example.bigo.arrayListLinkedList;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;

public class main {
    private static List<Integer> arrayList = new ArrayList<>();
    private static List<Integer> linkedList  = new LinkedList<>();

    public static void main(String[] args) {

        for (int i = 0; i < 1000; i++) {
            arrayList.add(i);
            linkedList .add(i);
        }

        System.out.println(arrayList.get(500));
        System.out.println(linkedList .get(500));

        arrayList.remove(500);
        linkedList .remove(500);
        arrayList.remove(0);
        linkedList .remove(0);


    }

    public void imprime(LinkedList<Integer> list){
        int i = arrayList.stream().filter(n -> n == 500)
                .findFirst().orElse(0);
            System.out.println(i);

        int j = linkedList.stream().filter(n -> n == 500)
                .findFirst().orElse(0);
            System.out.println(j);
    }
}
