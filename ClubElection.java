package com.mycompany.iterationexamples;

import java.util.Scanner;

// Insert program header

/**
 * Purpose: Club Election Programme
 * Student Name:
 * Student Number: 
 * Date: Nov 2026
 */

public class ClubElection {
    public static void main(String[] args) {
        //Create a Scanner object
        Scanner scanner = new Scanner(System.in);
        
        //Declare and initialise variables 
        String winnerName = "";
        int highestVotes = -1;
        boolean isTie = false; // Tracks whether there is currently a tie

        
        System.out.println("Enter the number of candidates");
        int numCandidates = scanner.nextInt();
        scanner.nextLine(); 


        for (int i = 1; i <= numCandidates; i++) {
            System.out.println("Enter the name of candidate " + i);
            String name = scanner.nextLine();

            System.out.println("Enter votes for " + name);
            int votes = scanner.nextInt();
            scanner.nextLine(); 

            if (votes > highestVotes) {
                // New outright leader found: reset the name and tie flag
                highestVotes = votes;
                winnerName = name;
                isTie = false; 
            } else if (votes == highestVotes) {
                // Tie found: append the new name to the existing winner(s)
                winnerName = winnerName + " and " + name;
                isTie = true;
            }
        }

        // Adjust the final message depending on whether there was a tie
        if (isTie) {
            System.out.println("There was a tie between " + winnerName + " with " + highestVotes + " votes each");
        } else {
            System.out.println(winnerName + " had the highest number of votes with a total of " + highestVotes);
        }
        
        scanner.close();
    }
}

