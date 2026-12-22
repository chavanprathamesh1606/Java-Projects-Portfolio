package myPackage;
import java.util.Scanner;

public class Academy {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Academy Monthly Trainer Salary Processor ===");
        System.out.println("(Type 'Exit' as Trainer Name anytime to quit)\n");

        double totalPayout = 0.0;
        int processedCount = 0;

        while (true) {
            // 1. Trainer Name Validation
            System.out.print("Enter trainer name (or 'Exit'): ");
            String name = scanner.nextLine().trim();

            if (name.equalsIgnoreCase("Exit")) {
                break;
            }

            if (name.isEmpty()) {
                System.out.println("Error: Trainer name cannot be blank.\n");
                continue;
            }

            // 2. Base Salary Validation (> 0)
            System.out.print("Enter base salary (> 0): ");
            if (!scanner.hasNextDouble()) {
                System.out.println("Error: Base salary must be a valid number.\n");
                scanner.nextLine(); // clear invalid token
                continue;
            }
            double baseSalary = scanner.nextDouble();
            scanner.nextLine(); // consume trailing newline

            if (baseSalary <= 0) {
                System.out.println("Error: Base salary must be greater than zero.\n");
                continue;
            }

            // 3. Working Days Validation (1 to 31)
            System.out.print("Enter working days (1-31): ");
            if (!scanner.hasNextInt()) {
                System.out.println("Error: Working days must be a valid integer.\n");
                scanner.nextLine(); // clear invalid token
                continue;
            }
            int workingDays = scanner.nextInt();
            scanner.nextLine(); // consume trailing newline

            if (workingDays < 1 || workingDays > 31) {
                System.out.println("Error: Working days must be between 1 and 31.\n");
                continue;
            }

            // 4. Present Days Validation (>= 0)
            System.out.print("Enter days present: ");
            if (!scanner.hasNextDouble()) {
                System.out.println("Error: Days present must be a valid number.\n");
                scanner.nextLine(); // clear invalid token
                continue;
            }
            double presentDays = scanner.nextDouble();
            scanner.nextLine(); // consume trailing newline

            if (presentDays < 0) {
                System.out.println("Error: Present days cannot be negative.\n");
                continue;
            }

            // 5. Approved Paid-Leave Days Validation (>= 0 and sum <= working days)
            System.out.print("Enter approved paid-leave days: ");
            if (!scanner.hasNextDouble()) {
                System.out.println("Error: Paid-leave days must be a valid number.\n");
                scanner.nextLine(); // clear invalid token
                continue;
            }
            double approvedPaidLeave = scanner.nextDouble();
            scanner.nextLine(); // consume trailing newline

            if (approvedPaidLeave < 0) {
                System.out.println("Error: Approved paid-leave days cannot be negative.\n");
                continue;
            }

            if ((presentDays + approvedPaidLeave) > workingDays) {
                System.out.println("Error: Sum of present days and paid-leave days cannot exceed working days.\n");
                continue;
            }

            // 6. Core Calculations
            double payableDays = presentDays + approvedPaidLeave;
            double dailyRate = baseSalary / workingDays;
            double attendancePercentage = (payableDays / workingDays) * 100.0;

            double penalty = (attendancePercentage < 75.0) ? (baseSalary * 0.02) : 0.0;
            double grossPayable = dailyRate * payableDays;
            double finalPayable = Math.max(0.0, grossPayable - penalty);

            totalPayout += finalPayable;
            processedCount++;

            // 7. Print Salary Slip
            System.out.println("\n=============================================");
            System.out.println("           TRAINER MONTHLY SALARY SLIP");
            System.out.println("=============================================");
            System.out.printf("Trainer Name         : %s%n", name);
            System.out.printf("Base Salary          : ₹%,.2f%n", baseSalary);
            System.out.printf("Daily Rate           : ₹%,.2f%n", dailyRate);
            System.out.printf("Payable Days         : %.1f / %d%n", payableDays, workingDays);
            System.out.printf("Attendance %%         : %.2f%%%n", attendancePercentage);
            System.out.println("---------------------------------------------");
            System.out.printf("Gross Payable        : ₹%,.2f%n", grossPayable);
            System.out.printf("Penalty (2%%)         : -₹%,.2f%n", penalty);
            System.out.println("---------------------------------------------");
            System.out.printf("Final Payable        : ₹%,.2f%n", finalPayable);
            System.out.println("=============================================\n");

            if (processedCount == 3) {
                System.out.printf(">>> Total Payout for 3 Trainers: ₹%,.2f <<<%n%n", totalPayout);
                totalPayout = 0.0;
                processedCount = 0;
            }
        }

        if (processedCount > 0) {
            System.out.printf("%nTotal Payout for %d Trainer(s): ₹%,.2f%n", processedCount, totalPayout);
        }
        System.out.println("Exiting salary processor. Thank you!");
        scanner.close();
    }
}