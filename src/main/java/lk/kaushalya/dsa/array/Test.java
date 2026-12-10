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
    }
}
