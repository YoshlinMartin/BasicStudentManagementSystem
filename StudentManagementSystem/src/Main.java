/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Yoshlin Martin
 */

import java.util.ArrayList;
import java.util.Scanner;
import java.util.Collections;
import java.util.Comparator;

public class Main {

    static ArrayList<Student> students = new ArrayList<>();
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {
            showMenu();
            choice = input.nextInt();
            input.nextLine(); // clear buffer

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    viewStudents();
                    break;
                case 3:
                    searchStudent();
                    break;
                case 4:
                    calculateAverage();
                    break;
                case 5:
                    deleteStudent();
                    break;
                case 6:
                    updateStudentMark();
                    break;
                case 7:
                    sortStudentsByMark();
                    break;
                case 8:
                    System.out.println("Exiting program...");
                    break;
                default:
                    System.out.println("Invalid option!");
            }

        } while (choice != 8);
    }

    // Menu method
    public static void showMenu() {
        System.out.println("\n==== STUDENT SYSTEM ====");
        System.out.println("1. Add Student");
        System.out.println("2. View Students");
        System.out.println("3. Search Student");
        System.out.println("4. Average Mark");
        System.out.println("5. Delete Student");
        System.out.println("6. Update Student Mark");
        System.out.println("7. Sort Students by Mark");
        System.out.println("8. Exit");
        System.out.print("Enter choice: ");
    }

    // Add student
    public static void addStudent() {
        System.out.print("Enter name: ");
        String name = input.nextLine();

        System.out.print("Enter age: ");
        int age = input.nextInt();

        System.out.print("Enter mark: ");
        double mark = input.nextDouble();
        input.nextLine(); // clear buffer

        Student s = new Student(name, age, mark);
        students.add(s);

        System.out.println("Student added!");
    }

    // View all students
    public static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }

        for (Student s : students) {
            s.displayStudent();
        }
    }

    // Search student
    public static void searchStudent() {
        System.out.print("Enter name to search: ");
        String searchName = input.nextLine();

        boolean found = false;

        for (Student s : students) {
            if (s.name.equalsIgnoreCase(searchName)) {
                s.displayStudent();
                found = true;
            }
        }

        if (!found) {
            System.out.println("Student not found.");
        }
    }

    // Calculate average
    public static void calculateAverage() {
        if (students.isEmpty()) {
            System.out.println("No students to calculate.");
            return;
        }

        double total = 0;

        for (Student s : students) {
            total += s.mark;
        }

        double average = total / students.size();
        System.out.println("Average mark: " + average);
    }

    // Delete a student
    public static void deleteStudent() {
        System.out.print("Enter name to delete: ");
        String delName = input.nextLine();

        boolean removed = false;

        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).name.equalsIgnoreCase(delName)) {
                students.remove(i);
                removed = true;
                System.out.println("Student removed!");
                break;
            }
        }

        if (!removed) {
            System.out.println("Student not found.");
        }
    }

    // Update student mark
    public static void updateStudentMark() {
        System.out.print("Enter student name to update mark: ");
        String updateName = input.nextLine();

        boolean found = false;

        for (Student s : students) {
            if (s.name.equalsIgnoreCase(updateName)) {
                System.out.print("Enter new mark: ");
                double newMark = input.nextDouble();
                input.nextLine(); // clear buffer
                s.mark = newMark;
                System.out.println("Mark updated!");
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Student not found.");
        }
    }

    // Sort students by mark
    public static void sortStudentsByMark() {
        if (students.isEmpty()) {
            System.out.println("No students to sort.");
            return;
        }

        Collections.sort(students, new Comparator<Student>() {
            @Override
            public int compare(Student s1, Student s2) {
                return Double.compare(s2.mark, s1.mark); // Descending order
            }
        });

        System.out.println("Students sorted by mark (highest to lowest):");
        viewStudents();
    }
}