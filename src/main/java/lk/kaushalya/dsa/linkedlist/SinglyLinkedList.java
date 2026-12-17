package lk.kaushalya.dsa.linkedlist;

public class SinglyLinkedList {

    private Node head; // head of the list
    private int size;

    public int getSize() {
        return size;
    }

    public boolean isEmpty() {
        return head == null;
    }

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

    // Remove element at a specific index
    public void remove(int index){
        if(index < 0 || index >= size){
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        if(index == 0){
            removeFirst();
            return;
        }

        Node current = head;

        for (int i = 0; i < index -1; i++) {
            current = current.next;
        }

        current.next = current.next.next;
        size--;
    }

    // Remove element at the beginning of the list
    public void removeFirst(){
        if(head == null){
            throw new IndexOutOfBoundsException("Index: 0, Size: 0");
        }
        head = head.next;
        size--;
    }

    // Remove element at the end of the list
    public void removeLast(){
        if(head == null){
            throw new IndexOutOfBoundsException("Index: 0, Size: 0");
        }
        if(head.next == null){
            head = null;
        }else{
            Node current = head;
            while(current.next.next != null){
                current = current.next;
            }
            current.next = null;
        }

        size--;
    }

    // Check if the list contains a specific value
    public boolean contains(int value){
        Node current = head;

        while (current != null) {
            if (current.data == value) {
                return true;
            }
            current = current.next;
        }
        return false;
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
