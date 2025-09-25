package com.pluralsight;

import java.util.Scanner;

public class SandwichShop {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Step 1: Ask sandwich size
        System.out.println("Welcome to the Sandwich Shop!");
        System.out.println("Enter the size of the sandwich:");
        System.out.println("1. Regular ($5.45)");
        System.out.println("2. Large ($8.95)");
        int sizeChoice = scanner.nextInt();

        double price = 0.0;
        if (sizeChoice == 1) {
            price = 5.45;
        } else if (sizeChoice == 2) {
            price = 8.95;
        } else {
            System.out.println("Invalid choice. Defaulting to Regular.");
            price = 5.45;
        }

        // Step 2: Ask user age
        System.out.print("Please enter your age: ");
        int age = scanner.nextInt();

        // Step 3: Apply discounts
        if (age <= 17) {
            price = price * 0.90; // 10% discount
            System.out.println("Student discount applied (10%).");
        } else if (age >= 65) {
            price = price * 0.80; // 20% discount
            System.out.println("Senior discount applied (20%).");
        }

        // Step 4: Display cost
        System.out.printf("The final price of your sandwich is: $%.2f%n", price);

        scanner.close();
    }
}

