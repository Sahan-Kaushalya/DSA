package lk.kaushalya.dsa.tree;


public class BinaryTreeTest {
    public static void main(String[] args) {
        BinaryTree<Integer> tree = new BinaryTree();
        System.out.println();
        System.out.println("Binary Tree");
        System.out.println("Is the tree empty? " + tree.isEmpty());
        System.out.println("Height of the tree: " + tree.height());
        System.out.println("Size of the tree: " + tree.size());
        tree.insert(1);
        tree.insert(2);
        tree.insert(3);
        tree.insert(4);
        tree.insert(5);

        System.out.println("In-order Traversal:");
        tree.inOrderTraversal(); // output: 2 4 5 3 1
        System.out.println("Pre-order Traversal:");
        tree.preOrderTraversal(); // output: 1 2 3 4 5
        System.out.println("Post-order Traversal:");
        tree.postOrderTraversal(); // output: 5 4 3 2 1
        System.out.println("Size of the tree: " + tree.size());
        System.out.println("Is the tree empty? " + tree.isEmpty());
        System.out.println("Height of the tree: " + tree.height());
        System.out.println("Search for 3: " + tree.search(3));
        System.out.println("Search for 6: " + tree.search(6));
    }
}
