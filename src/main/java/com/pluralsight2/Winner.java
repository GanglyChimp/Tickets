package com.pluralsight2;

import java.awt.*;
import java.util.Arrays;
import java.util.Scanner;

public class Winner

{
    static void main() {
        Scanner userInput = new Scanner(System.in);

        //home team name and score
        System.out.println("please enter home team");
        String homeTeam = userInput.next();
        System.out.println("what was the final score?");
        int homeScore = userInput.nextInt();
        System.out.println("Home Team: "+ homeTeam+ " |"+ homeScore );
        //Home:Visitor|
        //visitor team and score
        System.out.println("please enter Visiting team");
        String visitingTeam = userInput.next();
        System.out.println("what was the final score?");
        int visitingScore = userInput.nextInt();
        System.out.println("Visiting Team:"+ visitingTeam+ " |"+ visitingScore);
        String
        //visiting:home | 22 : 33
        //winner
        Arrays.asList(visitingScore, homeTeam , visitingScore, homeScore);
        System.out.println(visitingTeam, homeTeam, +" | ");

       // teamsPlaying();
        //finalScore();


       // static void finalScore() {
           // if (homeScore > visitingScore) ;
            {
           //     System.out.print(homeTeam + " with "teamScore + " Points, is the winner");
          //  }elif (homeTeam =)
            {
          //      System.out.print(awayTeam + "with" + teamScore + " Points, is the winner");
            }
        }
        //define teams
        //have user imput score
        //print winner
    }
}
