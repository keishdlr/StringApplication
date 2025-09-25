package com.pluralsight;

import java.sql.SQLOutput;

public class Receipt {

    public static void main(String[] args) {

        // create variables for an item name and an item price

        String itemName = "avocados";
        double itemPrice = 2.99;

        //create a quantity variable

        int quantity = 3;

        //print out a sentence describing what I bought, how many, and the price
        System.out.println("I bought " + quantity + " " + itemName + " for " + itemPrice * quantity);

    }

}
