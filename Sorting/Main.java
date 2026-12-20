package Sorting;

import Linkedlist.Linkedlist;

public class Main {
    public static void main(String[] args) {
        Linkedlist list = new Linkedlist();

        list.insert(40);
        list.insert(10);
        list.insert(50);
        list.insert(20);
        list.insert(30);

        System.out.println("Sebelum Sorting:");
        list.display();

        BubbleSort.sort(list);

        System.out.println("Setelah Sorting:");
        list.display();
    }
}
