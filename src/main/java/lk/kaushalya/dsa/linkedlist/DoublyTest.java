package lk.kaushalya.dsa.linkedlist;

public class DoublyTest {
    public static void main(String[] args) {
        DoublyLinkedList list = new DoublyLinkedList();
        list.add(10);
        list.add(20);
        list.add(30);
        System.out.println("Element at index 1: " + list.get(1));
        System.out.println(list.toString());
    }
}
