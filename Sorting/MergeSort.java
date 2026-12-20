package Sorting;

import Linkedlist.Linkedlist;
import Linkedlist.Node;

public class MergeSort {

    private static Node middle(Node node) {
        Node slow = node;
        Node fast = node.getNext();

        while (fast != null && fast.hasNext()) {
            slow = slow.getNext();
            fast = fast.getNext().getNext();
        }

        return slow;
    }

    public static void sort(Linkedlist list) {
        Node sortedHead = mergeSortRecursive(list.getHead());
        if (sortedHead != null) {
            sortedHead.setPrev(null);
        }
        list.setHead(sortedHead);

        Node tail = sortedHead;
        while (tail != null && tail.hasNext()) {
            tail = tail.getNext();
        }
        list.setTail(tail);
    }

    private static Node mergeSortRecursive(Node node) {
        if (node == null || !node.hasNext()) {
            return node;
        }

        Node mid = middle(node);
        Node secondHalf = mid.getNext();

        mid.setNext(null);
        if (secondHalf != null) {
            secondHalf.setPrev(null);
        }

        Node left = mergeSortRecursive(node);
        Node right = mergeSortRecursive(secondHalf);

        return merge(left, right);
    }

    private static Node merge(Node left, Node right) {
        Node dummy = new Node(0);
        Node tail = dummy;

        while (left != null && right != null) {
            if (left.getData() <= right.getData()) {
                tail.setNext(left);
                left.setPrev(tail);
                left = left.getNext();
            } else {
                tail.setNext(right);
                right.setPrev(tail);
                right = right.getNext();
            }

            tail = tail.getNext();
        }

        Node remaining = (left != null) ? left : right;
        tail.setNext(remaining);
        if (remaining != null) {
            remaining.setPrev(tail);
        }

        Node head = dummy.getNext();
        if (head != null) {
            head.setPrev(null);
        }
        return head;
    }
}
