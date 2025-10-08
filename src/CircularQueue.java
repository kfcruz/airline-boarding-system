//  CircularArrayQueue.java
public class CircularQueue<E> implements BareBonesQueue<E> {
    // Instance variables
    private final int DEFAULT_CAPACITY = 5; // Default capacity of CircularArrayQueue
    private int front;    // Front of the queue
    private int rear;     // Rear of the queue
    private int size;     // Size of the queue
    private int capacity; // Capacity of the queue
    private E[] queue;    // Reference to the queue
    // Default constructor
    public CircularQueue() {
        this.queue = (E[])new Object[DEFAULT_CAPACITY];
        this.front = 0;
        this.rear = 0;
        this.size = 0;
        this.capacity = DEFAULT_CAPACITY;
    }
    // Constructor w/ params int
    public CircularQueue(int capacity) {
        this.queue = (E[])new Object[capacity];
        this.front = 0;
        this.rear = 0;
        this.size = 0;
        this.capacity = capacity;
    }
    // reallocate >> Doubles the capacity of the queue
    private void reallocate() {
        // Double the capacity and create a new queue reference
        int newCapacity = 2 * capacity;
        E[] newQueue = (E[])new Object[newCapacity];
        // Iterate through the original queue and place into new queue
        int j = front;
        for(int i = 0; i < size; i++) {
            newQueue[i] = queue[j];
            j = (j + 1) % capacity;
        }
        // Adjust front, rear, capacity, reference to new queue
        front = 0;
        rear = size;
        capacity = newCapacity;
        queue = newQueue;
    }
    // offer >> Add element to rear
    @Override
    public void offer(E obj) {
        // If queue is full, queue overflow
        if(this.isFull()) {
            System.out.printf("Error: Queue is out of space. Reallocating...\n");
            reallocate();
            this.offer(obj);
        }
        // Otherwise, offer element at rear and adjust rear index
        else {
            queue[rear] = obj;
            rear = (rear + 1) % this.capacity;
            size++;
        }
    }
    // poll >> Remove element from front
    @Override
    public E poll() {
        // If the queue is empty, queue underflow
        if(this.isEmpty()) {
            System.out.printf("Error: Queue underflow!\n");
            return null;
        }
        // Otherwise, adjust front index and return removed element
        E temp = queue[front];
        front = (front + 1) % this.capacity;
        size--;
        return temp;
    }
    // isEmpty >> Checks if queue is empty
    @Override
    public boolean isEmpty() {
        return (this.size == 0);
    }
    // isFull >> Checks if queue is full
    @Override
    public boolean isFull() {
        return (this.size == this.capacity);
    }
    // peek >> Check first element in the queue
    @Override
    public E peek() {
        // If the queue is empty, queue underflow
        if(this.isEmpty()) {
            System.out.printf("Error: Queue underflow!\n");
            return null;
        }
        return queue[front];
    }
    // toString >> Print queue as a String
    public String toString() {
        String str = "Queue: ";
        // Loop over elements in queue from front to rear
        for(int i = front; i < front + size; i++) {
            str += queue[i % this.capacity] + " "; 
        }
        return str;
    }
}
