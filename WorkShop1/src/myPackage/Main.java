package myPackage;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Workshop Registration & Invoice Generator ===");
        System.out.println("(Type 'Exit' as Participant Name anytime to quit)\n");

        while (true) {
            // 1. Participant Name Validation
            System.out.print("Enter participant name (or 'Exit'): ");
            String name = scanner.nextLine().trim();

            if (name.equalsIgnoreCase("Exit")) {
                System.out.println("Exiting registration system. Thank you!");
                break;
            }

            if (name.isEmpty()) {
                System.out.println("Error: Participant name cannot be blank.\n");
                continue;
            }

            // 2. Seat Count Validation (1 to 20)
            System.out.print("Enter seat count (1-20): ");
            if (!scanner.hasNextInt()) {
                System.out.println("Error: Seat count must be a valid integer.\n");
                scanner.nextLine(); // clear invalid token
                continue;
            }
            int seats = scanner.nextInt();
            scanner.nextLine(); // consume trailing newline

            if (seats < 1 || seats > 20) {
                System.out.println("Error: Seat count must be between 1 and 20.\n");
                continue;
            }

            // 3. Ticket Category Validation (1 = Student, 2 = Professional)
            System.out.print("Enter ticket category (1 = Student, 2 = Professional): ");
            String categoryInput = scanner.nextLine().trim();

            String categoryName;
            double rate;

            if (categoryInput.equals("1")) {
                categoryName = "Student";
                rate = 1200.0;
            } else if (categoryInput.equals("2")) {
                categoryName = "Professional";
                rate = 2000.0;
            } else {
                System.out.println("Error: Invalid ticket category. Choose 1 or 2.\n");
                continue;
            }

            // 4. Early-Bird Status Validation (Y/N)
            System.out.print("Early-bird status (Y/N): ");
            String earlyBirdInput = scanner.nextLine().trim().toUpperCase();

            boolean isEarlyBird;
            if (earlyBirdInput.equals("Y")) {
                isEarlyBird = true;
            } else if (earlyBirdInput.equals("N")) {
                isEarlyBird = false;
            } else {
                System.out.println("Error: Invalid early-bird status. Enter 'Y' or 'N'.\n");
                continue;
            }

            // 5. Logic Order:
            // Subtotal -> Early-bird discount (10%) -> Group discount (5% if seats >= 5) -> Taxable amount -> GST (18%) -> Final amount
            double subtotal = seats * rate;

            double earlyBirdDiscount = isEarlyBird ? subtotal * 0.10 : 0.0;
            double afterEarlyBird = subtotal - earlyBirdDiscount;

            double groupDiscount = (seats >= 5) ? afterEarlyBird * 0.05 : 0.0;
            double taxableAmount = afterEarlyBird - groupDiscount;

            double gstAmount = taxableAmount * 0.18;
            double finalAmount = taxableAmount + gstAmount;

            // 6. Print Itemized Invoice
            System.out.println("\n=============================================");
            System.out.println("           WORKSHOP ITEMIZED INVOICE");
            System.out.println("=============================================");
            System.out.printf("Participant Name : %s%n", name);
            System.out.printf("Ticket Category  : %s (₹%.2f/seat)%n", categoryName, rate);
            System.out.printf("Seats Booked     : %d%n", seats);
            System.out.println("---------------------------------------------");
            System.out.printf("Subtotal         : ₹%,.2f%n", subtotal);
            System.out.printf("Early-Bird (10%%) : -₹%,.2f%n", earlyBirdDiscount);
            System.out.printf("Group Disc. (5%%) : -₹%,.2f%n", groupDiscount);
            System.out.printf("Taxable Amount   : ₹%,.2f%n", taxableAmount);
            System.out.printf("GST (18%%)        : +₹%,.2f%n", gstAmount);
            System.out.println("---------------------------------------------");
            System.out.printf("Final Payable    : ₹%,.2f%n", finalAmount);
            System.out.println("=============================================\n");
        }

        scanner.close();
    }
}