package com.pluralsight;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.println("Hello and welcome!");
        Scanner sc = new Scanner(System.in);

        // known values
        double priceOfBasicCarRentalPerDay = 29.99;
        double priceOfChoiceTollTag = 3.95;
        double priceOfChoiceGPS = 2.95;
        double priceOfChoiceRoadSideAssistance = 3.95;
        float percentSurchargeForUnderage = .30f;
        int userAgeLimit = 25;


        // values i need for user
        System.out.print("When do you want to rent a car? ");
        String pickupDate = sc.nextLine();

        System.out.print("How many days do you need it? ");
        int numberOfDays = sc.nextInt();
        sc.nextLine();

        System.out.print("Do you want a toll tag? (y/n): ");
        boolean choiceTollTag = sc.nextLine().equalsIgnoreCase("y");

        System.out.print("Do you want a GPS? (y/n): ");
        boolean choiceGPS = sc.nextLine().equalsIgnoreCase("y");

        System.out.print("Do you want Road Side Assistance? (y/n): ");
        boolean choiceRoadSideAssistance = sc.nextLine().equalsIgnoreCase("y");

        System.out.print("How old are you? ");
        int age  = sc.nextInt();
        sc.nextLine();


        // calculate
        double basicCarRentalAmount = numberOfDays * priceOfBasicCarRentalPerDay;

        double choicePerDayCumulative = (choiceTollTag) ? priceOfChoiceTollTag : 0;
        choicePerDayCumulative += (choiceGPS) ? priceOfChoiceGPS : 0;
        choicePerDayCumulative += (choiceRoadSideAssistance) ? priceOfChoiceRoadSideAssistance : 0;

        double choiceAmount = choicePerDayCumulative * numberOfDays;

        double underageSurcharge = 0;

        if (age < userAgeLimit) {
            underageSurcharge = basicCarRentalAmount * percentSurchargeForUnderage;
        }

        double totalCost = basicCarRentalAmount + choiceAmount + underageSurcharge;


        // output total
        System.out.println("Here is the quote for your rental: ");
        System.out.printf("Basic Car Rental: $%.2f\n",basicCarRentalAmount);
        System.out.printf("Choices: $%.2f\n",choiceAmount);
        System.out.printf("Underage Surcharge: $%.2f\n",underageSurcharge);
        System.out.printf("Total Cost: $%.2f\n",totalCost);




    }
}