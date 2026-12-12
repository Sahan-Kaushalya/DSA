package lk.kaushalya.dsa.queue;

public class CircularQueue {
    private int[] data;
    private int FRONT;
    private int REAR;
    private int SIZE;
    private int CAPACITY;

    public CircularQueue() {
        this.CAPACITY = 5;
        this.data = new int[CAPACITY];
        this.FRONT = -1;
        this.REAR = -1;
        this.SIZE = 0;
    }

    public boolean isFull() {
        return (REAR + 1) % CAPACITY == FRONT;
    }

    public boolean isEmpty() {
        return FRONT == -1;
    }

    public void enqueue(int value) {
        if (isFull()) {
            throw new IllegalStateException("Queue is full");
        }

        if(isEmpty()){
            FRONT =0;
        }
        REAR++;
        data[REAR % CAPACITY] = value;
        SIZE++;
        System.out.println("ENQUEUE: FRONT: " + FRONT + ", REAR: " + REAR + ", VALUE: " + value);
    }

    public int dequeue() {

        if(isEmpty()){
            throw new IllegalStateException("Queue is empty");
        }

        int value = data[FRONT % CAPACITY];

        if(FRONT == REAR){
            FRONT =-1;
            REAR =-1;

        }else {
            FRONT++;
        }
        SIZE--;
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
        return "CircularQueue{" +
                "data=" + java.util.Arrays.toString(data) +
                ", FRONT=" + FRONT +
                ", REAR=" + REAR +
                ", SIZE=" + SIZE +
                ", CAPACITY=" + CAPACITY +
                '}';
    }
}
