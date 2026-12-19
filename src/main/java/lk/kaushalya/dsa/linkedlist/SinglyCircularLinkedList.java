package lk.kaushalya.dsa.linkedlist;

import java.util.Objects;

public class SinglyCircularLinkedList<T> {

    private Node head;
    private Node tail;
    private int size;

    public void add(T value) {
        Node newNode = new Node(value);

        if (head == null) {
            head = tail = newNode;
            tail.next = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
            tail.next = head;
        }
        size++;

    }

    public void addFirst(T value) {
        Node newNode = new Node(value);

        if (head == null) {
            head = tail = newNode;
            tail.next = newNode;
        } else {
            newNode.next = head;
            head = newNode;
            tail.next = head;
        }
        size++;
    }

    public void add(int index, T value) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }

        if (index == 0) {
            addFirst(value);
            return;
        }

        if (index == size) {
            add(value);
            return;
        }

        Node current = head;
        for (int i = 0; i < index - 1; i++) {
            current = current.next;
        }

        Node newNode = new Node(value);
        newNode.next = current.next;
        current.next = newNode;

        size++;

    }

    public T get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }

        Node current = head;

        for (int i = 0; i < index; i++) {
            current = current.next;
        }

        return current.data;
    }

    public int getSize() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void remove(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }

        if (index == 0) {
            removeFirst();
            return;
        }

        if (index == size - 1) {
            removeLast();
            return;
        }

        Node current = head;
        for (int i = 0; i < index - 1; i++) {
            current = current.next;
        }

        current.next = current.next.next;
        size--;
    }

    public void removeFirst() {
        if (head == null) {
            throw new IndexOutOfBoundsException("Index: 0, Size: 0");
        }
        if (head == tail) {
            head = tail = null;
        } else {
            head = head.next;
            tail.next = head;

        }
        size--;
    }

    public void removeLast() {
        if (head == null) {
            throw new IndexOutOfBoundsException("Index: " + (size - 1) + ", Size: " + size);
        }
        if (head == tail) {
            head = tail = null;
        } else {
            Node current = head;
            while (current.next != tail) {
                current = current.next;
            }
            tail = current;
            current.next = head;

        }
        size--;
    }

    public boolean contains(T value) {
        if (head == null) {
            return false;
        }

        Node current = head;
        do {
            if (Objects.equals(current.data, value)) {
                return true;
            }
            current = current.next;
        } while (current != head);

        return false;
    }

    private class Node {
        T data;
        Node next;

        Node(T data) {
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
                sb.append(" -> ");
            }
            current = current.next;
        }
        return sb.toString();
    }
}
