package com.pluralsight;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);

        System.out.print("Enter the first number: ");
        int num1 = read.nextInt();
        System.out.print("Enter the second number: ");
        int num2 = read.nextInt();
        read.nextLine(); // "eat" the leftover newline

        System.out.println("Possible calculations: \n (A)dd\n (S)ubtract\n (M)ultiply\n (D)ivide");
        System.out.print("Please select an option: ");
        String action = read.nextLine().toUpperCase(); // Convert to uppercase for easier matching

        // Using a switch or if/else with .equals()
        if (action.equals("A")) {
            int result;
            result = num1 + num2;
            System.out.println(num1 + " + " + num2 + " = " + result);
        } else if (action.equals("S")) {
            int result;
            result = num1 - num2;
            System.out.println(num1 + " - " + num2 + " = " + result);
        } else if (action.equals("M")) {
            int result;
            result = num1 * num2;
            System.out.println(num1 + " x " + num2 + " = " + result);
        } else if (action.equals("D")) {
            if (num2 != 0) {
                int result;
                result = num1 / num2;
                System.out.println(num1 + " / " + num2 + " = " + result);
            } else {
                System.out.println("Error: Cannot divide by zero.");
            }
        } else {
            System.out.println("Sorry, invalid choice.");
        }

        read.close(); // Good practice to close the scanner
    }
}

