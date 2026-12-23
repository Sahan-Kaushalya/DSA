package lk.kaushalya.dsa.linkedlist;

public class SinglyTest {
    public static void main(String[] args) {
        SinglyLinkedList list = new SinglyLinkedList();
        System.out.println("Is empty: " + list.isEmpty());

        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);

        list.addFirst(5);
        System.out.println("Value at index 0: " + list.get(0));
        System.out.println("Value at index 1: " + list.get(1));
        System.out.println("Value at index 2: " + list.get(2));
        System.out.println(list);
        list.add(25, 2);
        System.out.println(list);
        list.add(15, 1);
        System.out.println(list);

        list.removeFirst();
        System.out.println(list);

        list.removeLast();
        System.out.println(list);

        list.remove(2);
        System.out.println(list);

        System.out.println("Contains 20: " + list.contains(20));
        System.out.println("Is empty: " + list.isEmpty());


    }
}
