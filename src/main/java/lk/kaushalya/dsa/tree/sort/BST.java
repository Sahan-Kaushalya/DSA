package lk.kaushalya.dsa.tree.sort;

public class BST<T extends Comparable<T>> {

    private Node<T> root;

    // Insert a new node into the BST
    public void insert(T value) {
        root = insertRec(root, value);
    }

    // Recursive function to insert a new node into the BST
    private Node<T> insertRec(Node<T> node, T value) {
        if (node == null) {
            return new Node<>(value);
        }

        if (value.compareTo(node.data) < 0) {
            node.left = insertRec(node.left, value);
        } else if (value.compareTo(node.data) > 0) {
            node.right = insertRec(node.right, value);
        }

        return node;
    }

    // search for a value in the BST
    public boolean search(T value) {
        return searchRec(root, value);
    }

    // Recursive function to search for a value in the BST
    private boolean searchRec(Node<T> node, T value) {
        if (node == null) {
            return false;
        }

        int result = value.compareTo(node.data);
        if (result == 0) {
            return true;
        }

        if (result < 0) {
            return searchRec(node.left, value);
        }

        return searchRec(node.right, value);
    }

    // Get value
    public T getValue(T value) {
        return getValueRec(root, value);
    }

    private T getValueRec(Node<T> node, T value) {
        if (node == null) {
            return null;
        }

        int result = value.compareTo(node.data);
        if (result == 0) {
            return node.data;
        }

        if (result < 0) {
            return getValueRec(node.left, value);
        }

        return getValueRec(node.right, value);
    }

    // find the minimum value in the BST
    public T findMin() {
        if (root == null) {
            return null;
        }

        return findMin(root).data;
    }

    private Node<T> findMin(Node<T> current) {
        while (current.left != null) {
            current = current.left;
        }
        return current;
    }

    // find the maximum value in the BST
    public T findMax() {
        if (root == null) {
            return null;
        }
        return findMax(root).data;
    }

    private Node<T> findMax(Node<T> current) {
        while (current.right != null) {
            current = current.right;
        }
        return current;
    }

    // Delete a node from the BST
    public void delete(T value) {
        root = deleteRec(root, value);
    }

    private Node<T> deleteRec(Node<T> current, T value) {
        if (current == null) {
            return null;
        }

        int result = value.compareTo(current.data);
        if (result < 0) {
            current.left = deleteRec(current.left, value);
        } else if (result > 0) {
            current.right = deleteRec(current.right, value);
        } else {
            
            if (current.left == null && current.right == null) {
                return null;
            }

            // Node to be deleted found
            if (current.left == null) {
                return current.right;
            }
            if (current.right == null) {
                return current.left;
            }

            // Node with two children: Get the inorder successor
            Node<T> successor = findMin(current.right);
            current.data = successor.data;
            current.right = deleteRec(current.right, successor.data);
        }

        return current;
    }

    // Check if the BST is empty
    public boolean isEmpty() {
        return root == null;
    }

    // Clear the BST
    public void clear() {
        root = null;
    }

    private static class Node<T> {
        T data;
        Node<T> left;
        Node<T> right;

        public Node(T data) {
            this.data = data;
        }
    }
}
