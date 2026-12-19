package lk.kaushalya.dsa.linkedlist;

public class DoublyCircularLinkedList<T> {
    private int size;
    private Node head;
    private Node tail;

    public void add(T value) {

    }

    public void addFirst(T value) {

    }

    public void add(T value, int index) {

    }

    private Node getNode(int index) {
        Node current;

        if (index < size / 2) {
            current = head;
            for (int i = 0; i < index; i++) {
                current = current.next;
            }

        } else {
            current = tail;
            for (int i = size - 1; i > index; i--) {
                current = current.previous;
            }
        }

        return current;
    }

    public T get(int index) {
        return getNode(index).data;
    }

    public void removeFirst() {

    }

    public void removeLast() {

    }

    public void remove(int index) {

    }

    public boolean contains(T value) {
        return false;
    }

    private class Node {
        T data;
        Node next;
        Node previous;

        public Node(T data) {
            this.data = data;
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        Node current = head;
        for (int i = 0; i < size; i++) {
            sb.append(current.data);
            if (i < size - 1) {
                sb.append(" <-> ");
            }
            current = current.next;
        }
        return sb.toString();
    }
}
