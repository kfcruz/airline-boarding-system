//  BareBonesQueue.java

public interface BareBonesQueue<E> {
    public void offer (E obj); // Add data to queue
    public E poll();           // Remove data from queue
    public boolean isEmpty();  // Check if queue is empty
    public boolean isFull();   // Check if queue is full
    public E peek();           // Return first element in queue
}