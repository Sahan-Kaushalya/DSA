package lk.kaushalya.dsa.tree;


public class BinaryTreeTest {
    public static void main(String[] args) {
        BinaryTree tree = new BinaryTree();
        tree.root = new Node(1);
        tree.root.left = new Node(2);
//        tree.root.right = new Node(3);
//        tree.root.left.left = new Node(4);
//        tree.root.left.right = new Node(5);
//        tree.root.right.left = new Node(6);
//        tree.root.right.right = new Node(7);
        tree.root.left.left = new Node(8);
        tree.root.left.left.left = new Node(9);
        tree.root.left.left.left.left = new Node(10);
        tree.root.left.left.left.left.left = new Node(11);
    }
}
