// Passenger.java

public class Passenger {
    // Data for passenger object
    private String firstName, lastName, boardingCategory;
    private int dateOfBirth, arrivalTime, priority;
    // Default constructor
    public Passenger() {
        this.setFirstName("firstName");
        this.setLastName("lastName");
        this.setDateOfBirth(-1);
        this.setBoardingCategory("boardingCategory");
        this.setArrivalTime(-1);
        this.setPriority(-1);
    }
    // Constructor w/ params String, String, int, String, int, int
    public Passenger(String firstName, String lastName, int dateOfBirth, 
                     String boardCategory, int arrivalTime, int priority) {
        this.setFirstName(firstName);
        this.setLastName(lastName);
        this.setDateOfBirth(dateOfBirth);
        this.setBoardingCategory(boardCategory);
        this.setArrivalTime(arrivalTime);
        this.setPriority(priority);
    }
    // Accessors, mutators
    public String getFirstName() {
        return firstName;
    }
    public String getLastName() {
        return lastName;
    }
    public String getBoardingCategory() {
        return boardingCategory;
    }
    public int getDateOfBirth() {
        return dateOfBirth;
    }
    public int getArrivalTime() {
        return arrivalTime;
    }
    public int getPriority() {
        return priority;
    }
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
    public void setBoardingCategory(String boardingCategory) {
        this.boardingCategory = boardingCategory;
    }
    public void setDateOfBirth(int dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }
    public void setArrivalTime(int arrivalTime) {
        this.arrivalTime = arrivalTime;
    }
    public void setPriority(int priority) {
        this.priority = priority;
    }
    // toString
    public String toString() {
        return String.format("[Passenger] Name: %-10s %-10s DOB: %d Category: %-16s Arrival: %-4d Priority: %d",
            this.firstName, this.lastName, this.dateOfBirth, 
            this.boardingCategory, this.arrivalTime, this.priority);
    }
}