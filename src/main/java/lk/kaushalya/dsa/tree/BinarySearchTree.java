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

    // Perform descending order traversal of the BST and print the elements
    public void descend() {
        StringBuilder result = new StringBuilder();
        descend(root, result);
        System.out.println(result);
    }

    private void descend(Node<T> current, StringBuilder result) {
        if (current == null) {
            return;
        }

        descend(current.right, result);

        if (result.length() > 0) {
            result.append(", ");
        }

        result.append(current.data);
        descend(current.left, result);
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

    // Delete a node with the given data from the BST
    public void remove(T data) {
        root = remove(root, data);
    }

    private Node<T> remove(Node<T> current, T value){
        if(root == null){
            return null;
        }
        int result = value.compareTo(current.data);

        if(result < 0){
            current.left =remove(current.left,value);
        } else if (result > 0) {
            current.right=remove(current.right,value);
        }else {

            // Case 1: Node to be deleted has no children (leaf node)
            if(current.left == null && current.right == null){
                return null;
            }

            // Case 2: Only left child exists
            if(current.left == null){
                return current.right;
            }

            // Case 3: Only right child exists
            if(current.right == null){
                return current.left;
            }

            // Case 4: Node to be deleted has two children
            Node<T> successor = findMin(current.right);
            current.data = successor.data;
            System.out.println("Replacing " + value + " with successor value: " + successor.data);
            current.right = remove(current.right, successor.data);
        }

        return current;
    }


    private Node<T> findMin(Node<T> current){
        if(current == null){
            return null;
        }

        while (current.left != null){
            current = current.left;
        }

        System.out.println("Minimum value : " + current.data);
        return current;
    }

    private Node<T> findMax(Node<T> current){
        if(current == null){
            return null;
        }

        while (current.right != null){
            current = current.right;
        }

        System.out.println("Maximum value : " + current.data);
        return current;
    }

    class Node<T> {
        private T data;
        private Node<T> left, right;

        public Node(T data) {
            this.data = data;
        }
    }
}

