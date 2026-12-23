package lk.kaushalya.dsa.array;

public class Test {
    public static void main(String[] args) {
        Array arr = new Array();
        arr.add(10);
        arr.add(20);
        arr.add(30);
        arr.add(40);
        arr.add(50);
        arr.add(60);

        System.out.println("Size of the array: " + arr.getSize());

        System.out.println(arr.toString());

        System.out.println("Element at index 2: " + arr.get(2));
        arr.set(2, 25);
        System.out.println("Element at index 2 after setting: " + arr.get(2));

        System.out.println("Element at index 5: " + arr.get(5));
        arr.remove(5);
        System.out.println("Element at index 5 after removal: " + arr.get(5));
        System.out.println("Size of the array index 5 after removal: " + arr.getSize());

        System.out.println(arr.toString());

        arr.add(2, 15);
        System.out.println("Element at index 2 after adding: " + arr.get(2));
        System.out.println(arr.toString());
        System.out.println("Size of the array: " + arr.getSize());
        arr.add(0, 100);
        System.out.println(arr.toString());
        System.out.println("Size of the array: " + arr.getSize());
        System.out.println("----------------------------------");
        arr.remove(3);
        arr.remove(5);
        System.out.println(arr.toString());
        System.out.println("Size of the array: " + arr.getSize());

        System.out.println("----------------------------------");
        System.out.println("----------------------------------");
        int index = arr.find(25);
        if (index != -1) {
            System.out.println("Element 25 found at index: " + index);
        } else {
            System.out.println("Element 25 not found in the array.");
        }

        arr.delete(25);
        System.out.println("After deleting 25: " + arr.toString());
        System.out.println("Size of the array: " + arr.getSize());
    }
}
