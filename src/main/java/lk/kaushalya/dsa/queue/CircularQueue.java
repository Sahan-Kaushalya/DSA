package lk.kaushalya.dsa.queue;

public class CircularQueue {
    private int[] data;
    private int FRONT;
    private int REAR;
    private int CAPACITY;

    public CircularQueue() {
        this.CAPACITY = 5;
        this.data = new int[CAPACITY];
        this.FRONT = -1;
        this.REAR = -1;
    }

    public boolean isFull() {
        // The queue is full if the next position of REAR is equal to FRONT
        // This means that if we increment REAR and take modulo with CAPACITY, it should equal FRONT
        // For example, if CAPACITY is 5, and REAR is 4, then (REAR + 1) % CAPACITY = 0
        // If FRONT is also 0, then the queue is full
        return (REAR + 1) % CAPACITY == FRONT;
    }

    public boolean isEmpty() {
        return FRONT == -1;
    }

    public int getSize() {
        if (isEmpty()) {
            return 0;
        }

        if (FRONT <= REAR) {
            return REAR - FRONT + 1;
        }

        return (CAPACITY - FRONT) + (REAR + 1);

    }

    public void enqueue(int value) {
        if (isFull()) {
            throw new IllegalStateException("Queue is full");
        }

        if (isEmpty()) {
            FRONT = 0;
        }

        REAR = (REAR + 1) % CAPACITY;
        data[REAR] = value;

        System.out.println("ENQUEUE: FRONT: " + FRONT + ", REAR: " + REAR + ", VALUE: " + value);
    }

    public int dequeue() {

        if (isEmpty()) {
            throw new IllegalStateException("Queue is empty");
        }

        int value = data[FRONT];

        if (FRONT == REAR) {
            FRONT = -1;
            REAR = -1;

        } else {
            FRONT = (FRONT + 1) % CAPACITY;
        }

        System.out.println("DEQUEUE: FRONT: " + FRONT + ", REAR: " + REAR + ", VALUE: " + value);
        return value;
    }

    public int peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue is empty");
        }
        return data[FRONT];
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("CircularQueue [");
        int currentSize = getSize();
        for (int i = 0; i < currentSize; i++) {
            int index = (FRONT + i) % CAPACITY;
            sb.append(data[index]);
            if (i < currentSize - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
