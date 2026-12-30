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

    private int max(int a, int b) {
        //return (a > b) ? a : b;
        return Math.max(a, b);
    }

    // insert
    public void insert(int value) {
        root = insert(root, value);
    }

    private Node insert(Node node, int value) {
        if (node == null) {
            return new Node(value);
        }

        if (value < node.data) {
            node.left = insert(node.left, value);
        } else if (value > node.data) {
            node.right = insert(node.right, value);
        } else {
            return node; // Duplicate values are not allowed

        }

        node.height = 1 + max(height(node.left), height(node.right));
        System.out.println("Node: " + node.data + ", Height: " + node.height + ", Balance: " + getBalance(node) + "after inserting " + value);

        return node;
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
