
package myPackage;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentDAO dao = new StudentDAO();
        FeeReportDAO feeDao = new FeeReportDAO();

        int choice;

        do {

            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");

            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");

            System.out.println("6. Student Wise Fee Report");
            System.out.println("7. Payment Mode Report");
            System.out.println("8. Search Fee Report By Student ID");

            System.out.println("9. Exit");

            System.out.print("Enter Choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();

                    System.out.print("Enter Phone: ");
                    String phone = sc.nextLine();

                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();

                    System.out.print("Enter Course ID: ");
                    int courseId = sc.nextInt();

                    Student s = new Student(0, name, email, phone, age, courseId);

                    dao.addStudent(s);

                    break;

                case 2:

                    dao.getAllStudents();

                    break;

                case 3:

                    System.out.print("Enter Student ID: ");
                    int searchId = sc.nextInt();

                    dao.findById(searchId);

                    break;

                case 4:

                    System.out.print("Enter Student ID: ");
                    int updateId = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter New Name: ");
                    String newName = sc.nextLine();

                    System.out.print("Enter New Email: ");
                    String newEmail = sc.nextLine();

                    System.out.print("Enter New Phone: ");
                    String newPhone = sc.nextLine();

                    System.out.print("Enter New Age: ");
                    int newAge = sc.nextInt();

                    System.out.print("Enter New Course ID: ");
                    int newCourseId = sc.nextInt();

                    dao.updateStudent(updateId, newName, newEmail,
                            newPhone, newAge, newCourseId);

                    break;

                case 5:

                    System.out.print("Enter Student ID: ");
                    int deleteId = sc.nextInt();

                    dao.deleteStudent(deleteId);

                    break;

                case 6:

                    feeDao.getStudentFeeReport();

                    break;

                case 7:

                    feeDao.getPaymentModeReport();

                    break;

                case 8:

                    System.out.print("Enter Student ID: ");
                    int feeStudentId = sc.nextInt();

                    feeDao.searchStudentFeeReport(feeStudentId);

                    break;

                case 9:

                    System.out.println("Thank You!");

                    break;

                default:

                    System.out.println("Invalid Choice!");

            }

        } while (choice != 9);

        sc.close();

    }

}
