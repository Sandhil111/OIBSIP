import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        final int MAX_ATTEMPTS = 7;
        ArrayList<String> history = new ArrayList<>();
        int round = 0;
        String playAgain = "yes";

        while (playAgain.equalsIgnoreCase("yes")) {
            round++;
            int secret = random.nextInt(100) + 1;
            int attempts = 0;
            boolean won = false;

            System.out.println("\n--- Round " + round + " ---");
            System.out.println("I picked a number between 1 and 100. You have " + MAX_ATTEMPTS + " attempts.");

            while (attempts < MAX_ATTEMPTS) {
                System.out.print("Attempt " + (attempts + 1) + " of " + MAX_ATTEMPTS + " - Enter your guess: ");

                if (!sc.hasNextInt()) {
                    System.out.println("Please enter a valid number.");
                    sc.next();
                    continue;
                }

                int guess = sc.nextInt();
                attempts++;

                if (guess > secret) {
                    System.out.println("Too High!");
                } else if (guess < secret) {
                    System.out.println("Too Low!");
                } else {
                    System.out.println("Correct!");
                    won = true;
                    break;
                }
            }

            if (won) {
            	history.add("Round " + round + " - guessed in " + attempts + " attempts");
            } else {
                System.out.println("You Lost! The number was " + secret);
                history.add("Round " + round + " - not guessed (number was " + secret + ")");
            }

            System.out.println("\nScore so far:");
            for (String record : history) {
                System.out.println(record);
            }

            System.out.print("\nPlay again? (y/n): ");
            playAgain = sc.next();
        }

        System.out.println("Thanks for playing!");
    }
}