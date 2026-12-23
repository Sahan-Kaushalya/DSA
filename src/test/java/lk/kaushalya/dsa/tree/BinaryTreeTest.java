package lk.kaushalya.dsa.tree;


public class BinaryTreeTest {
    public static void main(String[] args) {
        BinaryTree<Integer> tree = new BinaryTree();
        tree.insert(1);
        tree.insert(2);
        tree.insert(3);
        tree.insert(4);
        tree.insert(5);

        tree.inOrderTraversal(); // Output: 4 2 5 1 3
    }
}
