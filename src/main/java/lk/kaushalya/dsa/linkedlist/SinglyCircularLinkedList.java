package lk.kaushalya.dsa.linkedlist;

public class SinglyCircularLinkedList<T> {

    private Node head;
    private Node tail;

    private class Node {
        T data;
        Node next;

        Node(T data) {
            this.data = data;
        }
    }
}
