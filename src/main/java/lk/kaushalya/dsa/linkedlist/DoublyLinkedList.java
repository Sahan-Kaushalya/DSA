package lk.kaushalya.dsa.linkedlist;

public class DoublyLinkedList {

    private Node head;
    private int Size;

    public void add(Object value) {
        Node node = new Node(value);
        if (head == null) {
            head = node;
        } else {
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = node;
            node.previous = current;
        }
        Size++;
    }

    public Object get(int index) {
        if (index < 0 || index >= Size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + Size);
        }
        Node current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }

        return current.data;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[ ");
        Node current = head;
        while (current != null) {
            sb.append(current.data);
            if (current.next != null) {
                sb.append(" --> ");
            }
            current = current.next;
        }
        sb.append(" ]");
        return sb.toString();
    }

    private class Node {
        Object data;
        Node next;
        Node previous;

        public Node(Object data) {
            this.data = data;
            this.next = null;
            this.previous = null;
        }
    }
}
