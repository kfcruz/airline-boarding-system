// AirlineBoardingSystem.java
import java.io.File;
import java.util.Hashtable;
import java.util.Scanner;

public class AirlineBoardingSystem {
    // Data for airline boarding system
    private CircularQueue<Passenger> processingQueue;
    private DHPriorityQueue priorityQueue;
    private Hashtable<String, Passenger> ht;

    // Default constructor
    public AirlineBoardingSystem() {
        this.processingQueue = new CircularQueue<>();
        this.priorityQueue = new DHPriorityQueue();
        this.ht = new Hashtable<>();
    }
    // Accessors, mutators
    public CircularQueue<Passenger> getProcessingQueue() { return processingQueue; }
    public DHPriorityQueue getpriorityQueue() { return priorityQueue; }
    public Hashtable<String, Passenger> getHT() { return ht; }
    public void setProcessingQueue(CircularQueue<Passenger> processingQueue) { this.processingQueue = processingQueue; }
    public void setpriorityQueue(DHPriorityQueue priorityQueue) { this.priorityQueue = priorityQueue; }
    public void setHT(Hashtable<String, Passenger> ht) { this.ht = ht; }
    // addPassenger
    public void addPassenger(Scanner keyboard) {
        // Variables for storing passenger data
        String firstName, lastName, boardingCategory;
        int dateOfBirth, arrivalTime, priority;
        // Prompt user for each entry
        System.out.printf("Please enter first name: ");
        firstName = keyboard.nextLine();
        System.out.printf("Please enter last name: ");
        lastName = keyboard.nextLine();
        System.out.printf("Please enter date of birth (YYYYMMDD): ");
        dateOfBirth = Integer.parseInt(keyboard.nextLine());
        System.out.printf("Please enter boarding category: ");
        boardingCategory = keyboard.nextLine();
        System.out.printf("Please enter arrival time: ");
        arrivalTime = Integer.parseInt(keyboard.nextLine());
        System.out.printf("Please enter priority: ");
        priority = Integer.parseInt(keyboard.nextLine());
        // Temporary passenger object
        Passenger tempPassenger = new Passenger(firstName, lastName, dateOfBirth, boardingCategory, arrivalTime, priority);
        // Insert passenger into respective data structures
        this.priorityQueue.insert(tempPassenger);
        this.ht.put(tempPassenger.getFirstName() + tempPassenger.getLastName(), tempPassenger);
    }
    // displayPassengers
    public void displayPassengers() {
        // Add data to queue for processing
        while(this.priorityQueue.getList().getSize() > 0) {
            processingQueue.offer(this.priorityQueue.remove());
        }
        // Print data from queue, then re-insert into priority queue to prevent loss of data
        while(!processingQueue.isEmpty()) {
            System.out.printf("%s\n", processingQueue.peek());
            this.priorityQueue.insert(processingQueue.poll());
        }
    }
    // searchPassenger
    public void searchPassenger(Scanner keyboard) {
        // Prompt user to enter file name to read from
        System.out.printf("Please enter first name of passenger to search: ");
        String firstName = keyboard.nextLine();
        System.out.printf("Please enter last name of passenger to search: ");
        String lastName = keyboard.nextLine();
        // Temporary passenger object
        Passenger tempPassenger = this.ht.get(firstName + lastName);
        if(tempPassenger != null) {
            System.out.printf("Passenger found! %s %s %d %s %d %d\n",
                tempPassenger.getFirstName(), tempPassenger.getLastName(), tempPassenger.getDateOfBirth(),
                tempPassenger.getBoardingCategory(), tempPassenger.getArrivalTime(), tempPassenger.getPriority());
        }
        else {
            System.out.printf("Passenger not found.\n");
        }
    }
    // readFromFile
    public void readFromFile(Scanner keyboard) throws Exception {
        // Prompt user to enter file name to read from
        System.out.printf("Please enter name of file to read from: ");
        String inputFileName = keyboard.nextLine();
        // Create File object
        File inputFile = new File(inputFileName);
        // Loop until correct file name is input
        while(!inputFile.exists()) {
            System.out.printf("Error: file not found. Please try again.\n");
            System.out.printf("Please enter name of file to read from: ");
            inputFileName = keyboard.nextLine();
            inputFile = new File(inputFileName);
        }
        // Scanner object to read through file
        Scanner inputReader = new Scanner(inputFile);
        // Variables to save passenger data
        String firstName, lastName, boardingCategory;
        int dateOfBirth, arrivalTime, priority;
        // Iterate through the file and save passenger data into priority queue
        while(inputReader.hasNext()) {
            firstName = inputReader.next();
            lastName = inputReader.next();
            dateOfBirth = Integer.parseInt(inputReader.next());
            boardingCategory = inputReader.next();
            arrivalTime = Integer.parseInt(inputReader.next());
            priority = Integer.parseInt(inputReader.next());
            // Temporary passenger object
            Passenger tempPassenger = new Passenger(firstName, lastName, dateOfBirth, boardingCategory, arrivalTime, priority);
            // Insert passenger into respective data structures
            this.priorityQueue.insert(tempPassenger);
            this.ht.put(tempPassenger.getFirstName() + tempPassenger.getLastName(), tempPassenger);
        }
        // Close Scanner object
        inputReader.close();
    }
}