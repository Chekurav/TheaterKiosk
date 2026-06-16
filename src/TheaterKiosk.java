import java.util.Scanner;

public class TheaterKiosk {
    public static void main(String[] args) {

        // Declare variables for age and trash
        Scanner in = new Scanner(System.in);
        int age = 0;
        String trash = "";

        // Prompt user to enter their age
        System.out.print("Enter your age: ");

        // Check if input is a valid integer
        if (in.hasNextInt()) {

            // Read in the age and clear the buffer
            age = in.nextInt();
            in.nextLine();

            // If age is 21 or older, display wrist band message
            if (age >= 21) {
                System.out.println("You get a paper wrist band!");
            }

        } else {

            // Read bad input as a String and display error message
            trash = in.nextLine();
            System.out.println("\"" + trash + "\" is not a valid age.");
            System.out.println("Retry and enter a valid amount!");
        }

    }
}