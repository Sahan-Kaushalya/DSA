package lk.kaushalya.dsa.tree;


public class BinaryTreeTest {
    public static void main(String[] args) {
        BinaryTree tree = new BinaryTree();
        tree.add(10);
        tree.add(20);
        tree.add(30);

        System.out.println("Forward order:");
        tree.printForward(tree.root);
        System.out.println("\nReverse order:");
        tree.printReverse(tree.root);
    }
}
