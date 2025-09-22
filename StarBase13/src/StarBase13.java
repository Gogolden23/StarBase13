import java.util.Scanner;  // Import Scanner for user input

public class StarBase13 {
    public static void main(String[] args) {
        // Create a Scanner to read user input
        Scanner scanner = new Scanner(System.in);

        // Greeting message
        System.out.println("I am HAL, what is your name?");

        // Store user input in a variable
        String userName = scanner.nextLine();

        // Personalized welcome
        System.out.println("Hi " + userName + ", welcome to Starbase 13.\n");

        // Description of Starbase 13
        System.out.println("As your shuttle approaches, you see the massive silhouette of Starbase 13.");
        System.out.println("Its outer ring glimmers with thousands of windows, each lit like a tiny star.");
        System.out.println("Docking bays extend like giant arms, welcoming ships from across the galaxy.");
        System.out.println("The central command spire rises high above, topped with a glowing beacon.");
        System.out.println("From a distance, the station looks alive, bustling with activity and wonder.");

        // Close Scanner
        scanner.close();
    }
}

