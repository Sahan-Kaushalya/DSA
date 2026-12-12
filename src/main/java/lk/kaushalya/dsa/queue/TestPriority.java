package lk.kaushalya.dsa.queue;

public class TestPriority {
    public static void main(String[] args) {
        PriorityQueue queue = new PriorityQueue();
        queue.enqueue(10, 2);
        queue.enqueue(20, 1);
        queue.enqueue(30, 3);

        System.out.println(queue.toString()); // Should print the queue elements with their priorities
        System.out.println("Dequeued: " + queue.dequeue()); // Should print 20 (highest priority)
        System.out.println("Dequeued: " + queue.dequeue()); // Should print 10
        System.out.println("Dequeued: " + queue.dequeue()); // Should print 30
        System.out.println(queue.toString());

        queue.enqueue(100, 1);
        queue.enqueue(250, 2);
        queue.enqueue(300, 3);
        queue.enqueue(450, 4);
        queue.enqueue(500, 5);

        System.out.println(queue.toString());
        System.out.println("Dequeued: " + queue.dequeue());
        System.out.println("Dequeued: " + queue.dequeue());
        System.out.println(queue.toString());
        System.out.println("Dequeued: " + queue.dequeue());
        System.out.println("Dequeued: " + queue.dequeue());
        System.out.println("Dequeued: " + queue.dequeue());
        System.out.println(queue.toString());
        System.out.println("Dequeued: " + queue.dequeue());
    }
}
