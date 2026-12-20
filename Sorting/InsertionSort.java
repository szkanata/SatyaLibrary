package Sorting;

import Linkedlist.Linkedlist;
import Linkedlist.Node;

public class InsertionSort {

    public static void sort(Linkedlist list) {
        if (list.getHead() == null || !list.getHead().hasNext()) {
            return;
        }

        Node sorted = null;
        Node current = list.getHead();

        while (current != null) {
            Node nextNode = current.getNext();
            current.setPrev(null);
            current.setNext(null);

            if (sorted == null || current.getData() < sorted.getData()) {
                current.setNext(sorted);
                if (sorted != null) {
                    sorted.setPrev(current);
                }
                sorted = current;
            } else {
                Node temp = sorted;

                while (temp.hasNext() && temp.getNext().getData() <= current.getData()) {
                    temp = temp.getNext();
                }

                Node after = temp.getNext();
                current.setNext(after);
                current.setPrev(temp);
                temp.setNext(current);
                if (after != null) {
                    after.setPrev(current);
                }
            }

            current = nextNode;
        }

        list.setHead(sorted);
        Node tail = sorted;
        while (tail != null && tail.hasNext()) {
            tail = tail.getNext();
        }
        list.setTail(tail);
    }
}
