package com.pluralsight;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;


public class Voucher
{
    static void main()
    {
        Scanner userInput = new Scanner(System.in);
        //imput user name
        System.out.println("Please enter a name for this order: Last, First name" );
        String ticketHolder = userInput.nextLine();
        System.out.println("Welcome " + ticketHolder);

        //date of visit
        System.out.println("Please enter the date you wish to attend: 'mm/dd/yyy' ");
        String showDate = userInput.nextLine();
        DateTimeFormatter formatter;
        formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
        LocalDate dateOfShow = LocalDate.parse(showDate, formatter);
        //tickets bought
        System.out.println(dateOfShow.format(formatter));

        System.out.println("How many Tickets? ");
        int ticketNum = userInput.nextInt();
        System.out.println("you ordered:" + ticketNum + " Tickets");
        //ask the  user if the number is correct?
        //System.out.println("is "+ticketNum+ "correct? Y/n?" );
        //while True:


        //display results
        System.out.println(ticketNum+" Tickets reserved for the date of "+showDate+" under "+ticketHolder );
    }
}
