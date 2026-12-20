package Demo;

import Stack.Stack;

public class MainStack {
    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();

        stack.push(30);
        stack.push(10);
        stack.push(50);
        stack.push(20);

        System.out.println("Stack awal (size = " + stack.size() + "):");
        stack.display();
        stack.displayTop();

        stack.insertionSort();
        System.out.println("Setelah insertionSort() ascending:");
        stack.display();

        stack.insertionSort(false);
        System.out.println("Setelah insertionSort(false) descending:");
        stack.display();

        System.out.println("Peek : " + stack.peek());
        System.out.println("Pop  : " + stack.pop());
        stack.display();
    }
}
