package lk.kaushalya.dsa.queue;

public class Deque {
    private int[] data;
    private int CAPACITY;
    private int FRONT;
    private int REAR;

    public Deque() {
        this.CAPACITY = 10;
        this.data = new int[CAPACITY];
        this.FRONT = -1;
        this.REAR = -1;
    }

    private boolean isFull() {
        return (REAR +1) % CAPACITY == FRONT;
    }

    private boolean isEmpty() {
        return FRONT == -1;
    }

    public int getSize() {
        if (isEmpty()) {
            return 0;
        }
        if (REAR >= FRONT) {
            return REAR - FRONT + 1;
        } else {
            return CAPACITY - FRONT + REAR + 1;
        }
    }

}
