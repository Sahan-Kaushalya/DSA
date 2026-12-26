package lk.kaushalya.dsa.tree;

public class BinarySearchTreeTest {
    public static void main(String[] args) {
        BinarySearchTree<Integer> tree = new BinarySearchTree<>();
        tree.insert(50);
        tree.insert(30);
        tree.insert(70);
        tree.insert(20);
        tree.insert(40);
        tree.insert(60);
        tree.insert(80);
        tree.insert(85);
        tree.insert(75);
        tree.insert(10);
        tree.insert(100);
        tree.insert(5);

        System.out.println("In-order Traversal:");
        tree.inOrder(); // output: 5, 10, 20, 30, 40, 50, 60, 70, 80, 100

        System.out.println("Searching for 40: " + tree.search(40)); // output: true
        System.out.println("Searching for 90: " + tree.search(90)); // output: false
        tree.remove(80);
        System.out.println("In-order Traversal after removing 80:");
        tree.inOrder();

        System.out.println("Descending Traversal:");
        tree.descend();
    }
}
