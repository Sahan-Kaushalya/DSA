package lk.kaushalya.dsa.tree;

public class AVLTreeTest {
    public static void main(String[] args) {
        AVLTree avlTree = new AVLTree();
        avlTree.insert(50);
        avlTree.insert(20);
        avlTree.insert(80);
        avlTree.insert(5);
        avlTree.insert(10);
        avlTree.insert(30);
        avlTree.insert(75);
        avlTree.insert(15);
        avlTree.insert(90);
        avlTree.insert(22);

        System.out.println("AVL Tree In-Order Traversal:");
        avlTree.inOrder();

        System.out.println("AVL Tree Pre-Order Traversal:");
        avlTree.preOrder();

        avlTree.delete(50);
        System.out.println("AVL Tree In-Order Traversal after deleting 50:");
        avlTree.inOrder();

        avlTree.delete(22);
        System.out.println("AVL Tree In-Order Traversal after deleting 22:");
        avlTree.inOrder();
    }
}
