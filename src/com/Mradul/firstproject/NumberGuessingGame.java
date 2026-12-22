package com.Mradul.firstproject;
import java.util.Scanner;
import java.util.*;

public class NumberGuessingGame {
    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        Random random=new Random();
        System.out.println("==============================");
        System.out.println("     NUMBER GUESSING GAME");
        System.out.println("==============================");
        String playAgain;
                do {

                    int secretNumber = random.nextInt(100) + 1;
                    int guess = 0;
                    int attempts = 0;

                    System.out.println("\nI'm thinking of a number between 1 and 100.");

                    while (guess != secretNumber) {

                        System.out.print("Enter your guess: ");
                        guess = sc.nextInt();

                        attempts++;

                        if (guess > secretNumber) {
                            System.out.println("Too high! Try again.");
                        }
                        else if (guess < secretNumber) {
                            System.out.println("Too low! Try again.");
                        }
                        else {
                            System.out.println("\nCongratulations! You guessed it!");
                            System.out.println("Number: " + secretNumber);
                            System.out.println("Attempts: " + attempts);
                        }
                    }

                    System.out.print("\nDo you want to play again? (yes/no): ");
                    playAgain = sc.next();

                } while (playAgain.equalsIgnoreCase("yes"));

                System.out.println("\nThanks for playing!");

                sc.close();
            }
        }

