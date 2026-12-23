package lk.kaushalya.dsa.tree;

public class BinaryTree<T> {
    Node<T> root;

    public void insert(T value) {
        root = insert(root, value, 0);
    }

    // Recursively insert a value into the binary tree
    private Node<T> insert(Node<T> node, T value, int level) {
        if (node == null) {
            return new Node<>(value);
        }

        if (level % 2 == 0) {
            System.out.println("Inserting " + value + " to the left of " + node.data);
            node.left = insert(node.left, value, level + 1);
        } else {
            System.out.println("Inserting " + value + " to the right of " + node.data);
            node.right = insert(node.right, value, level + 1);
        }

        return node;
    }

    public void inOrderTraversal() {
        inOrderTraversal(root);
        System.out.println();
    }

    // Recursively perform in-order traversal of the binary tree
    private void inOrderTraversal(Node<T> node) {
        if (node == null) {
            return;
        }

        inOrderTraversal(node.left);
        System.out.print(node.data + " ");
        inOrderTraversal(node.right);
    }

    public void preOrderTraversal() {
        preOrderTraversal(root);
        System.out.println();
    }

    // Recursively perform pre-order traversal of the binary tree
    private void preOrderTraversal(Node<T> node) {
        if (node == null) {
            return;
        }

        System.out.print(node.data + " ");
        preOrderTraversal(node.left);
        preOrderTraversal(node.right);
    }

    public void postOrderTraversal() {
        postOrderTraversal(root);
        System.out.println();
    }

    // Recursively perform post-order traversal of the binary tree
    private void postOrderTraversal(Node<T> node) {
        if (node == null) {
            return;
        }

        postOrderTraversal(node.left);
        postOrderTraversal(node.right);
        System.out.print(node.data + " ");
    }

    public int size() {
        return size(root);
    }

    // Recursively calculate the size of the binary tree
    private int size(Node<T> node) {
        if (node == null) {
            return 0;
        }

        return 1 + size(node.left) + size(node.right);
    }

    public boolean isEmpty() {
        return root == null;
    }

    public int height() {
        return height(root);
    }

    // Recursively calculate the height of the binary tree
    private int height(Node<T> node) {
        if (node == null) {
            return 0;
        }

        return 1 + Math.max(
                height(node.left),
                height(node.right)
        );
    }

    public boolean search(T value) {
        return search(root, value);
    }

    private boolean search(Node<T> node,T value) {
        if (node == null) {
            return false;
        }

        if(node.data.equals(value)) {
            return true;
        }
        return search(node.left, value) || search(node.right, value);
    }
    class Node<T> {
        private T data;
        private Node<T> left, right;

        public Node(T data) {
            this.data = data;
        }
    }
}


