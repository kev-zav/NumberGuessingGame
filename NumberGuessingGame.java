import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {
    public static void main(String[] args) {
        Random rand = new Random();
        int number = rand.nextInt(100) + 1;
        Scanner scanner = new Scanner(System.in);

        int guess = 0;
        while (guess != number){    
            System.out.println("Enter your guess: ");
            try {
                guess = scanner.nextInt();
                if (guess < number) {
                    System.out.println("Guess is lesser than the number.");
                } else if (guess > number) {
                    System.out.println("Guess is larger than the number.");
                } else {
                    System.out.println("Correct! The number was " + number);
                }
            } catch (InputMismatchException e) {
                System.out.println("Please enter a valid number. ");
                scanner.next();
            }
        }
        scanner.close();
    }
}



