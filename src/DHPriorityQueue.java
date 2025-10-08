// DHPriorityQueue.java
// Priority queue referenced from: https://www.geeksforgeeks.org/how-to-implement-priority-queue-using-heap-or-array/
// In this program, a min-heap is implemented using a custom ArrayList.

public class DHPriorityQueue {
    // Data for priority queue
    DHArrayList<Passenger> list;
    // Constructor with params Passenger
    public DHPriorityQueue() {
        this.list = new DHArrayList<>();
    }
    // Accessors, mutators
    public DHArrayList<Passenger> getList() {
        return list;
    }
    public void setList(DHArrayList<Passenger> list) {
        this.list = list;
    }
    // insert
    public void insert(Passenger passenger) {
        // Add passenger to the queue
        this.list.add(passenger);
    }
    // remove
    public Passenger remove() {
        // Variable to save index of highest priority
        int priorityIndex = 0;
        // Find element with highest priority
        for(int i = 1; i < this.list.getSize(); i++) {
            if(this.list.get(i).getPriority() < this.list.get(priorityIndex).getPriority())
                priorityIndex = i;
            else if(this.list.get(i).getPriority() == this.list.get(priorityIndex).getPriority()) {
                if(this.list.get(i).getArrivalTime() < this.list.get(priorityIndex).getArrivalTime())
                    priorityIndex = i;
            }
        }
        Passenger tempPassenger = this.list.get(priorityIndex);
        // Shift elements after removal
        while(priorityIndex < this.list.getSize() - 1) {
            this.list.set(this.list.get(priorityIndex + 1), priorityIndex);
            priorityIndex++;
        }
        this.list.remove(this.list.getSize() - 1);
        return tempPassenger;
    }
}