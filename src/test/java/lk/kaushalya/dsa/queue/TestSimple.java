package lk.kaushalya.dsa.queue;

public class TestSimple {
    public static void main(String[] args) {
        SimpleQueue queue = new SimpleQueue();
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        queue.enqueue(40);
        queue.enqueue(50);
        System.out.println(queue.toString());

        System.out.println();
        System.out.println(queue.dequeue()); // Output: 10
        System.out.println(queue.dequeue()); // Output: 20
        System.out.println(queue.dequeue()); // Output: 30

        System.out.println(queue.toString());
        System.out.println("-----------------------------");

        queue.enqueue(60);
        System.out.println(queue.dequeue());
        System.out.println(queue.toString());

    }
}
