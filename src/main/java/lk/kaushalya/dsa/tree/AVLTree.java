package lk.kaushalya.dsa.tree;

public class AVLTree {
    private Node root;

    // get height of the node
    private int height(Node node) {
        if (node == null) {
            return 0;
        }

        return node.height;
    }

    //get balance factor
    private int getBalance(Node node) {
        if (node == null) {
            return 0;
        }
        return height(node.left) - height(node.right);
    }

    // insert a node
    public void insert(int data) {

    }
    class Node {
        int data;
        int height;

        Node left;
        Node right;

        Node(int data) {
            this.data = data;
            this.height = 1;
        }
    }
}
