package lk.kaushalya.dsa.stack;

public class Test {
    public static void main(String[] args) {
        Stack s = new Stack();
        s.push(10);
        s.push(20);
        s.push(30);
        s.push(40);
        s.push(50);
        s.push(60);

        System.out.println("Stack before popping: " + s.toString());
        System.out.println("Top element: " + s.peek());
        System.out.println("Popped element: " + s.pop());
        System.out.println("Stack after popping: " + s.toString());
        System.out.println("Top element: " + s.peek());
        System.out.println("Stack is empty: " + s.isEmpty());
        System.out.println("Stack is full: " + s.isFull());
        System.out.println("Stack after popping: " + s.toString());
    }
}
