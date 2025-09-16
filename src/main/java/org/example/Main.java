package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args){

        // ❎ variable = a reusable container for a value
        //               a variable behaves as if it was a value it contains

        // 🔴 Primitive = simple value stored directly in memory (stack)
        // 🔵 Reference = memory address (stack) that points to the (heap)

        // 🔴 Primitive vs 🔵 Reference
        //    ----------      ----------
        //      int             string
        //      double          array
        //      char            object
        //      boolean

        // 2 steps to creating a variable
        // -------------------------------
        // 1. declaration
        // 2. assignment



        // PRIMITIVE DATA TYPES
        // WORKING WITH INTEGERS
        int age = 30;
        int year = 2025;
        int quantity = 1;
        //System.out.println("Current year: " + year);



        // WORKING WITH DOUBLES
        // If storing an int as a double, it will just add .0 value
        double price = 19999.99;
        double gpa = 3.5;
        double temperature = -12.5;
        //System.out.println(price);




        // WORKING WITH CHARACTERS
        // Char is always in single quotes ''

        char grade = 'A';
        char symbol = '!';
        char currency = '$';
        //System.out.println(symbol);




        // WORKING WITH BOOLEANS: True or False

        boolean isStudent = false;
        boolean forSale = true;
        boolean isOnline = true;

        /*
        if(isStudent){
            System.out.println("You are a student!");
        }
        else{
            System.out.println("You are not a student!");
        }
         */





        // WORKING WITH STRINGS: A series of characters

        String name = "Your Name";
        String food = "pizza";
        String email = "random321@email.com";
        String car = "Mustang";
        String color = "red";

        System.out.println("You are " + age + " years old buying a " + color + " " + year + " " + car);
        System.out.println("The price is: " + currency + price);

        if(forSale){
            System.out.println("There is a " + car + " for sale");
        }
        else{
            System.out.println("The " + car + " is not for sale");
        }



    }
}