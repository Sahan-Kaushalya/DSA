package lk.kaushalya.dsa.stack;

public class Stack {

    private int[] data;
    private int capacity;
    private int TOP;

    public Stack() {
        this.capacity = 5;
        this.data = new int[capacity];
        this.TOP = -1;
    }

    public boolean isFull(){
        return TOP == capacity - 1;
    }

    public boolean isEmpty(){
        return TOP == -1;
    }

    public void push(int value){
        if(isFull()){
            // throw new StackOverflowError("Stack is full");
            resize();
        }
        // data[++TOP] = value;
        TOP++;
        data[TOP] = value;
    }

    public int pop(){

        if(isEmpty()){
            System.out.println("Stack is empty");
            return -1;
        }

        int value = data[TOP];
        TOP--;
        return value;

    }

    public int peek(){
        if(isEmpty()){
            System.out.println("Stack is empty");
            return -1;
        }
        return data[TOP];
    }

    private void resize(){
        System.out.println("Resizing stack from capacity " + capacity + " to " + (capacity * 2));
        capacity = capacity * 2;
        int[] newData = new int[capacity];
        for(int i = 0; i <= TOP; i++){
            newData[i] = data[i];
        }
        System.out.println("Resized stack: " + java.util.Arrays.toString(newData));
        data = newData;
    }

    @Override
    public String toString() {
        return "Stack{" +
                "data=" + java.util.Arrays.toString(data) +
                ", capacity=" + capacity +
                ", TOP=" + TOP +
                '}';
    }
}
