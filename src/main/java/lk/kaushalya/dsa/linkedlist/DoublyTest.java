package lk.kaushalya.dsa.linkedlist;

public class DoublyTest {
    public static void main(String[] args) {

        DoublyLinkedList<Integer> list = new DoublyLinkedList<>();
        System.out.println();
        System.out.println("Adding integers to the list:");
        list.add(10);
        list.add(20);
        list.add(30);
        System.out.println("Element at index 1: " + list.get(1));
        System.out.println(list.toString());

        list.addFirst(5);
        System.out.println("After adding 5 at the beginning: " + list.toString());

        list.add(15, 2);
        System.out.println("After adding 15 at index 2: " + list.toString());

        list.add(25, 4);
        System.out.println("After adding 25 at index 4: " + list.toString());
        list.remove(2);
        System.out.println("After removing element at index 2: " + list.toString());

        list.removeFirst();
        System.out.println("After removing the first element: " + list.toString());

        list.removeLast();
        System.out.println("After removing the last element: " + list.toString());

        System.out.println("List contains 20: " + list.contains(20));
        System.out.println("List contains 100: " + list.contains(100));

        DoublyLinkedList<String> list2 = new DoublyLinkedList<>();
        System.out.println();
        System.out.println("Adding names to the list:");
        list2.add("Amal Perera");
        list2.add("Kamal Silva");
        list2.add("Nimal Fernando");
        list2.add("Yohan Silva");
        System.out.println("Element at index 1: " + list2.get(1));
        System.out.println(list2.toString());

        list2.addFirst("Sunil Jayasinghe");
        System.out.println("After adding 'Sunil Jayasinghe' at the beginning: "+ list2.toString());

        list2.add("Ruwan Jayawardena", 2);
        System.out.println("After adding 'Ruwan Jayawardena' at index 2: " + list2.toString());

        list2.removeFirst();
        System.out.println("After removing the first element: " + list2.toString());

        list2.removeFirst();
        System.out.println("After removing the first element: " + list2.toString());

        list2.remove(3);
        System.out.println("After removing the last element: " + list2.toString());

        System.out.println("List contains 'Amal Perera': " + list2.contains("Amal Perera"));
        System.out.println("List contains 'Sunil Jayasinghe': " + list2.contains("Sunil Jayasinghe"));
        
//        DoublyLinkedList list = new DoublyLinkedList();
//        list.add(10);
//        list.add("ABC");
//        list.add(false);
//        list.add(3.14);
//        list.add(new Student("Alice", 20));
//        System.out.println("Element at index 1: " + list.get(1));
//        System.out.println(list.toString());
//
//        /* Print all elements in the list */
//        /*
//         * The list contains elements of different types: Integer, String, Boolean,
//         * Double, and Student. We will check the type of each element and print
//         * accordingly.
//         */
//        System.out.println("All elements in the list:");
//        for (int i = 0; i < 5; i++) {
//            Object o = list.get(i);
//            if (o instanceof Student) {
//                Student s = (Student) o;
//                System.out.println("Student Name: " + s.getName());
//            } else {
//                System.out.println("Element at index " + i + ": " + o);
//            }
//        }
    }

}

class Student {
    private String name;
    private int age;

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public String toString() {
        return "Student{name='" + name + "', age=" + age + "}";
    }

    public String getName() {
        return name;
    }
}
