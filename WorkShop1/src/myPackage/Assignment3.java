package myPackage;

import java.util.Scanner;

// Custom Exception
class InvalidPaymentException extends Exception {
    public InvalidPaymentException(String message) {
        super(message);
    }
}

public class Assignment3 {

    static Scanner sc = new Scanner(System.in);

    static double validatePayment(double amount, double outstanding)
            throws InvalidPaymentException {

        if (amount < 0) {
            throw new InvalidPaymentException("Negative payment is not allowed.");
        }

        if (amount == 0) {
            throw new InvalidPaymentException("Payment cannot be zero.");
        }

        if (amount > outstanding) {
            throw new InvalidPaymentException(
                "Payment cannot exceed outstanding fee.");
        }

        return amount;
    }

    // Payment Calculation Method
    static void calculatePayment(double fee, double paid) {

        double balance = fee - paid;

        System.out.println("\n----- Payment Details -----");
        System.out.println("Total Course Fee: " + fee);
        System.out.println("Total Paid: " + paid);
        System.out.println("Remaining Balance: " + balance);

        if (balance == 0) {
            System.out.println("Payment Status: Paid");
        } else if (paid > 0) {
            System.out.println("Payment Status: Partially Paid");
        } else {
            System.out.println("Payment Status: Pending");
        }
    }

    // Receipt Display Method
    static void displayReceipt(String id, String name,
                               double fee, double paid) {

        System.out.println("\n========== FEE RECEIPT ==========");
        System.out.println("Student ID: " + id);
        System.out.println("Student Name: " + name);
        System.out.println("Course Fee: " + fee);
        System.out.println("Amount Paid: " + paid);
        System.out.println("Outstanding Fee: " + (fee - paid));
        System.out.println("=================================");
    }

    public static void main(String[] args) {

        try {
            System.out.print("Enter Student ID: ");
            String id = sc.nextLine();

            System.out.print("Enter Student Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Course Fee: ");
            double fee = Double.parseDouble(sc.nextLine());

            if (fee <= 0) {
                throw new InvalidPaymentException("Course fee must be greater than zero.");
            }

            double totalPaid = 0;

            while (totalPaid < fee) {

                System.out.print("Enter Amount to Pay: ");
                double amount = Double.parseDouble(sc.nextLine());

                double outstanding = fee - totalPaid;

                totalPaid += validatePayment(amount, outstanding);

                System.out.println("Payment Successful!");

                System.out.print("Pay another installment? (yes/no): ");
                String choice = sc.nextLine();

                if (!choice.equalsIgnoreCase("yes")) {
                    break;
                }
            }

            calculatePayment(fee, totalPaid);
            displayReceipt(id, name, fee, totalPaid);

        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter numeric values only.");
        } catch (InvalidPaymentException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("\nProgram Ended.");
        }
    }
}