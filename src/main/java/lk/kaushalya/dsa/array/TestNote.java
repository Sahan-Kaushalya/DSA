package lk.kaushalya.dsa.array;

public class TestNote {

    int [] arr = new int[10];


    public static void main(String[] args) {
        TestNote test = new TestNote();
        
        // Array length examples in different languages:
        // Java/C#/JavaScript -> arr.length (C# also supports arr.Length),
        // Python/Go -> len(arr),
        // C -> sizeof(arr)/sizeof(arr[0]).

        System.out.println("Length of the array: "+test.arr.length);
    }
}
