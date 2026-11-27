//Edu/lis/24/117
//Nwukabu Hosea 
//Library and information science
//LAB 5
//TASK 5.7: Guessing Game.

import java.util.Scanner;

public class GuessingGame {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int secret = (int) (Math.random() * 200) + 1;
        int attempts = 0;
        int guess = 0;

        System.out.println("Guess the number (1 to 200):");

        while (guess != secret) {
            System.out.print("Enter your guess: ");
            guess = input.nextInt();
            attempts++;

            if (guess < secret) {
                System.out.println("Too low!");
            } else if (guess > secret) {
                System.out.println("Too high!");
            } else {
                System.out.println("Correct! You guessed it in " + attempts + " attempts.");
            }
        }

        input.close();
    }
}