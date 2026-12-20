package Sorting;

import Linkedlist.Linkedlist;
import Linkedlist.Node;

public class QuickSort {

    private static void swap(Node a, Node b) {
        int temp = a.getData();
        a.setData(b.getData());
        b.setData(temp);
    }

    private static Node partition(Node low, Node high) {
        int pivot = high.getData();

        Node i = low;
        Node j = low;

        while (j != high) {
            if (j.getData() <= pivot) {
                swap(i, j);
                i = i.getNext();
            }

            j = j.getNext();
        }

        swap(i, high);

        return i;
    }

    private static void quickSortRecursive(Node low, Node high) {
        if (low == null || high == null || low == high || low == high.getNext()) {
            return;
        }

        Node pivot = partition(low, high);

        if (pivot != low && pivot.hasPrev()) {
            quickSortRecursive(low, pivot.getPrev());
        }

        if (pivot != high && pivot.hasNext()) {
            quickSortRecursive(pivot.getNext(), high);
        }
    }

    public static void sort(Linkedlist list) {
        if (list.getHead() == null || !list.getHead().hasNext()) {
            return;
        }

        quickSortRecursive(list.getHead(), list.getTail());
    }
}
