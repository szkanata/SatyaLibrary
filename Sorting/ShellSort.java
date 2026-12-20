package Sorting;

import Linkedlist.Linkedlist;
import Linkedlist.Node;

public class ShellSort {

    private static Node getNode(Node head, int index) {
        Node current = head;

        for (int i = 0; i < index; i++) {
            current = current.getNext();
        }

        return current;
    }

    public static void sort(Linkedlist list) {
        if (list.getHead() == null || !list.getHead().hasNext()) {
            return;
        }

        int size = list.getSize();

        for (int gap = size / 2; gap > 0; gap /= 2) {

            for (int i = gap; i < size; i++) {

                Node current = getNode(list.getHead(), i);
                int temp = current.getData();

                int j = i;

                while (j >= gap) {
                    Node previous = getNode(list.getHead(), j - gap);

                    if (previous.getData() <= temp) {
                        break;
                    }

                    Node target = getNode(list.getHead(), j);
                    target.setData(previous.getData());

                    j -= gap;
                }

                Node target = getNode(list.getHead(), j);
                target.setData(temp);
            }
        }
    }
}
