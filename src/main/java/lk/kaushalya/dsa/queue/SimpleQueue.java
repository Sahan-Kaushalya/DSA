package lk.kaushalya.dsa.queue;

public class SimpleQueue {
    private int [] data;
    private int capacity;
    private int FRONT;
    private int REAR;

    public SimpleQueue() {
        this.capacity = 5;
        this.data = new int[capacity];
        this.FRONT = -1;
        this.REAR = -1;
    }

    public boolean isFull() {
        return REAR == capacity -1;
    }

    public boolean isEmpty() {
        return FRONT == -1;
    }

    public void enqueue(int value) {
        if(isFull()){
            throw new IllegalStateException("Queue is full");
        }

        if(isEmpty()){
            FRONT = 0;
        }
        REAR++;
        data[REAR] = value;
        System.out.println("ENQUEUE: FRONT: " + FRONT + ", REAR: " + REAR + ", VALUE: " + value);
    }

    public int dequeue() {

        if(isEmpty()){
            throw new IllegalStateException("Queue is empty");
        }
        int value = data[FRONT];

        if(FRONT == REAR){
            FRONT = -1;
            REAR = -1;
        } else {
            FRONT++;
        }
        System.out.println("DEQUEUE: FRONT: " + FRONT + ", REAR: " + REAR);
        return value;
    }

    public int peek() {
        if(isEmpty()){
            throw new IllegalStateException("Queue is empty");
        }
        return data[FRONT];
    }

    @Override
    public String toString() {
        if(isEmpty()){
            return "[]";
        }

        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = FRONT; i <= REAR; i++) {
            sb.append(data[i]);
            if (i < REAR) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
