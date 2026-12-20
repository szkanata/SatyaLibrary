package Demo;

import Linkedlist.Linkedlist;
import Sorting.QuickSort;

public class MainList {
    public static void main(String[] args) {
        Linkedlist list = new Linkedlist();

        list.insert(30);
        list.insert(10);
        list.insert(50);
        list.insert(20);
        list.insertAt(2, 40);

        System.out.println("Isi Linkedlist awal (size = " + list.getSize() + "):");
        list.display();

        System.out.println("Tampilan terbalik:");
        list.displayReverse();

        list.delete(50);
        System.out.println("Setelah delete(50):");
        list.display();

        list.bubbleSort();
        System.out.println("Setelah bubbleSort() ascending:");
        list.display();

        list.insert(5);
        list.insert(25);
        QuickSort.sort(list);
        System.out.println("Setelah insert(5, 25) & Sorting.QuickSort:");
        list.display();
    }
}
