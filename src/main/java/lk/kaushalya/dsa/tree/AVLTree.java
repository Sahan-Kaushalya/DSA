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
        System.out.println("HEIGHT AFTER INSERTING " + value + ": " + node.height+" | BALANCE: " + getBalance(node));

        int balance = getBalance(node);

        // LL case
        if(balance > 1 && value < node.left.data) {
            // rotate RIGHT
            System.out.println(">>>> Rotating RIGHT for LL case after inserting " + value);
        }

        // RR case
        if(balance < -1 && value > node.right.data) {
            // rotate LEFT
            System.out.println(">>>> Rotating LEFT for RR case after inserting " + value);
        }

        // LR case
        if(balance > 1 && value > node.left.data){
            // 1st rotate LEFT
            // 2nd rotate RIGHT
            System.out.println(">>>> Rotating LEFT, then RIGHT for LR case after inserting " + value);
        }

        //RL case
        if(balance < -1 && value < node.right.data){
            // 1st rotate RIGHT
            // 2nd rotate LEFT
            System.out.println(">>>> Rotating RIGHT, then LEFT for RL case after inserting " + value);
        }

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
