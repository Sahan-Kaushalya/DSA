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

    class Node {
        int data;
        public Node left, right;

        public Node(int data) {
            this.data = data;
        }
    }
}


