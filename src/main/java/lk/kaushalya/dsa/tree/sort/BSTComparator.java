package lk.kaushalya.dsa.tree.sort;

import java.util.Comparator;

public class BSTComparator<T> {
    private Node<T> root;

    private final Comparator<T> comparator;

    public BSTComparator(Comparator<T> comparator) {
        this.comparator = comparator;
    }

    public void insert(T value) {
        root = insertRec(root, value);
    }

    private Node<T> insertRec(Node<T> node, T value) {
        if (node == null) {
            return new Node<>(value);
        }

        if (comparator.compare(value, node.data) < 0) {
            node.left = insertRec(node.left, value);
        } else if (comparator.compare(value, node.data) > 0) {
            node.right = insertRec(node.right, value);
        }

        return node;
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
