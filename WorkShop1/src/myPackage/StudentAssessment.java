package myPackage;
import java.util.Scanner;

public class StudentAssessment {

    static final String[] SUBJECTS = {
        "Java",
        "Database",
        "Web Technology",
        "Computer Networks",
        "Software Testing"
    };

    // 1. Method to calculate total marks
    public static double calculateTotal(double[] marks) {
        double total = 0;
        for (double m : marks) {
            total += m;
        }
        return total;
    }

    // 2. Method to calculate average marks
    public static double calculateAverage(double[] marks) {
        return calculateTotal(marks) / marks.length;
    }

    // 3. Method to check pass/fail (every subject must be >= 35)
    public static boolean isPassed(double[] marks) {
        for (double m : marks) {
            if (m < 35.0) {
                return false;
            }
        }
        return true;
    }

    // 4. Method to determine grade
    public static String calculateGrade(double average, boolean passed) {
        if (!passed) {
            return "F";
        }
        if (average >= 85.0) {
            return "A";
        } else if (average >= 70.0) {
            return "B";
        } else if (average >= 55.0) {
            return "C";
        } else {
            return "D";
        }
    }

    // 5. Method to find highest mark index
    public static int getHighestSubjectIndex(double[] marks) {
        int maxIdx = 0;
        for (int i = 1; i < marks.length; i++) {
            if (marks[i] > marks[maxIdx]) {
                maxIdx = i;
            }
        }
        return maxIdx;
    }

    // 6. Method to find lowest mark index
    public static int getLowestSubjectIndex(double[] marks) {
        int minIdx = 0;
        for (int i = 1; i < marks.length; i++) {
            if (marks[i] < marks[minIdx]) {
                minIdx = i;
            }
        }
        return minIdx;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Student Assessment and Result Analysis ===");
        System.out.println("(Type 'Exit' as Student Name anytime to quit)\n");

        double classTotalAverage = 0.0;
        int studentCount = 0;

        while (true) {
            // Student Name Validation
            System.out.print("Enter student name (or 'Exit'): ");
            String name = scanner.nextLine().trim();

            if (name.equalsIgnoreCase("Exit")) {
                break;
            }

            if (name.isEmpty()) {
                System.out.println("Error: Student name cannot be blank.\n");
                continue;
            }

            // Input Marks into Array with Validation (0 to 100 inclusive)
            double[] marks = new double[SUBJECTS.length];
            boolean validMarks = true;

            for (int i = 0; i < SUBJECTS.length; i++) {
                System.out.print("Enter marks for " + SUBJECTS[i] + " (0-100): ");
                if (!scanner.hasNextDouble()) {
                    System.out.println("Error: Marks must be a valid number.\n");
                    scanner.nextLine(); // clear invalid token
                    validMarks = false;
                    break;
                }
                double mark = scanner.nextDouble();
                scanner.nextLine(); // consume trailing newline

                if (mark < 0.0 || mark > 100.0) {
                    System.out.println("Error: Mark must be between 0 and 100 inclusive.\n");
                    validMarks = false;
                    break;
                }
                marks[i] = mark;
            }

            if (!validMarks) {
                continue;
            }

            // Process using separate methods
            double total = calculateTotal(marks);
            double average = calculateAverage(marks);
            boolean passed = isPassed(marks);
            String status = passed ? "PASS" : "FAIL";
            String grade = calculateGrade(average, passed);
            int highestIdx = getHighestSubjectIndex(marks);
            int lowestIdx = getLowestSubjectIndex(marks);

            classTotalAverage += average;
            studentCount++;

            // Print Result Summary
            System.out.println("\n=============================================");
            System.out.println("           STUDENT ACADEMIC RESULT");
            System.out.println("=============================================");
            System.out.printf("Student Name     : %s%n", name);
            System.out.println("---------------------------------------------");
            for (int i = 0; i < SUBJECTS.length; i++) {
                System.out.printf("%-18s: %.2f%n", SUBJECTS[i], marks[i]);
            }
            System.out.println("---------------------------------------------");
            System.out.printf("Total Marks      : %.2f / 500.00%n", total);
            System.out.printf("Average          : %.2f%%%n", average);
            System.out.printf("Result Status    : %s%n", status);
            System.out.printf("Grade            : %s%n", grade);
            System.out.printf("Strongest Subject: %s (%.2f)%n", SUBJECTS[highestIdx], marks[highestIdx]);
            System.out.printf("Weakest Subject  : %s (%.2f)%n", SUBJECTS[lowestIdx], marks[lowestIdx]);
            System.out.println("=============================================\n");

            // Extension: Calculate class average after 10 students
            if (studentCount == 10) {
                double classAverage = classTotalAverage / 10.0;
                System.out.printf(">>> Class Average for 10 Students: %.2f%% <<<%n%n", classAverage);
                classTotalAverage = 0.0;
                studentCount = 0;
            }
        }

        if (studentCount > 0) {
            System.out.printf("%nClass Average for %d Student(s): %.2f%%%n", studentCount, (classTotalAverage / studentCount));
        }
        System.out.println("Exiting result analysis system. Thank you!");
        scanner.close();
    }
}