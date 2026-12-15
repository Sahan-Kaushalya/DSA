package lk.kaushalya.dsa.queue;

public class TestDeque {
    public static void main(String[] args) {
        Deque deque = new Deque();

        System.out.println("Size: " + deque.getSize());
        System.out.println("Deque: " + deque.toString());

        deque.insertFront(10);
        System.out.println("Size: " + deque.getSize());

        deque.insertRear(20);
        System.out.println("Deque: " + deque.toString());
        System.out.println("Size: " + deque.getSize());

        deque.insertFront(5);
        deque.insertFront(105);
        deque.insertFront(65);

        System.out.println("Size: " + deque.getSize());

        System.out.println("Deque: " + deque.toString());
        System.out.println("==============================");
        System.out.println("Deleting front: " + deque.deleteFront());
        System.out.println("Size: " + deque.getSize());
        System.out.println("Deque: " + deque.toString());
        System.out.println("Front: " + deque.peekFront());
        System.out.println("Rear: " + deque.peekRear());

        System.out.println("==============================");
        System.out.println("Deleting rear: " + deque.deleteRear());
        System.out.println("Size: " + deque.getSize());
        System.out.println("Deque: " + deque.toString());
        System.out.println("Front: " + deque.peekFront());
        System.out.println("Rear: " + deque.peekRear());
    }
}
