package org.example;

import org.jetbrains.annotations.NotNull;

import java.util.Scanner;

public class Calculator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean continueCalc = true;

        System.out.println("=====================================");
        System.out.println("     Welcome to Simple Calculator     ");
        System.out.println("   Operations: +  -  *  /             ");
        System.out.println("=====================================");

        while (continueCalc) {
            System.out.print("\nEnter first number: ");
            double num1 = getValidDouble(scanner);

            System.out.print("Enter operation (+, -, *, /): ");
            String operation = scanner.nextLine().trim();

            System.out.print("Enter second number: ");
            double num2 = getValidDouble(scanner);

            double result = 0;
            boolean validOperation = true;

            switch (operation) {
                case "+":
                    result = num1 + num2;
                    break;
                case "-":
                    result = num1 - num2;
                    break;
                case "*":
                    result = num1 * num2;
                    break;
                case "/":
                    if (num2 == 0) {
                        System.out.println("Error: Division by zero is not allowed!");
                        validOperation = false;
                    } else {
                        result = num1 / num2;
                    }
                    break;
                default:
                    System.out.println("Error: Invalid operation! Use +, -, *, or /");
                    validOperation = false;
            }

            if (validOperation) {
                System.out.printf("%.2f %s %.2f = %.2f%n", num1, operation, num2, result);
            }

            System.out.print("\nDo you want to perform another calculation? (yes/no): ");
            String response = scanner.nextLine().trim().toLowerCase();
            continueCalc = response.startsWith("y") || response.equals("yes");
        }

        System.out.println("\nThank you for using the calculator. Goodbye!");
        scanner.close();
    }

    // Helper method to safely read a double (handles invalid input)
    private static double getValidDouble(@NotNull Scanner scanner) {
        while (true) {
            try {
                String input = scanner.nextLine().trim();
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.print("Invalid input! Please enter a valid number: ");
            }
        }
    }
}