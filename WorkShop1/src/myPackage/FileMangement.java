
package myPackage;

import java.io.*;
import java.util.*;

class Student {
    int id;
    String name;
    String email;
    String course;

    Student(int id, String name, String email, String course) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.course = course;
    }
}

public class FileMangement {

    static Scanner sc = new Scanner(System.in);
    static String fileName = "students.txt";

    static void addRecord() {
        try {
            System.out.print("Enter Student ID: ");
            int id = Integer.parseInt(sc.nextLine());

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Email: ");
            String email = sc.nextLine();

            System.out.print("Enter Course: ");
            String course = sc.nextLine();

            if (id <= 0 || name.isBlank() || email.isBlank()
                    || course.isBlank() || name.contains(",")
                    || email.contains(",") || course.contains(",")) {
                System.out.println("Invalid Input!");
                return;
            }

            ArrayList<Student> list = readRecords();

            for (Student s : list) {
                if (s.id == id) {
                    System.out.println("Student ID already exists!");
                    return;
                }
            }

            FileWriter fw = new FileWriter(fileName, true);

            fw.write(id + "," + name + "," + email + "," + course + "\n");

            fw.close();

            System.out.println("Record Added Successfully!");

        } catch (NumberFormatException e) {
            System.out.println("Please enter valid numeric ID.");
        } catch (IOException e) {
            System.out.println("File Error: " + e.getMessage());
        }
    }

    static ArrayList<Student> readRecords() {

        ArrayList<Student> list = new ArrayList<>();

        File file = new File(fileName);

        if (!file.exists()) {
            return list;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",", -1);

                if (data.length == 4) {
                    try {
                        int id = Integer.parseInt(data[0]);

                        list.add(new Student(id, data[1],
                                data[2], data[3]));

                    } catch (NumberFormatException e) {
                        System.out.println("Invalid record skipped.");
                    }
                }
            }

        } catch (IOException e) {
            System.out.println("File Error: " + e.getMessage());
        }

        return list;
    }

    static void viewRecords() {

        ArrayList<Student> list = readRecords();

        if (list.isEmpty()) {
            System.out.println("No Student Records Found!");
            return;
        }

        System.out.println("\n----- Student Records -----");

        for (Student s : list) {

            System.out.println("ID: " + s.id);
            System.out.println("Name: " + s.name);
            System.out.println("Email: " + s.email);
            System.out.println("Course: " + s.course);

            System.out.println("--------------------------");
        }
    }

    static void searchById() {

        try {
            System.out.print("Enter Student ID: ");
            int id = Integer.parseInt(sc.nextLine());

            ArrayList<Student> list = readRecords();

            for (Student s : list) {

                if (s.id == id) {

                    System.out.println("Student Found!");
                    System.out.println("ID: " + s.id);
                    System.out.println("Name: " + s.name);
                    System.out.println("Email: " + s.email);
                    System.out.println("Course: " + s.course);

                    return;
                }
            }

            System.out.println("Student Record Not Found!");

        } catch (NumberFormatException e) {
            System.out.println("Enter Valid Numeric ID.");
        }
    }

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== Student Record File Manager =====");
            System.out.println("1. Add Record");
            System.out.println("2. View All Records");
            System.out.println("3. Search By ID");
            System.out.println("4. Exit");

            System.out.print("Enter Your Choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1:
                        addRecord();
                        break;

                    case 2:
                        viewRecords();
                        break;

                    case 3:
                        searchById();
                        break;

                    case 4:
                        System.out.println("Program Ended.");
                        break;

                    default:
                        System.out.println("Invalid Choice!");
                }

            } catch (NumberFormatException e) {
                System.out.println("Please Enter Numeric Choice.");
                choice = 0;
            }

        } while (choice != 4);

        sc.close();
    }
}
