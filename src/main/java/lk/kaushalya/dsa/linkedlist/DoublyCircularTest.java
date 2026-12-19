package lk.kaushalya.dsa.linkedlist;

public class DoublyCircularTest {
    public static void main(String[] args) {
        DoublyCircularLinkedList<Integer> list = new DoublyCircularLinkedList<>();
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(100);
        list.add(200);
        System.out.println(list);
        list.addFirst(5);
        System.out.println(list);
        list.add(15, 2);
        System.out.println(list);
        list.add(25, 4);
        System.out.println(list);
    }
}
