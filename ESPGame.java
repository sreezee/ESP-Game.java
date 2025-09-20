/*
 * Class: CMSC203
 * Instructor:
 * Description: ESP (extrasensory perception) guessing game that reads color names from colors.txt,
 *              lets the user guess the computer's random color, validates input, and writes a report.
 * Due: 09/19/2025
 * Platform/compiler:  tested with java command line and Eclipse
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any source. I have not given my code to any student.
 * Print your Name here: sakina rezaee
 */

package template;
// add import libraries
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Random;
import java.util.Scanner;
//start the program
public class ESPGame {
    public static void main(String[] args) {
    	//Defining constants and objects
        final int ROUNDS = 3;   // still keep rounds constant
        Scanner in = new Scanner(System.in);
        Random rand = new Random();

        boolean playAgain = true;   // allow to start game
        int lastCorrect = 0;      //store correct answer

        System.out.println("CMSC203 Assignment1: Test your ESP skills!");
        System.out.println("Welcome to ESP - extrasensory perception!");

        while (playAgain) {       //main whjle loop 
            // display menu
            System.out.println("\n1 - show first 16 colors");
            System.out.println("2 - show first 10 colors");
            System.out.println("3 - show first 5 colors");
            System.out.println("4 - Exit");
            System.out.print("Enter option: ");
            int option = in.nextInt();
            in.nextLine();

            if (option == 4) break;   //exit the game

            int limit = 16;   //choosing how many color to display
            if (option == 2) limit = 10;
            if (option == 3) limit = 5;

            // open the colors file and read it 
            System.out.println("\nColors:");
            try {
                Scanner f = new Scanner(new File("colors.txt"));
                int shown = 0, num = 1;
                while (f.hasNextLine() && shown < limit) {
                    String c = f.nextLine();
                    if (!c.isEmpty()) {
                        System.out.println(num + " " + c);
                        num++;
                        shown++;
                    }
                }
                f.close();
            } catch (FileNotFoundException e) {
                System.out.println("Error: colors.txt not found.");
                in.close();
                return;
            }

            // play 3 rounds
            int correct = 0;
            for (int r = 1; r <= ROUNDS; r++) {
                System.out.println("\nRound " + r);
                int targetIndex = rand.nextInt(limit) + 1;

                String target = "";
                try {
                    Scanner f2 = new Scanner(new File("colors.txt"));
                    int idx = 0;
                    while (f2.hasNextLine() && idx < targetIndex) {
                        String line = f2.nextLine().trim();
                        if (!line.isEmpty()) {
                            idx++;
                            if (idx == targetIndex) target = line;
                        }
                    }
                    f2.close();
                } catch (FileNotFoundException e) {
                    System.out.println("Error: colors.txt not found.");
                    in.close();
                    return;
                }

                System.out.print("Enter your guess: ");  //user's guess 
                String guess = in.nextLine();

                if (guess.equalsIgnoreCase(target)) correct++;  //computer's guss
                System.out.println("I was thinking of " + target + ".");
            }
             // end of game 
            System.out.println("\nGame Over");
            System.out.println("You guessed " + correct + " out of " + ROUNDS + " correctly.");
            lastCorrect = correct;
             //play again
            System.out.print("\nPlay again? Yes/No: ");
            String ans = in.nextLine();
            playAgain = ans.equalsIgnoreCase("Yes");
        }

        // collect user's info
        System.out.print("\nEnter your name: ");
        String name = in.nextLine();
        System.out.print("Describe yourself: ");
        String desc = in.nextLine();
        System.out.print("Due Date (MM/DD/YY): ");
        String due = in.nextLine();

        // Display all data
        System.out.println("\nGame Over");
        System.out.println("You guessed " + lastCorrect + " out of 3 colors correctly.");
        System.out.println("Username: " + name);
        System.out.println("User Description: " + desc);
        System.out.println("Date: " + due);

        // write data to result file and close
        try {
            PrintWriter out = new PrintWriter("EspGameResults.txt");
            out.println("Game Over");
            out.println("You guessed " + lastCorrect + " out of 3 colors correctly.");
            out.println("Due Date: " + due);
            out.println("Username: " + name);
            out.println("User Description: " + desc);
            out.println("Date: " + due);
            out.close();
        } catch (FileNotFoundException e) {
            System.out.println("Could not write file.");
        }

        in.close();
    }
}


