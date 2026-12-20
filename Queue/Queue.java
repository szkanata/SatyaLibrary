package Queue;

public class Queue<T> {
    private static class Node<T> {
        private T data;
        private Node<T> next;

        private Node(T data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node<T> first;
    private Node<T> last;
    private int size;

    public Queue() {
        this.first = null;
        this.last = null;
        this.size = 0;
    }

    public void enqueue(T data) {
        Node<T> newNode = new Node<>(data);

        if (isEmpty()) {
            first = newNode;
            last = newNode;
        } else {
            last.next = newNode;
            last = newNode;
        }
        size++;
    }

    public T dequeue() {
        if (isEmpty()) {
            throw new EmptyQueueException("Queue kosong, tidak bisa dequeue.");
        }

        T removedData = first.data;
        first = first.next;
        size--;

        if (first == null) {
            last = null;
        }

        return removedData;
    }

    public T getFront() {
        if (isEmpty()) {
            throw new EmptyQueueException("Queue kosong.");
        }
        return first.data;
    }

    public T getRear() {
        if (isEmpty()) {
            throw new EmptyQueueException("Queue kosong.");
        }
        return last.data;
    }

    public boolean isEmpty() {
        return first == null;
    }

    public int getSize() {
        return size;
    }

    public void selectionSort() {
        selectionSort(true);
    }

    public void selectionSort(boolean ascending) {
        selectionSort(null, ascending);
    }

    public void selectionSort(Comparator<? super T> comparator) {
        selectionSort(comparator, true);
    }

    public void selectionSort(Comparator<? super T> comparator, boolean ascending) {
        if (isEmpty() || first.next == null) {
            return;
        }

        Node<T> current = first;
        while (current != null) {
            Node<T> target = current;
            Node<T> runner = current.next;

            while (runner != null) {
                int cmp = compare(runner.data, target.data, comparator);
                boolean shouldSelect;
                if (ascending) {
                    shouldSelect = cmp < 0;
                } else {
                    shouldSelect = cmp > 0;
                }

                if (shouldSelect) {
                    target = runner;
                }
                runner = runner.next;
            }

            if (target != current) {
                T temp = current.data;
                current.data = target.data;
                target.data = temp;
            }

            current = current.next;
        }
    }

    @SuppressWarnings("unchecked")
    private int compare(T a, T b, Comparator<? super T> comparator) {
        if (comparator != null) {
            return comparator.compare(a, b);
        }
        if (a == null || b == null) {
            throw new NullPointerException("Data tidak boleh null saat sorting tanpa Comparator.");
        }
        if (!(a instanceof Comparable)) {
            throw new IllegalStateException("Tipe data harus mengimplementasikan Comparable atau gunakan Comparator.");
        }
        return ((Comparable<? super T>) a).compareTo(b);
    }
}