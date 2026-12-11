package lk.kaushalya.dsa.queue;

public class Test {
    public static void main(String[] args) {
        Queue queue = new Queue();
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        queue.enqueue(40);
        queue.enqueue(50);

        System.out.println(queue.peek());

        System.out.println("-----------------------------");

        System.out.println(queue.dequeue()); // Output: 10
        System.out.println(queue.dequeue()); // Output: 20
        System.out.println(queue.dequeue()); // Output: 30
        System.out.println(queue.dequeue()); // Output: 40
        System.out.println(queue.dequeue()); // Output: 50
        System.out.println("-----------------------------");
        System.out.println(queue.isEmpty()); // Output: true
     //   System.out.println(queue.peek()); // Throws IllegalStateException: Queue is empty
        System.out.println("-----------------------------");
        queue.enqueue(60);
        queue.enqueue(70);
        queue.enqueue(80);

        System.out.println(queue.peek());
        System.out.println("-----------------------------");
        System.out.println(queue.dequeue()); // Output: 60
        System.out.println(queue.dequeue()); // Output: 70
        System.out.println(queue.dequeue()); // Output: 80

        // Uncommenting the following line will throw an exception since the queue is empty
        //System.out.println(queue.dequeue());
    }
}
