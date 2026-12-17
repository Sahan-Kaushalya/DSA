package lk.kaushalya.dsa.linkedlist;

public class DoublyLinkedList {

    private Node head;
    private int Size;

    public  void add(Object value){

    }
    private class Node{
        Object data;
        Node next;
        Node previous;

        public Node(Object data) {
            this.data =data;
            this.next=null;
            this.previous = null;
        }
    }
}
