package level1;

import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random random = new Random();

        int secretNumber = random.nextInt(100) + 1;
        int maxAttempts = 5;
        int attempts = 0;
        boolean found = false;

        System.out.println("===== NUMBER GUESSING GAME =====");
        System.out.println("I picked a number between 1 and 100.");
        System.out.println("You have " + maxAttempts + " attempts to guess it.");

        while (attempts < maxAttempts && found == false) {
            System.out.print("Enter your guess: ");
            int guess = input.nextInt();
            attempts = attempts + 1;

            if (guess < secretNumber) {
                System.out.println("Too low! The number is bigger than " + guess + ".");
            } else if (guess > secretNumber) {
                System.out.println("Too high! The number is smaller than " + guess + ".");
            } else {
                found = true;
                System.out.println("Correct! The number was " + secretNumber + ".");
                System.out.println("You won in " + attempts + " attempt(s).");
            }
        }

        if (found == false) {
            System.out.println("Game over. The number was " + secretNumber + ".");
        }

        input.close();
    }
}
