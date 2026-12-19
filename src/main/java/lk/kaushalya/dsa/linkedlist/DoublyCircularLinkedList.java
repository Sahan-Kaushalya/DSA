package lk.kaushalya.dsa.linkedlist;

public class DoublyCircularLinkedList<T> {
    private int size;
    private Node head;
    private Node tail;

    public void add(T value) {
        Node newNode = new Node(value);

        if (head == null) {
            head = tail = newNode;
            head.previous = tail;
            tail.next = head;

        } else {
            newNode.previous = tail;
            newNode.next = head;

            tail.next = newNode;
            head.previous = newNode;

            tail = newNode;
        }
        size++;
    }

    public void addFirst(T value) {
        Node newNode = new Node(value);
        if (head == null) {
            head = tail = newNode;
            head.previous = head;
            head.next = head;

        } else {
            newNode.next = head;
            newNode.previous = tail;

            head.previous = newNode;
            tail.next = newNode;

            head = newNode;
        }

        size++;
    }

    public void add(T value, int index) {
        if (index < 0 || index >= size) {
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

        Node current = getNode(index);
        Node newNode = new Node(value);

        newNode.previous = current.previous;
        newNode.next = current;

        current.previous.next = newNode;
        current.previous = newNode;

        size++;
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
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }

        return getNode(index).data;
    }

    public void removeFirst() {
        if (head == null) {
            throw new IllegalStateException("List is empty");
        }
        if (head == tail) {
            head = tail = null;
        } else {
            head = head.next;
            head.previous = tail;
            tail.next = head;
        }

        size--;
    }

    public void removeLast() {
        if (tail == null) {
            throw new IllegalStateException("List is empty");
        }
        if (head == tail) {
            head = tail = null;
        } else {
            tail = tail.previous;
            tail.next = head;
            head.previous = tail;
        }

        size--;
    }

    public void remove(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }

        if(index == 0){
            removeFirst();
            return;
        }

        if(index == size - 1){
            removeLast();
            return;
        }

        Node current = getNode(index);

        current.previous.next = current.next;
        current.next.previous = current.previous;

        size--;
    }

    public boolean contains(T value) {
        Node current = head;
        for (int i = 0; i < size; i++) {
            if (current.data.equals(value)) {
                return true;
            }
            current = current.next;
        }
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
