package lk.kaushalya.dsa.tree;

public class BinarySearchTree<T extends Comparable<T>> {
    Node<T> root;

    // Insert a new node with the given data into the BST
    public void insert(T data) {
        root = insert(root, data);
    }

    private Node<T> insert(Node<T> current, T value) {
        if (current == null) {
            return new Node<>(value);

        }
        int result = value.compareTo(current.data);

        if (result < 0) {
            current.left = insert(current.left, value);
        } else {
            current.right = insert(current.right, value);
        }

        return current;
    }

    // Perform in-order traversal of the BST and print the elements
    public void inOrder() {
        StringBuilder result = new StringBuilder();
        inOrder(root, result);
        System.out.println(result);
    }

    private void inOrder(Node<T> current, StringBuilder result) {
        if (current == null) {
            return;
        }

        inOrder(current.left, result);

        if (result.length() > 0) {
            result.append(", ");
        }

        result.append(current.data);
        inOrder(current.right, result);
    }

    // Search for a node with the given data in the BST
    public boolean search(T data) {
        return search(root, data);
    }

    private boolean search(Node<T> current, T value) {
        if (current == null) {
            return false;
        }

        int result = value.compareTo(current.data);

        if (result == 0) {
            return true;
        }

        if (result < 0) {
            return search(current.left, value);
        }

        return search(current.right, value);
    }



    class Node<T> {
        private T data;
        private Node<T> left, right;

        public Node(T data) {
            this.data = data;
        }
    }
}
