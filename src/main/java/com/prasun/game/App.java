package com.prasun.game;

import java.util.Random;
import java.util.Scanner;

public class App {

    private static final Scanner SC = new Scanner(System.in);
    private static final Random RND = new Random();

    public static void main(String[] args) {
        System.out.println("=== Guess The Number ===");

        while (true) {
            Difficulty diff = chooseDifficulty();
            playOneRound(diff);

            System.out.print("\nPlay again? (y/n): ");
            String again = SC.nextLine().trim().toLowerCase();
            if (!again.equals("y") && !again.equals("yes")) {
                System.out.println("Bye!");
                break;
            }
        }
    }

    private static void playOneRound(Difficulty diff) {
        int secret = RND.nextInt(diff.maxNumber) + 1; // 1..maxNumber
        int attemptsLeft = diff.maxAttempts;

        System.out.println("\nDifficulty: " + diff.label);
        System.out.println("I picked a number from 1 to " + diff.maxNumber + ".");
        System.out.println("You have " + diff.maxAttempts + " attempts.");

        while (attemptsLeft > 0) {
            int guess = readInt("Enter your guess: ", 1, diff.maxNumber);
            attemptsLeft--;

            if (guess == secret) {
                int used = diff.maxAttempts - attemptsLeft;
                System.out.println("Correct! You guessed it in " + used + " attempt(s).");
                return;
            }

            if (guess < secret) {
                System.out.println("Too low. Attempts left: " + attemptsLeft);
            } else {
                System.out.println("Too high. Attempts left: " + attemptsLeft);
            }
        }

        System.out.println("Out of attempts! The number was: " + secret);
    }

    private static Difficulty chooseDifficulty() {
        while (true) {
            System.out.println("\nChoose difficulty:");
            System.out.println("1) Easy   (1-50,  10 attempts)");
            System.out.println("2) Medium (1-100, 8 attempts)");
            System.out.println("3) Hard   (1-200, 6 attempts)");

            int c = readInt("Enter 1/2/3: ", 1, 3);
            switch (c) {
                case 1: return new Difficulty("Easy", 50, 10);
                case 2: return new Difficulty("Medium", 100, 8);
                case 3: return new Difficulty("Hard", 200, 6);
                default: /* unreachable due to validation */ break;
            }
        }
    }

    private static int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String line = SC.nextLine().trim();

            try {
                int val = Integer.parseInt(line);
                if (val < min || val > max) {
                    System.out.println("Please enter a number between " + min + " and " + max + ".");
                    continue;
                }
                return val;
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Try again.");
            }
        }
    }

    private static final class Difficulty {
        final String label;
        final int maxNumber;
        final int maxAttempts;

        Difficulty(String label, int maxNumber, int maxAttempts) {
            this.label = label;
            this.maxNumber = maxNumber;
            this.maxAttempts = maxAttempts;
        }
    }
}
