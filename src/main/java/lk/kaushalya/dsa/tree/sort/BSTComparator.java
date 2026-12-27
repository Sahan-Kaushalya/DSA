package lk.kaushalya.dsa.tree.sort;

import java.util.Comparator;

public class BSTComparator<T> {
    private Node<T> root;

    private final Comparator<T> comparator;

    public BSTComparator(Comparator<T> comparator) {
        this.comparator = comparator;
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
