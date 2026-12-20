package Stack;

public class Stack<T extends Comparable<T>> {
    private static class Node<T> {
        private final T value;
        private Node<T> next;

        private Node(T value) {
            this(value, null);
        }

        private Node(T value, Node<T> next) {
            this.value = value;
            this.next = next;
        }
    }

    private Node<T> top;
    private int size;

    public void push(T value) {
        top = new Node<>(value, top);
        size++;
    }

    public T pop() {
        if (isEmpty()) {
            throw new IllegalStateException("Stack kosong");
        }
        T value = top.value;
        top = top.next;
        size--;
        return value;
    }

    public T peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Stack kosong");
        }
        return top.value;
    }

    public void displayTop() {
        System.out.println(isEmpty() ? "Top: null" : "Top: " + top.value);
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("[]");
            return;
        }
        StringBuilder sb = new StringBuilder("[top -> ");
        Node<T> current = top;
        while (current != null) {
            sb.append(current.value);
            if (current.next != null) {
                sb.append(" -> ");
            }
            current = current.next;
        }
        sb.append("]");
        System.out.println(sb);
    }

    public boolean isEmpty() {
        return top == null;
    }

    public int size() {
        return size;
    }

    public void insertionSort() {
        insertionSort(true);
    }

    public void insertionSort(boolean ascending) {
        if (top == null || top.next == null) {
            return;
        }

        Node<T> sortedTop = null;
        Node<T> current = top;

        while (current != null) {
            Node<T> next = current.next;

            if (sortedTop == null || compare(current.value, sortedTop.value, ascending) <= 0) {
                current.next = sortedTop;
                sortedTop = current;
            } else {
                Node<T> search = sortedTop;
                while (search.next != null && compare(search.next.value, current.value, ascending) < 0) {
                    search = search.next;
                }
                current.next = search.next;
                search.next = current;
            }

            current = next;
        }

        top = sortedTop;
    }

    private int compare(T a, T b, boolean ascending) {
        int result = a.compareTo(b);
        if (ascending) {
            return result;
        } else {
            return -result;
        }
    }
} 