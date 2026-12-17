package lk.kaushalya.dsa.linkedlist;

public class DoublyTest {
    public static void main(String[] args) {
        DoublyLinkedList list = new DoublyLinkedList();
        list.add(10);
        list.add("ABC");
        list.add(false);
        list.add(3.14);
        list.add(new Student("Alice", 20));
        System.out.println("Element at index 1: " + list.get(1));
        System.out.println(list.toString());

        /* Print all elements in the list */
        /*
         * The list contains elements of different types: Integer, String, Boolean,
         * Double, and Student. We will check the type of each element and print
         * accordingly.
         */
        System.out.println("All elements in the list:");
        for (int i = 0; i < 5; i++) {
            Object o = list.get(i);
            if (o instanceof Student) {
                Student s = (Student) o;
                System.out.println("Student Name: " + s.getName());
            } else {
                System.out.println("Element at index " + i + ": " + o);
            }
        }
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
