package myPackage;

import java.util.Scanner;

public class StudentDesk {

    static Scanner sc = new Scanner(System.in);

    // Display menu
    static void menu() {
        System.out.println("\n===== STUDENT DESK =====");
        System.out.println("1. Add Student");
        System.out.println("2. List Students");
        System.out.println("3. Search Student");
        System.out.println("4. Count Students");
        System.out.println("5. Exit");
        System.out.println("6. Update Course");
        System.out.println("7. Delete Student");
        System.out.print("Enter your choice: ");
    }

    // Search student position
    static int searchIndex(String names[], int count, String name) {

        for (int i = 0; i < count; i++) {
            if (names[i].equalsIgnoreCase(name)) {
                return i;
            }
        }

        return -1;
    }

    // Add student
    static int add(String names[], String courses[], int count) {

        if (count == 20) {
            System.out.println("Student list is full!");
            return count;
        }

        System.out.print("Enter student name: ");
        String name = sc.nextLine();

        if (name.trim().isEmpty()) {
            System.out.println("Name cannot be blank!");
            return count;
        }

        if (searchIndex(names, count, name) != -1) {
            System.out.println("Duplicate name not allowed!");
            return count;
        }

        System.out.print("Enter course name: ");
        String course = sc.nextLine();

        if (course.trim().isEmpty()) {
            System.out.println("Course cannot be blank!");
            return count;
        }

        names[count] = name;
        courses[count] = course;

        count++;

        System.out.println("Student added successfully!");

        return count;
    }

    // Display students
    static void list(String names[], String courses[], int count) {

        if (count == 0) {
            System.out.println("Student list is empty!");
            return;
        }

        System.out.println("\n----- STUDENT LIST -----");

        for (int i = 0; i < count; i++) {

            System.out.println("Serial No: " + (i + 1));
            System.out.println("Name: " + names[i]);
            System.out.println("Course: " + courses[i]);
            System.out.println("-----------------------");
        }
    }

    // Search student
    static void search(String names[], String courses[], int count) {

        System.out.print("Enter name to search: ");
        String name = sc.nextLine();

        int index = searchIndex(names, count, name);

        if (index == -1) {
            System.out.println("Student not found!");
        } else {
            System.out.println("Student Name: " + names[index]);
            System.out.println("Course: " + courses[index]);
        }
    }

    // Update course
    static void update(String names[], String courses[], int count) {

        System.out.print("Enter student name: ");
        String name = sc.nextLine();

        int index = searchIndex(names, count, name);

        if (index == -1) {
            System.out.println("Student not found!");
        } else {
            System.out.print("Enter new course: ");
            String course = sc.nextLine();

            if (course.trim().isEmpty()) {
                System.out.println("Course cannot be blank!");
            } else {
                courses[index] = course;
                System.out.println("Course updated successfully!");
            }
        }
    }

    // Delete student
    static int delete(String names[], String courses[], int count) {

        System.out.print("Enter student name to delete: ");
        String name = sc.nextLine();

        int index = searchIndex(names, count, name);

        if (index == -1) {
            System.out.println("Student not found!");
        } else {

            for (int i = index; i < count - 1; i++) {
                names[i] = names[i + 1];
                courses[i] = courses[i + 1];
            }

            count--;

            System.out.println("Student deleted successfully!");
        }

        return count;
    }

    // Main method
    public static void main(String[] args) {

        String names[] = new String[20];
        String courses[] = new String[20];

        int count = 0;
        int choice;

        while (true) {

            menu();

            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid number!");
                continue;
            }

            if (choice == 1) {
                count = add(names, courses, count);
            }
            else if (choice == 2) {
                list(names, courses, count);
            }
            else if (choice == 3) {
                search(names, courses, count);
            }
            else if (choice == 4) {
                System.out.println("Total Students: " + count);
            }
            else if (choice == 5) {
                System.out.println("Program Ended!");
                break;
            }
            else if (choice == 6) {
                update(names, courses, count);
            }
            else if (choice == 7) {
                count = delete(names, courses, count);
            }
            else {
                System.out.println("Invalid choice!");
            }
        }

        sc.close();
    }
}