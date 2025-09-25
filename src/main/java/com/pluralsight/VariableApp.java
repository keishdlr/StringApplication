package com.pluralsight;

public class VariableApp {

    public static void main(String[] args) {
    // Step 1
        // Declare some variables and print out a value and description

        // Variable for my favorite color and print it out
        String fav_color = "Blue";
        System.out.println(fav_color + " is my favorite color");

        // Variable for the year we started this class
        int yearStarted = 2025;
        System.out.println(yearStarted + " is when I started LTCA");

        //Variable that stores my middle initial
        char middleInitial = 'C';
        System.out.println(middleInitial + " is my middle initial");

        //Variable to know if I have pets
        boolean pets = true;
        System.out.println( pets + " I have 2 dogs");

        //Variable for a nice message
        String message = "Have a good day!";
        System.out.println(message);
    // Step 2

        // Declare AND initialize variables

        //Number of days in a week
        int week = 7;
        System.out.println("There are " + week + " days in a week");

        //Price of coffee
        double price_coffee = 4.99;
        System.out.println("The price of coffee is " + price_coffee);

        //Favorite letter
        char letter = 'A';
        System.out.println("My favorite letter is " + letter);

        //Check for rain
        boolean rain = false;
        System.out.println( rain + ", It's not raining");

    }
}
