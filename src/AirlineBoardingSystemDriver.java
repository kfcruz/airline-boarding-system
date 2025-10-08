// AirlineBoardingSystemDriver.java
import java.util.Scanner;

public class AirlineBoardingSystemDriver {
    // checkOptionInput
    // Source: https://stackoverflow.com/questions/23905985/validation-input-to-be-string-only-and-numbers-only-java
    public static boolean checkOptionInput(String keyboardInput) {
        for(char c : keyboardInput.toCharArray()) {
            if(!Character.isDigit(c)) {
                System.out.printf("Error: Invalid argument. Try again.\n\n");
                return false;
            }
        }
        return true;
    }
    // main Driver
    public static void main(String[] args) throws Exception {
        // Scanner object for reading user input
        Scanner keyboard = new Scanner(System.in);
        // Instantiation of AirlineBoardingSystem
        AirlineBoardingSystem abs = new AirlineBoardingSystem();

        // Variable for running menu loop
        boolean isRunning = true;
        while(isRunning) {
        // Display menu
            System.out.printf("CSU Dominguez Hills Airline Boarding System\n\n");
            System.out.printf("(1) READ FROM FILE\n" +
                            "(2) ADD PASSENGER\n" +
                            "(3) SEARCH PASSENGER\n" +
                            "(4) DISPLAY PASSENGERS\n" +
                            "(0) EXIT\n");
            // Prompt user to select an option
            System.out.printf("Please enter an option listed above: ");
            String keyboardInput = keyboard.nextLine();
            // Parse through the keyboard inputs
            if(checkOptionInput(keyboardInput)) {
                if(Integer.parseInt(keyboardInput) == 0) {
                    System.out.printf("Exiting program...\n");
                    isRunning = false;
                }
                else if(Integer.parseInt(keyboardInput) == 1) {
                    System.out.printf("Reading from file >>\n\n");
                    abs.readFromFile(keyboard);
                    System.out.printf("\n"); // For formatting the menu
                }
                else if(Integer.parseInt(keyboardInput) == 2) {
                    System.out.printf("Adding passenger >>\n\n");
                    abs.addPassenger(keyboard);
                    System.out.printf("Passenger added!\n");
                    System.out.printf("\n"); // For formatting the menu
                }
                else if(Integer.parseInt(keyboardInput) == 3) {
                    System.out.printf("Searching passenger >>\n\n");
                    abs.searchPassenger(keyboard);
                    System.out.printf("\n"); // For formatting the menu
                }
                else if(Integer.parseInt(keyboardInput) == 4) {
                    System.out.printf("Displaying all passengers >>\n\n");
                    abs.displayPassengers();
                    System.out.printf("\n"); // For formatting the menu
                }
                else {
                    System.out.printf("Error: invalid argument. Try again.\n");
                } 
            }
        }
        keyboard.close();
    }
}