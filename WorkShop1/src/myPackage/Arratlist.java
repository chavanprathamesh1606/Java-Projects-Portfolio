package myPackage;

import java.util.*;

class RegisterStudent {
	int id;
	String name, email, course;

	RegisterStudent(int id, String name, String email, String course) {
		this.id = id;
		this.name = name;
		this.email = email;
		this.course = course;
	}

	@Override
	public String toString() {
		return id + " | " + name + " | " + email + " | " + course;
	}
}

public class Arratlist {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		ArrayList<RegisterStudent> studentList = new ArrayList<>();
		HashSet<String> emailSet = new HashSet<>();
		HashMap<Integer, RegisterStudent> studentMap = new HashMap<>();
		HashMap<String, Integer> courseCount = new HashMap<>();

		while (true) {
			System.out.println("\n--- Course Enrolment Registry ---");
			System.out.println("1. Add Student");
			System.out.println("2. List All Students");
			System.out.println("3. Search by ID");
			System.out.println("4. Show Total Count");
			System.out.println("5. Show Course-wise Count");
			System.out.println("6. Exit");
			System.out.print("Enter choice: ");

			int choice = sc.nextInt();
			sc.nextLine();

			switch (choice) {
				case 1:
					System.out.print("Enter ID: ");
					int id = sc.nextInt();
					sc.nextLine();

					if (studentMap.containsKey(id)) {
						System.out.println("ID already exists! Cannot add student.");
						break;
					}

					System.out.print("Enter Name: ");
					String name = sc.nextLine().trim();

					System.out.print("Enter Email: ");
					String email = sc.nextLine().trim().toLowerCase();

					if (emailSet.contains(email)) {
						System.out.println("Email already exists! Cannot add student.");
						break;
					}

					System.out.print("Enter Course: ");
					String course = sc.nextLine().trim();

					RegisterStudent rs = new RegisterStudent(id, name, email, course);

					studentList.add(rs);
					emailSet.add(email);
					studentMap.put(id, rs);
					courseCount.put(course, courseCount.getOrDefault(course, 0) + 1);

					System.out.println("Student added successfully!");
					break;

				case 2:
					if (studentList.isEmpty()) {
						System.out.println("No students found.");
					} else {
						for (RegisterStudent s : studentList) {
							System.out.println(s);
						}
					}
					break;

				case 3:
					System.out.print("Enter ID to search: ");
					int searchId = sc.nextInt();
					sc.nextLine();

					RegisterStudent found = studentMap.get(searchId);
					if (found != null) {
						System.out.println("Found: " + found);
					} else {
						System.out.println("Student not found with ID: " + searchId);
					}
					break;

				case 4:
					System.out.println("Total Students: " + studentList.size());
					break;

				case 5:
					if (courseCount.isEmpty()) {
						System.out.println("No course data available.");
					} else {
						for (Map.Entry<String, Integer> entry : courseCount.entrySet()) {
							System.out.println(entry.getKey() + " -> " + entry.getValue());
						}
					}
					break;

				case 6:
					System.out.println("Exiting...");
					sc.close();
					return;

				default:
					System.out.println("Invalid choice!");
			}
		}
	}
}