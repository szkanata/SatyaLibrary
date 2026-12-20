package Sorting;

import Linkedlist.Linkedlist;
import Linkedlist.Node;

public class BubbleSort {

    public static void sort(Linkedlist list) {
        if (list.getHead() == null || !list.getHead().hasNext()) {
            return;
        }

        boolean swapped;

        do {
            swapped = false;
            Node current = list.getHead();

            while (current.hasNext()) {
                if (current.getData() > current.getNext().getData()) {
                    int temp = current.getData();
                    current.setData(current.getNext().getData());
                    current.getNext().setData(temp);

                    swapped = true;
                }

                current = current.getNext();
            }

        } while (swapped);
    }
}
