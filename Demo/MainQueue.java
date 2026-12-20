package Demo;

import Queue.EmptyQueueException;
import Queue.Queue;

public class MainQueue {
    public static void main(String[] args) {
        Queue<Integer> queue = new Queue<>();

        queue.enqueue(40);
        queue.enqueue(10);
        queue.enqueue(30);
        queue.enqueue(20);

        System.out.println("Size  : " + queue.getSize());
        System.out.println("Front : " + queue.getFront());
        System.out.println("Rear  : " + queue.getRear());

        queue.selectionSort();
        System.out.println("Setelah selectionSort() ascending, Front = " + queue.getFront() + ", Rear = " + queue.getRear());

        System.out.print("Dequeue semua elemen: ");
        while (!queue.isEmpty()) {
            System.out.print(queue.dequeue() + " ");
        }
        System.out.println();

        try {
            queue.dequeue();
        } catch (EmptyQueueException e) {
            System.out.println("Exception tertangkap: " + e.getMessage());
        }
    }
}
