//  CircularQueueDriver.java

public class CircularQueueDriver {
    public static void main(String[] args) throws Exception {
        // Creating a queue object of integers
        CircularQueue<Integer> testQueue = new CircularQueue<>(6);
        // Adding elements to the queue, then print queue
        testQueue.offer(10); System.out.printf("%s\n", testQueue);
        testQueue.offer(20); System.out.printf("%s\n", testQueue);
        testQueue.offer(30); System.out.printf("%s\n", testQueue);
        testQueue.offer(40); System.out.printf("%s\n", testQueue);
        testQueue.offer(50); System.out.printf("%s\n", testQueue);
        testQueue.offer(60); System.out.printf("%s\n", testQueue);
        testQueue.offer(70); System.out.printf("%s\n", testQueue);
        // // Removing elements from the queue, then print queue
        testQueue.poll(); System.out.printf("%s\n", testQueue);
        testQueue.poll(); System.out.printf("%s\n", testQueue);
        // // Peek element at front of queue
        System.out.printf("Element at front of the queue: %s\n", testQueue.peek());
        // // Removing elements from the queue, then print queue
        testQueue.poll(); System.out.printf("%s\n", testQueue);
        testQueue.poll(); System.out.printf("%s\n", testQueue);
        testQueue.poll(); System.out.printf("%s\n", testQueue);
        testQueue.poll(); System.out.printf("%s\n", testQueue);
        testQueue.poll(); System.out.printf("%s\n", testQueue);
    }
}
