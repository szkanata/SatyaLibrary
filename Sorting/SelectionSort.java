package Sorting;

import Linkedlist.Linkedlist;
import Linkedlist.Node;

public class SelectionSort {

    public static void sort(Linkedlist list) {
        Node current = list.getHead();

        while (current != null) {
            Node min = current;
            Node temp = current.getNext();

            while (temp != null) {
                if (temp.getData() < min.getData()) {
                    min = temp;
                }

                temp = temp.getNext();
            }

            int value = current.getData();
            current.setData(min.getData());
            min.setData(value);

            current = current.getNext();
        }
    }
}
