package lk.kaushalya.dsa.linkedlist;

public class SinglyCircularTest {
    public static void main(String[] args) {
        System.out.println("Testing Singly Circular Linked List");
        SinglyCircularLinkedList<Integer> circularList = new SinglyCircularLinkedList();
        circularList.add(10);
        circularList.add(20);
        circularList.add(30);
        circularList.add(40);
        circularList.add(50);
        circularList.add(60);
        System.out.println(circularList);
        System.out.println("Size: " + circularList.getSize());
        circularList.addFirst(5);
        System.out.println(circularList);
        System.out.println("Size: " + circularList.getSize());
        circularList.add(3, 15);
        System.out.println(circularList);
        System.out.println("Size: " + circularList.getSize());
        circularList.removeLast();
        System.out.println("circularList after removing last element: " + circularList);
        circularList.removeFirst();
        System.out.println("circularList after removing first element: " + circularList);
        System.out.println("Size: " + circularList.getSize());
        circularList.remove(4);
        System.out.println("circularList after removing element at index 4: " + circularList);
        System.out.println("Size: " + circularList.getSize());
        System.out.println("Does circularList contain 30? " + circularList.contains(30));
        System.out.println("Does circularList contain 100? " + circularList.contains(100));
    }
}
