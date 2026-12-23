package lk.kaushalya.dsa.tree;

public class BinaryTree {
    Node root;

    public void add(int data) {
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

    class Node {
        int data;
        public Node left, right;

        public Node(int data) {
            this.data = data;
        }
    }
}


