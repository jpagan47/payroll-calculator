package com.pluralsight;

import java.util.Scanner;

public class PayrollCalculator {
    public static void main(String[] args) {
        Scanner myScanner = new Scanner(System.in);
//        Step 1
//        Create a Java application named payroll-calculator that prompts the user to enter:
//− their name
        System.out.println("Enter your name: ");
        String userInput = myScanner.nextLine();

//− their hours worked (a floating point number)
        System.out.println("Total hours worked?");
        float hoursWorked = myScanner.nextFloat();

//− their pay rate (a floating point number) Calculate their gross pay.
        System.out.println("What is your pay rate? ");
        float payRate = myScanner.nextFloat();

//        Display the employee's name and their gross pay.
        System.out.printf( userInput + " you have worked " + hoursWorked + " and have made $%.2f" , (hoursWorked * payRate));

    }


}
