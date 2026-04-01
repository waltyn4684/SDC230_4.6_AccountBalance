// Name: Wallace Tyner
// Course: SDC230
// Assignment: SDC230 Performance Assessment - Account Balance Calculations
// Date: 03/30/2026
// Description: Handles account balance updates with user-defined exception and input validation

import java.util.Scanner;
import java.util.InputMismatchException;

// User-defined exception
class NegativeBalanceException extends Exception {
    public NegativeBalanceException(String message) {
        super(message);
    }
}

public class App {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        double balance = 0;

        System.out.println("Wallace Tyner - Week 4 PA Account Balance Calculations");

        // Get starting balance
        System.out.print("Please enter the starting balance: ");
        balance = input.nextDouble();

        while (true) {
            try {
                System.out.print("Please enter a credit or debit amount (0 to quit): ");
                double amount = input.nextDouble();

                if (amount == 0) {
                    break;
                }

                // Check if debit causes negative balance
                if (balance + amount < 0) {
                    throw new NegativeBalanceException(
                        "Amount entered will cause account to be negative."
                    );
                }

                // Valid update
                balance += amount;
                System.out.printf("The updated balance is: %.2f%n", balance);

            } catch (NegativeBalanceException e) {
                System.out.println("java.lang.Exception: " + e.getMessage());

            } catch (InputMismatchException e) {
                System.out.println("java.util.InputMismatchException");
                System.out.println("Please enter a numeric value.");
                input.next(); // clear bad input
            }
        }

        System.out.printf("The updated balance is: %.2f%n", balance);

        input.close();
    }
} 