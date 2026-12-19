package lk.kaushalya.dsa.linkedlist;

public class DoublyCircularLinkedList<T> {
    private int size;
    private Node head;
    private Node tail;

    private class Node {
        T data;
        Node next;
        Node previous;

        public Node(T data) {
            this.data = data;
        }
    }
}
