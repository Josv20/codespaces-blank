import java.util.Scanner;
import java.util.Random;

public class Project_Josiah_Villarreal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int answer = random.nextInt(100) + 1; // random number 1–100
        int guess = 0;

        System.out.println("I'm thinking of a number between 1 and 100.");

        while (guess != answer) {
            System.out.print("Enter your guess: ");
            guess = scanner.nextInt();

            if (guess > answer) {
                System.out.println("Too high!");
            } else if (guess < answer) {
                System.out.println("Too low!");
            } else {
                System.out.println("Correct! The number was " + answer + ".");
            }
        }

        scanner.close();
    }
}