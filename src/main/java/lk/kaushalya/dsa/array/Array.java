package lk.kaushalya.dsa.array;

public class Array {

    int [] ar = new int[5];
    public int nextIndex = 0;

    public void add( int value) {
        if(ar.length == nextIndex) {
            throw new ArrayIndexOutOfBoundsException("Array is full");
        } else {
            if(ar[0] == 0){
                ar[0] = value;
                System.out.println("Added value: " + value + " at index: 0");
                nextIndex++;
            }else {
                ar[nextIndex] = value;
                System.out.println("Added value: " + value + " at index: " + nextIndex);
                nextIndex++;
            }
        }
    }
}
