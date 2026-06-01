/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.rolldices;

import java.util.Scanner;
import java.util.Random;

/**
 * @author Claudia
 */
public class RollDices {

    public static void main(String[] args) {
        Scanner data = new Scanner(System.in);
        Random random = new Random();

        int lives = 5;
        int totalRolls = 0;
        int consecutiveMatches = 0;
        int evenSumCount = 0;
        int oddSumCount = 0;
        int equalDiceCount = 0;

        String playerName;

        System.out.println("::: WELCOME TO ROLLDICES :::");
        System.out.print("Enter your player name: ");
        playerName = data.nextLine();

        System.out.println("\nHello " + playerName + "! You start with " + lives + " lives.");
        System.out.println("Press Enter to start rolling the dice...");
        data.nextLine();

        while (lives > 0) {
            totalRolls++; 
            System.out.println("\n--- Roll L" + totalRolls + " ---");
            int dice1 = rollDice(random);
            int dice2 = rollDice(random);
            int sum = dice1 + dice2;

            System.out.println("Dice 1: [" + dice1 + "] | Dice 2: [" + dice2 + "]");
            System.out.println("Sum: " + sum);
            
            if (dice1 == dice2) {
                equalDiceCount++;
                consecutiveMatches++; 
                System.out.println("-> Matching dice!");
                if (dice1 == 6) {
                    lives++;
                    System.out.println("-> Amazing! Double 6 grants you +1 extra life!");
                }
            }
            else
            
            {
                consecutiveMatches = 0; 
            }
            if (sum % 2 != 0) {
                oddSumCount++;
                lives--;
                System.out.println("-> Odd sum! You lose 1 life.");
            } else {
                evenSumCount++;
                System.out.println("-> Even sum! Safe roll, game continues.");
            }
            System.out.println("Remaining Lives: " + lives);

            if (consecutiveMatches == 3) {
                System.out.println("\n*********************************");
                System.out.println("::: YOU WIN :::");
                System.out.println("You rolled matching dice 3 times consecutively!");
                System.out.println("*********************************");
                break; 
            }

            if (lives <= 0) {
                System.out.println("\n!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
                System.out.println("::: GAME OVER :::");
                System.out.println("You have lost all your lives.");
                System.out.println("!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
                break; 
            }

            System.out.print("Press Enter for the next roll...");
            data.nextLine();
        }

     
        System.out.println("\n=================================");
        System.out.println("         FINAL REPORT            ");
        System.out.println("=================================");
        System.out.println("Player Name: " + playerName);
        System.out.println("Total number of rolls (N): " + totalRolls);
        System.out.println("Total rolls with EVEN sum: " + evenSumCount);
        System.out.println("Total rolls with ODD sum : " + oddSumCount);
        System.out.println("Total rolls with EQUAL dice: " + equalDiceCount);
        System.out.println("=================================");

        data.close();
    }

    public static int rollDice(Random random) {
        return random.nextInt(6) + 1;
    }
}