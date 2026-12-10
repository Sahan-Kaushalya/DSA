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
        }else{
            throw new IllegalStateException("Array is full. Cannot add more elements.");
        }
    }

    public int get(int index) {

        if (index < 0 || index > size) {
            throw new ArrayIndexOutOfBoundsException("Invalid Index: " + index + ", Size: " + size);
        }
        return data[index];
    }

    public void set(int index, int value) {
        if (index < 0 || index > size) {
            throw new ArrayIndexOutOfBoundsException("Invalid Index: " + index + ", Size: " + size);
        }
        data[index] = value;
    }

    public void remove(int index) {

        if (index < 0 || index >= size) {
            throw new ArrayIndexOutOfBoundsException("Invalid Index: " + index + ", Size: " + size);
        }

        for (int i = index; i < size - 1; i++) {
            data[i] = data[i + 1];
        }

        size--;
    }

    public void add(int index, int value) {
        if (size >= capacity) {
            throw new IllegalStateException("Array is full. Cannot add more elements.");

        }

        if (index < 0 || index > size) {
            throw new ArrayIndexOutOfBoundsException("Invalid Index: " + index + ", Size: " + size);
        }

        for (int i = size; i > index; i--) {
            data[i] = data[i - 1];
        }
        data[index] = value;
        size++;

    }

    public int find(int value){
       for (int i = 0; i < size; i++) {
           if(data[i] == value){
               return i;
           }
       }

       return -1;
    }

    public void delete(int value){
        int index = find(value);
        System.out.println("Index of element " + value + ": " + index);
        if (index != -1) {
            remove(index);
        }
    }

    public int getSize() {
        return size;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Data: [");
        for (int i = 0; i < size; i++) {
            sb.append(data[i]);
            if (i < size - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
