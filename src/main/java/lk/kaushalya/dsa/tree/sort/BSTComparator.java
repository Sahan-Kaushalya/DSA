package lk.kaushalya.dsa.tree.sort;

public class BSTComparator<T> {

    private static class Node<T> {
        T data;
        Node<T> left;
        Node<T> right;

        public Node(T data) {
            this.data = data;
        }
    }
}
