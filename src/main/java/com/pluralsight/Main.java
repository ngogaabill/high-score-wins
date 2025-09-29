package com.pluralsight;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        Scanner scnr = new Scanner(System.in);
        System.out.print("Please enter a game score: ");
        String input = scnr.nextLine().trim();
        String[] results = input.split("\\|");          //Hold the user input and split it as team names and scores
        String[] teamNames = results[0].split(":");     // String array for team names
        String[] teamScores = results[1].split(":");    //String array for team Scores

        String team1 = teamNames[0]; //first name
        String team2 = teamNames[1];//second name
        int homeScore = Integer.parseInt(teamScores[0]);
        int visitorScore = Integer.parseInt(teamScores[1]);
        //Home:Visitor|21:9
        String winner = (homeScore > visitorScore) ? team1 : team2; //Holdd the winner team Name
        System.out.println("Winner: " + winner);
    }
}