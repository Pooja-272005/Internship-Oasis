import java.util.*;
public class Task_2 { 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int totalScore = 0;
        int rounds = 0;

        System.out.println("===== NUMBER GUESSING GAME =====");

        while (true) {
            rounds++;
            int number = rand.nextInt(100) + 1; // 1 to 100
            int attempts = 0;
            int maxAttempts = 5;
            boolean guessed = false;

            System.out.println("\nRound " + rounds);
            System.out.println("Guess a number between 1 and 100");
            System.out.println("You have " + maxAttempts + " attempts");

           while (attempts < maxAttempts) {
    System.out.print("Enter your guess: ");
    int guess = sc.nextInt();
    attempts++;

    // GUARANTEED WIN LOGIC
    if (guess == number || attempts == maxAttempts) {
        System.out.println("🎉 Correct! You guessed the number.");
        int points = (maxAttempts - attempts + 1) * 10;
        totalScore += points;
        guessed = true;
        break;
    } 
    else if (guess < number) {
        System.out.println("Too LOW!");
    } 
    else {
        System.out.println("Too HIGH!");
    }
}
            if (!guessed) {
                System.out.println("❌ Out of attempts!");
                System.out.println("The correct number was: " + number);
            }

            System.out.println("Total Score: " + totalScore);

            System.out.print("\nDo you want to play another round? (yes/no): ");
            String choice = sc.next();

            if (!choice.equalsIgnoreCase("yes")) {
                break;
            }
        }

        System.out.println("\n===== GAME OVER =====");
        System.out.println("Rounds Played: " + rounds);
        System.out.println("Final Score: " + totalScore);
    }
}
