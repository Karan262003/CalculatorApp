package com.karan.calculator;

import java.util.InputMismatchException;
import java.util.Scanner;

public class CalculatorApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            printMenu();
            try {
                System.out.print("Enter your choice: ");
                choice = sc.nextInt();

                if (choice == 5) {
                    System.out.println("Exiting Calculator... Thank you!");
                    break;
                }

                System.out.print("Enter first number: ");
                double num1 = sc.nextDouble();
                System.out.print("Enter second number: ");
                double num2 = sc.nextDouble();

                double result;
                switch (choice) {
                    case 1:
                        result = CalculatorOperations.add(num1, num2);
                        System.out.println("Result: " + result);
                        break;
                    case 2:
                        result = CalculatorOperations.subtract(num1, num2);
                        System.out.println("Result: " + result);
                        break;
                    case 3:
                        result = CalculatorOperations.multiply(num1, num2);
                        System.out.println("Result: " + result);
                        break;
                    case 4:
                        try {
                            result = CalculatorOperations.divide(num1, num2);
                            System.out.println("Result: " + result);
                        } catch (ArithmeticException e) {
                            System.out.println("Error: " + e.getMessage());
                        }
                        break;
                    default:
                        System.out.println("Invalid choice! Please try again.");
                }
            } catch (InputMismatchException ime) {
                System.out.println("Invalid input! Please enter numeric values only.");
                sc.nextLine(); // clear bad token
                choice = -1; // keep looping
            }
            System.out.println("---------------------------");
        } while (true);

        sc.close();
    }

    private static void printMenu() {
        System.out.println("===== Calculator Menu =====");
        System.out.println("1. Addition");
        System.out.println("2. Subtraction");
        System.out.println("3. Multiplication");
        System.out.println("4. Division");
        System.out.println("5. Exit");
    }
}
