package com.training.student.service;

import com.training.student.model.Student;
import com.training.student.repository.StudentRepository;
import java.util.List;

public class StudentService {

    private final StudentRepository repository;

    // Constructor Injection
    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    // Register a new student
    public void registerStudent(Student student) {

        validateStudent(student);

        if (repository.findById(student.getId()) != null) {
            throw new IllegalArgumentException(
                "Student ID already exists!"
            );
        }

        for (Student existing : repository.findAll()) {
            if (existing.getEmail().equalsIgnoreCase(student.getEmail())) {
                throw new IllegalArgumentException(
                    "Student email already exists!"
                );
            }
        }

        repository.save(student);
        System.out.println("Student registered successfully!");
    }

    // Display all students
    public void displayStudents() {

        List<Student> students = repository.findAll();

        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        for (Student student : students) {
            System.out.println(student);
        }
    }

    // Search by student ID
    public Student searchStudent(int id) {

        Student student = repository.findById(id);

        if (student == null) {
            System.out.println("Student not found with ID: " + id);
        }

        return student;
    }

    // Update student
    public void updateStudent(Student student) {

        validateStudent(student);

        if (repository.findById(student.getId()) == null) {
            System.out.println("Student not found!");
            return;
        }

        for (Student existing : repository.findAll()) {
            if (existing.getId() != student.getId()
                    && existing.getEmail().equalsIgnoreCase(student.getEmail())) {
                throw new IllegalArgumentException(
                    "Student email already exists!"
                );
            }
        }

        if (repository.update(student)) {
            System.out.println("Student updated successfully!");
        }
    }

    // Delete student
    public void deleteStudent(int id) {

        if (repository.deleteById(id)) {
            System.out.println("Student deleted successfully!");
        } else {
            System.out.println("Student not found!");
        }
    }

    // Validate student information
    private void validateStudent(Student student) {

        if (student == null) {
            throw new IllegalArgumentException("Student cannot be null!");
        }

        if (student.getId() <= 0) {
            throw new IllegalArgumentException(
                "Student ID must be positive!"
            );
        }

        if (student.getFullName() == null
                || student.getFullName().trim().length() < 2) {
            throw new IllegalArgumentException(
                "Student name must contain at least 2 characters!"
            );
        }

        if (student.getEmail() == null
                || !student.getEmail().matches(
                    "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
                )) {
            throw new IllegalArgumentException(
                "Invalid email address!"
            );
        }

        if (student.getCourse() == null
                || student.getCourse().trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Course cannot be empty!"
            );
        }

        if (student.getAge() < 16 || student.getAge() > 100) {
            throw new IllegalArgumentException(
                "Age must be between 16 and 100!"
            );
        }
    }
}