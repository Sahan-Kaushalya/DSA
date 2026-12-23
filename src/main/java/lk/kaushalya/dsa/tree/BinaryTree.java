package lk.kaushalya.dsa.tree;

public class BinaryTree {
    Node root;

    public void addLeft(int data) {
        Node newNode = new Node(data);

        if (root == null) {
            root = newNode;
            return;
        }

        Node current = root;
        while (current.left != null) {
            current = current.left;
        }
        current.left = newNode;

    }
    public void addRight(int data) {
        Node newNode = new Node(data);

        if (root == null) {
            root = newNode;
            return;
        }

        Node current = root;
        while (current.right != null) {
            current = current.right;
        }
        current.right = newNode;
    }

    /// Recursive method to print the tree in forward order
    public void printForward(Node node){
//        Node current = root;
//        System.out.print("[ ");
//        while (current != null) {
//            System.out.print(current.data);
//            if(current.left != null){
//                System.out.print(", ");
//            }
//            current = current.left;
//        }
//        System.out.print(" ]");

        if(node == null){
            return;
        }

        System.out.print(node.data + " ");
        printForward(node.left);
    }

    /// Recursive method to print the tree in reverse order
    public void printReverse(Node node){
        if(node == null){
            return;
        }

        printReverse(node.left);
        System.out.print(node.data + " ");
    }

    /// Recursive method to perform inorder traversal of the tree
    /// Fist visit the left subtree, then the root node, and finally the right subtree
    /// This is also known as the "inorder" traversal
    public void InorderTraversal(Node node) {

        if (node == null) {
            return;
        }

        InorderTraversal(node.left);
        System.out.print(node.data + ", ");
        InorderTraversal(node.right);
    }

    // Test data for the binary tree
    public void addTestDataSet1(){
        root = new Node(1);
        root.left = new Node(2);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right = new Node(3);
        root.right.left = new Node(6);
        root.right.right = new Node(7);
    }

    class Node {
        int data;
        public Node left, right;

        public Node(int data) {
            this.data = data;
        }
    }
}


