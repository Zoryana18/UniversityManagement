package university;

import university.entities.Student;
import university.enums.StudentStatus;
import university.services.StudentService;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StudentService studentService = new StudentService();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("=== UNIVERSITY MANAGEMENT SYSTEM ===");

        while (running) {
            System.out.println("\n--- Menu ---");
            System.out.println("1. Show all students");
            System.out.println("2. Add new student");
            System.out.println("3. Delete student by ID");
            System.out.println("0. Exit");
            System.out.print("Choose: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // Очищення буфера

            switch (choice) {
                case 1:
                    System.out.println("\n--- List of Students ---");
                    if (studentService.getAllStudents().isEmpty()) {
                        System.out.println("No students found.");
                    } else {
                        studentService.getAllStudents().forEach(System.out::println);
                    }
                    break;

                case 2:
                    System.out.print("Enter ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter Name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter Tuition Fee: ");
                    double fee = scanner.nextDouble();
                    scanner.nextLine();

                    Student newStudent = new Student(id, name, StudentStatus.ACTIVE, fee);
                    studentService.addStudent(newStudent);
                    break;

                case 3:
                    System.out.print("Enter Student ID to delete: ");
                    int deleteId = scanner.nextInt();
                    scanner.nextLine();

                    if (studentService.deleteStudent(deleteId)) {
                        System.out.println("Student deleted successfully.");
                    } else {
                        System.out.println("Student not found.");
                    }
                    break;

                case 0:
                    System.out.println("Program finished.");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
        scanner.close();
    }
}