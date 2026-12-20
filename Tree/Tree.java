package Tree;

import Queue.Queue;

public class Tree {
    private Node root;

    public Tree() {
        this.root = null;
    }

    public boolean isEmpty() {
        return root == null;
    }

    public Node getRoot() {
        return root;
    }

    public void insert(int data) {
        Node newNode = new Node(data);

        if (root == null) {
            root = newNode;
            return;
        }

        Queue<Node> queue = new Queue<>();
        queue.enqueue(root);

        while (!queue.isEmpty()) {
            Node current = queue.dequeue();

            if (!current.hasLeft()) {
                current.setLeft(newNode);
                return;
            } else {
                queue.enqueue(current.getLeft());
            }

            if (!current.hasRight()) {
                current.setRight(newNode);
                return;
            } else {
                queue.enqueue(current.getRight());
            }
        }
    }

    public boolean delete(int data) {
        if (root == null) {
            return false;
        }

        if (!root.hasLeft() && !root.hasRight()) {
            if (root.getData() == data) {
                root = null;
                return true;
            }
            return false;
        }

        Queue<Node> queue = new Queue<>();
        queue.enqueue(root);

        Node target = null;
        Node lastNode = null;
        Node lastParent = null;

        while (!queue.isEmpty()) {
            lastNode = queue.dequeue();

            if (lastNode.getData() == data && target == null) {
                target = lastNode;
            }

            if (lastNode.hasLeft()) {
                lastParent = lastNode;
                queue.enqueue(lastNode.getLeft());
            }

            if (lastNode.hasRight()) {
                lastParent = lastNode;
                queue.enqueue(lastNode.getRight());
            }
        }

        if (target == null) {
            return false;
        }

        target.setData(lastNode.getData());

        if (lastParent.getRight() == lastNode) {
            lastParent.setRight(null);
        } else if (lastParent.getLeft() == lastNode) {
            lastParent.setLeft(null);
        }

        return true;
    }

    public void displayPreorder() {
        if (root == null) {
            System.out.println("Tree kosong");
            return;
        }
        preorder(root);
        System.out.println();
    }

    private void preorder(Node node) {
        if (node == null) {
            return;
        }
        System.out.print(node.getData() + " ");
        preorder(node.getLeft());
        preorder(node.getRight());
    }

    public void displayInorder() {
        if (root == null) {
            System.out.println("Tree kosong");
            return;
        }
        inorder(root);
        System.out.println();
    }

    private void inorder(Node node) {
        if (node == null) {
            return;
        }
        inorder(node.getLeft());
        System.out.print(node.getData() + " ");
        inorder(node.getRight());
    }

    public void displayPostorder() {
        if (root == null) {
            System.out.println("Tree kosong");
            return;
        }
        postorder(root);
        System.out.println();
    }

    private void postorder(Node node) {
        if (node == null) {
            return;
        }
        postorder(node.getLeft());
        postorder(node.getRight());
        System.out.print(node.getData() + " ");
    }

    public void displayLevelOrder() {
        if (root == null) {
            System.out.println("Tree kosong");
            return;
        }

        Queue<Node> queue = new Queue<>();
        queue.enqueue(root);

        while (!queue.isEmpty()) {
            Node current = queue.dequeue();
            System.out.print(current.getData() + " ");

            if (current.hasLeft()) {
                queue.enqueue(current.getLeft());
            }
            if (current.hasRight()) {
                queue.enqueue(current.getRight());
            }
        }
        System.out.println();
    }

    public int getHeight() {
        return calculateHeight(root);
    }

    private int calculateHeight(Node node) {
        if (node == null) {
            return 0;
        }
        int leftHeight = calculateHeight(node.getLeft());
        int rightHeight = calculateHeight(node.getRight());
        return 1 + Math.max(leftHeight, rightHeight);
    }
}
