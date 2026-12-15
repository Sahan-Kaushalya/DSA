package lk.kaushalya.dsa.linkedlist;

public class SinglyTest {
    public static void main(String[] args) {
        SinglyLinkList list = new SinglyLinkList();

        // Add elements to the list
        list.add(10);
        list.add(20);
        list.add(30);

        // Add element to the beginning of the list
        list.addFirst(5);

        // Read elements from the list
        System.out.println("Element at index 0: " + list.get(0)); // Output: 5
        System.out.println("Element at index 1: " + list.get(1)); // Output: 10
        System.out.println("Element at index 2: " + list.get(2)); // Output: 20
        System.out.println("Element at index 3: " + list.get(3)); // Output: 30

        list.addFirst(50);

        // Attempt to read an element at an invalid index
        try {
            System.out.println("Element at index 4: " + list.get(4));
        } catch (IndexOutOfBoundsException e) {
            System.out.println(e.getMessage()); // Output: Index: 4, Size: 4
        }

        System.out.println(list); // Output: 5 -> 10 -> 20 -> 30
    }
}
