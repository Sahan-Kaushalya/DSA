package lk.kaushalya.dsa.stack;

public class Stack {

    private int[] data;
    private int capacity;
    private int TOP;

    public Stack() {
        this.capacity = 10;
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
            throw new StackOverflowError("Stack is full");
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

    @Override
    public String toString() {
        return "Stack{" +
                "data=" + java.util.Arrays.toString(data) +
                ", capacity=" + capacity +
                ", TOP=" + TOP +
                '}';
    }
}
