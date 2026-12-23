package lk.kaushalya.dsa.tree.sort;

public class BST<T extends Comparable<T>> {

    private Node<T> root;





    private static class Node<T> {
        T data;
        Node<T> left;
        Node<T> right;

        public Node(T data) {
            this.data = data;
        }
    }
}
