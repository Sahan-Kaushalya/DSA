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
        return (REAR + 1) % CAPACITY == FRONT;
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
            return (CAPACITY - FRONT) + (REAR + 1);
        }
    }

    public void insertFront(int value) {
        if (isFull()) {
            throw new IllegalStateException("Deque is full");
        }

        if (isEmpty()) {
            FRONT = 0;
            REAR = 0;
        } else {
            // example: if FRONT is 0, then (0 - 1 + 10) % 10 = 9, which is the last index of the array
            //  if FRONT is 5, then (5 - 1 + 10) % 10 = 4, which is the previous index of the array
            FRONT = (FRONT - 1 + CAPACITY) % CAPACITY;
        }

        data[FRONT] = value;
    }

    public void insertRear(int value) {
        if (isFull()) {
            throw new IllegalStateException("Deque is full");
        }

        if (isEmpty()) {
            FRONT = 0;
            REAR = 0;
        } else {
            // example: if REAR is 9, then (9 + 1) % 10 = 0, which is the first index of the array
            //  if REAR is 5, then (5 + 1) % 10 = 6, which is the next index of the array
            REAR = (REAR + 1) % CAPACITY;
        }

        data[REAR] = value;
    }

    public int deleteFront() {
        if (isFull()) {
            throw new IllegalStateException("Deque is full");
        }

        int value = data[FRONT];

        if(FRONT == REAR) {
            FRONT = -1;
            REAR = -1;
        } else {
            FRONT = (FRONT + 1) % CAPACITY;

        }

        return value;
    }

    public int deleteRear() {

        if (isFull()) {
            throw new IllegalStateException("Deque is full");
        }

        int value = data[REAR];

        if(FRONT == REAR) {
            FRONT = -1;
            REAR = -1;
        } else {
            // example: if REAR is 0, then (0 - 1 + 10) % 10 = 9, which is the last index of the array
            //  if REAR is 5, then (5 - 1 + 10) % 10 = 4, which is the previous index of the array
            REAR = (REAR - 1 + CAPACITY) % CAPACITY;

        }

        return value;
    }

    public int peekFront() {
        if (isEmpty()) {
            throw new IllegalStateException("Deque is empty");
        }
        return data[FRONT];
    }

    public  int peekRear() {
        if (isEmpty()) {
            throw new IllegalStateException("Deque is empty");
        }
        return data[REAR];
    }

    @Override
    public String toString() {
        if(isEmpty()) {
            return "[]";
        }

        StringBuilder sb = new StringBuilder();
        sb.append("[");
        int i = FRONT;
        while (true) {
            sb.append(data[i]);
            if (i == REAR) {
                break;
            }
            sb.append(", ");
            i = (i + 1) % CAPACITY;
        }
        sb.append("]");
        return sb.toString();
    }
}
