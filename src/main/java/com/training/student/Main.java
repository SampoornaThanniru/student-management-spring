package com.training.student;

import java.util.Scanner;

import com.training.student.config.AppConfig;
import com.training.student.model.Student;
import com.training.student.service.StudentService;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {

    public static void main(String[] args) {

        try (
            AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);
            Scanner sc = new Scanner(System.in)
        ) {

            StudentService service = context.getBean(StudentService.class);

            while (true) {

                System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
                System.out.println("1. Add Student");
                System.out.println("2. View Students");
                System.out.println("3. Search Student");
                System.out.println("4. Update Student");
                System.out.println("5. Delete Student");
                System.out.println("6. Exit");

                int choice = readInt(sc, "Enter your choice: ");

                try {
                    switch (choice) {

                        case 1:
                            System.out.println("\n--- Add Student ---");

                            Student newStudent = readStudent(sc);
                            service.registerStudent(newStudent);
                            break;

                        case 2:
                            System.out.println("\n--- All Students ---");
                            service.displayStudents();
                            break;

                        case 3:
                            System.out.println("\n--- Search Student ---");

                            int searchId = readInt(sc, "Enter Student ID: ");

                            Student found = service.searchStudent(searchId);

                            if (found != null) {
                                System.out.println(found);
                            }
                            break;

                        case 4:
                            System.out.println("\n--- Update Student ---");

                            int updateId = readInt(sc, "Enter Student ID to update: ");

                            Student existing = service.searchStudent(updateId);

                            if (existing != null) {

                                System.out.println("Enter updated details:");

                                System.out.print("Full Name: ");
                                String name = sc.nextLine();

                                System.out.print("Email: ");
                                String email = sc.nextLine();

                                System.out.print("Course: ");
                                String course = sc.nextLine();

                                int age = readInt(sc, "Age: ");

                                Student updated = new Student(
                                    updateId, name, email, course, age
                                );

                                service.updateStudent(updated);
                            }
                            break;

                        case 5:
                            System.out.println("\n--- Delete Student ---");

                            int deleteId = readInt(sc, "Enter Student ID to delete: ");

                            System.out.print("Confirm delete (yes/no): ");
                            String confirm = sc.nextLine();

                            if (confirm.equalsIgnoreCase("yes")) {
                                service.deleteStudent(deleteId);
                            } else {
                                System.out.println("Deletion cancelled.");
                            }
                            break;

                        case 6:
                            System.out.println("Thank you! Program closed.");
                            return;

                        default:
                            System.out.println("Invalid choice! Enter 1 to 6.");
                    }

                } catch (IllegalArgumentException e) {
                    System.out.println("Error: " + e.getMessage());
                }
            }
        }
    }

    private static Student readStudent(Scanner sc) {

        int id = readInt(sc, "Enter Student ID: ");

        System.out.print("Enter Full Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.print("Enter Course: ");
        String course = sc.nextLine();

        int age = readInt(sc, "Enter Age: ");

        return new Student(id, name, email, course, age);
    }

    private static int readInt(Scanner sc, String message) {

        while (true) {

            System.out.print(message);
            String input = sc.nextLine();

            try {
                return Integer.parseInt(input.trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid number! Please enter a valid integer.");
            }
        }
    }
}