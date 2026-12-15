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

        data[size] = value;
        priorities[size] = priority;
        size++;
    }

    public int dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue is empty");
        }

        int highestPriorityIndex = 0;
        for (int i = 0; i < size; i++) {
            if(priorities[i] < priorities[highestPriorityIndex]) {
                highestPriorityIndex = i;

            }
        }

        int value = data[highestPriorityIndex];

        for (int i = highestPriorityIndex; i < size - 1; i++) {
            data[i] = data[i + 1];
            priorities[i] = priorities[i + 1];
        }
        size--;
        return value;
    }

    @Override
    public String toString() {
        if(isEmpty()){
            return "[]";
        }

        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = 0; i < size; i++) {
            sb.append(data[i]).append("(").append(priorities[i]).append(")");
            if (i < size - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
