package lk.kaushalya.dsa.queue;

public class PriorityQueue {
    private int[] data;
    private int[] priorities;
    private int size;
    private int CAPACITY;

    public PriorityQueue() {
        this.CAPACITY = 5;
        this.data = new int[CAPACITY];
        this.priorities = new int[CAPACITY];
        this.size = 0;
    }

    private boolean isFull() {
        return size == CAPACITY;
    }

    private boolean isEmpty() {
        return size == 0;
    }

    private int getSize() {
        return size;
    }

    public void enqueue(int value, int priority) {
        if (isFull()) {
            throw new IllegalStateException("Queue is full");
        }

    }
}
