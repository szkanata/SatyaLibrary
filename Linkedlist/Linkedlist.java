package Linkedlist;

public class Linkedlist {
    private Node head;
    private Node tail;
    private int size;

    public Linkedlist() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    public void insert(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.setNext(newNode);
            newNode.setPrev(tail);
            tail = newNode;
        }
        size++;
    }

    public void insertAt(int index, int data) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Index di luar jangkauan: " + index);
        }

        if (index == size) {
            insert(data);
            return;
        }

        Node newNode = new Node(data);

        if (index == 0) {
            newNode.setNext(head);
            head.setPrev(newNode);
            head = newNode;
        } else {
            Node current;
            if (index <= size / 2) {
                current = head;
                for (int i = 0; i < index; i++) {
                    current = current.getNext();
                }
            } else {
                current = tail;
                for (int i = size - 1; i > index; i--) {
                    current = current.getPrev();
                }
            }

            Node prevNode = current.getPrev();
            newNode.setPrev(prevNode);
            newNode.setNext(current);
            prevNode.setNext(newNode);
            current.setPrev(newNode);
        }
        size++;
    }

    public boolean delete(int data) {
        Node current = head;

        while (current != null && current.getData() != data) {
            current = current.getNext();
        }

        if (current == null) {
            return false;
        }

        if (current == head && current == tail) {
            head = null;
            tail = null;
        } else if (current == head) {
            head = head.getNext();
            head.setPrev(null);
        } else if (current == tail) {
            tail = tail.getPrev();
            tail.setNext(null);
        } else {
            current.unlink();
        }

        size--;
        return true;
    }

    public void bubbleSort() {
        bubbleSort(true);
    }

    public void bubbleSort(boolean ascending) {
        if (head == null || !head.hasNext()) {
            return;
        }

        boolean swapped;
        Node lastSorted = null;

        do {
            swapped = false;
            Node current = head;

            while (current.getNext() != lastSorted) {
                Node nextNode = current.getNext();
                boolean shouldSwap = ascending
                        ? current.getData() > nextNode.getData()
                        : current.getData() < nextNode.getData();

                if (shouldSwap) {
                    int temp = current.getData();
                    current.setData(nextNode.getData());
                    nextNode.setData(temp);
                    swapped = true;
                }
                current = nextNode;
            }
            lastSorted = current;
        } while (swapped);
    }

    public void display() {
        if (head == null) {
            System.out.println("List kosong");
            return;
        }

        Node current = head;
        while (current != null) {
            System.out.print(current.getData());
            if (current.hasNext()) {
                System.out.print(" <-> ");
            }
            current = current.getNext();
        }
        System.out.println();
    }

    public void displayReverse() {
        if (tail == null) {
            System.out.println("List kosong");
            return;
        }

        Node current = tail;
        while (current != null) {
            System.out.print(current.getData());
            if (current.hasPrev()) {
                System.out.print(" <-> ");
            }
            current = current.getPrev();
        }
        System.out.println();
    }

    public int getSize() {
        return size;
    }

    public Node getHead() {
        return head;
    }

    public void setHead(Node head) {
        this.head = head;
    }

    public Node getTail() {
        return tail;
    }

    public void setTail(Node tail) {
        this.tail = tail;
    }
}
