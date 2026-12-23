package lk.kaushalya.dsa.tree;


public class BinaryTreeTest {
    public static void main(String[] args) {
        BinaryTree tree = new BinaryTree();
//        tree.addLeft(1);
//        tree.addLeft(2);
//        tree.addRight(3);
//
//        System.out.println("Forward order:");
//        tree.printForward(tree.root);
//        System.out.println("\nReverse order:");
//        tree.printReverse(tree.root);

        tree.addTestDataSet1();
        tree.InorderTraversal(tree.root);
    }
}
