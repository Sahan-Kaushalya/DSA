package lk.kaushalya.dsa.linkedlist;

public class SinglyLinkList {

    private class Node {
        int data;
        Node next; // reflexive association

        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }
}
