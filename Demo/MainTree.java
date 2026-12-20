package Demo;

import Tree.Tree;

public class MainTree {
    public static void main(String[] args) {
        Tree tree = new Tree();

        for (int i = 1; i <= 7; i++) {
            tree.insert(i);
        }

        System.out.println("Height levels: " + tree.getHeight());
        System.out.print("Preorder   : ");
        tree.displayPreorder();
        System.out.print("Inorder    : ");
        tree.displayInorder();
        System.out.print("Postorder  : ");
        tree.displayPostorder();
        System.out.print("LevelOrder : ");
        tree.displayLevelOrder();

        System.out.println("Delete 2   : " + tree.delete(2));
        System.out.print("LevelOrder setelah delete(2): ");
        tree.displayLevelOrder();
        System.out.println("Height levels sekarang: " + tree.getHeight());
    }
}
