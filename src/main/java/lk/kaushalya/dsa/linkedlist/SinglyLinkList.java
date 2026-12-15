package lk.kaushalya.dsa.linkedlist;

public class SinglyLinkList {

    private Node head; // head of the list
    private int size;

    // Add element to the end of the list
    public void add(int value) {
        Node newNode = new Node(value);
        if (head == null) {
            head = newNode;
        } else {
            /*
             * Add the new node to the end of the list
             * when the list is not empty, we need to traverse the list to find
             * the last node and then set its next pointer to the new node.
             */
            Node current = head;

            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }

        size++;
    }

    // Add element at a specific index in the list
    public  void add(int value,int index){
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }

        if(index == 0){
            addFirst(value);
            return;
        }

        Node newNode = new Node(value);
        Node current = head;

        for (int i = 0; i < index - 1; i++) {
            current = current.next;
        }

        newNode.next = current.next;
        current.next = newNode;

        size++;
    }

    // Add element to the beginning of the list
    public void addFirst(int value) {
        Node newNode = new Node(value);

        newNode.next = head;
        head = newNode;

        size++;
    }

    // Read element at a specific index
    public int get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }

        Node current = head;

        for (int i = 0; i < index; i++) {
            current = current.next;
        }

        return current.data;
    }

    private class Node {
        int data;
        Node next; // reflexive association

        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        Node current = head;
        while (current != null) {
            sb.append(current.data);
            if (current.next != null) {
                sb.append(" -> ");
            }
            current = current.next;
        }
        return sb.toString();
    }
}
