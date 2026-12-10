package lk.kaushalya.dsa.array;

public class Array {

    private int[] data;
    private int capacity = 10;
    private int size;

    public Array() {
        data = new int[capacity];
    }

    public void add(int value) {
        if (size < capacity) {
            data[size++] = value;
        }
    }

    public int getSize() {
        return size;
    }
}
