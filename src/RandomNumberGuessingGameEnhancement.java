/****************************************************************
 * Enhanced Random Number Guessing Game                         *
 * This program generates a random number and asks the user     *
 * to guess what the number is.                                 *
 * The program also counts the number of guesses made.          *
 ****************************************************************/

import java.util.Scanner;    // Needed for Scanner class
import java.util.Random;     // Needed for Random class

public class RandomNumberGuessingGameEnhancement
{
    public static void main(String[] args)
    {
        //*******************************************************
        // Variable declarations                                *
        //*******************************************************
        int randomNumber;    // The random number to guess
        int userGuess;       // User's guess
        int guessCount = 0;  // Counter for number of guesses

        //*******************************************************
        // Create Scanner and Random objects                    *
        //*******************************************************
        Scanner keyboard = new Scanner(System.in);
        Random random = new Random();

        //*******************************************************
        // Generate random number between 1 and 100             *
        //*******************************************************
        randomNumber = random.nextInt(100) + 1;

        //*******************************************************
        // Display instructions to the user                     *
        //*******************************************************
        System.out.println("Try to guess the number I selected.");

        //*******************************************************
        // User guessing do-while loop                          *
        //*******************************************************
        do
        {
            System.out.print("Enter your guess (1 - 100): ");
            userGuess = keyboard.nextInt();

            //***************************************************
            // Input validation                                 *
            //***************************************************
            while (userGuess < 1 || userGuess > 100)
            {
                System.out.println("Please enter a number between 1 and 100: ");
                userGuess = keyboard.nextInt();
            }

            //***************************************************
            // Increment guess counter                          *
            //***************************************************
            guessCount++;

            //***************************************************
            // Compare user's guess with the random number      *
            // and display appropriate message                  *
            //***************************************************
            if (userGuess > randomNumber)
            {
                System.out.println("Too high, try again.");
            }
            else if (userGuess < randomNumber)
            {
                System.out.println("Too low, try again.");
            }
            else
            {
                System.out.println("Congratulations. You guessed the number!");
                System.out.println("It took you " + guessCount + " guesses.");
            }

        } while (userGuess != randomNumber);

        //*******************************************************
        // Display developer credit and close scanner           *
        //*******************************************************
        System.out.println();
        System.out.println("Developed by: Nikita Baiborodov");
    }
}
