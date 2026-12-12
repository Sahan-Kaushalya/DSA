package lk.kaushalya.dsa.queue;

public class TestCircular {
    public static void main(String[] args) {
        CircularQueue queue = new CircularQueue();
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        queue.enqueue(40);
        queue.enqueue(50);

        System.out.println(queue.dequeue());
        System.out.println(queue.dequeue());
        System.out.println(queue.dequeue());
        System.out.println(queue.dequeue());
        System.out.println(queue.toString());

        queue.enqueue(60);
        queue.enqueue(70);

        System.out.println(queue.dequeue());
        System.out.println(queue.toString());
    }
}
