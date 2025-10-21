/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package StudentArray;

import java.util.Scanner;

public class StudentManager {
    // Inner Student class
    static class Student {
        int id;
        String name;
        int age;

        Student(int id, String name, int age) {
            this.id = id;
            this.name = name;
            this.age = age;
        }

        @Override
        public String toString() {
            return "ID: " + id + ", Name: " + name + ", Age: " + age;
        }
    }

    // Array and count
    static Student[] students = new Student[10];
    static int count = 0;

    // Insert a student
    public static void insertStudent(int id, String name, int age) {
        if (count < students.length) {
            students[count++] = new Student(id, name, age);
            System.out.println("✅ Student inserted successfully.");
        } else {
            System.out.println("❌ Array is full! Cannot add more students.");
        }
    }

    // Delete a student
    public static void deleteStudent(int id) {
        boolean found = false;
        for (int i = 0; i < count; i++) {
            if (students[i].id == id) {
                found = true;
                for (int j = i; j < count - 1; j++) {
                    students[j] = students[j + 1];
                }
                students[--count] = null;
                System.out.println("🗑️ Student with ID " + id + " deleted successfully.");
                break;
            }
        }
        if (!found) {
            System.out.println("⚠️ Student not found!");
        }
    }

    // Search for a student
    public static void searchStudent(int id) {
        for (int i = 0; i < count; i++) {
            if (students[i].id == id) {
                System.out.println("🔍 Found: " + students[i]);
                return;
            }
        }
        System.out.println("⚠️ Student not found!");
    }

    // Display all students
    public static void displayAll() {
        System.out.println("\n📘 List of Students:");
        if (count == 0) {
            System.out.println("No students available.");
            return;
        }
        for (int i = 0; i < count; i++) {
            System.out.println(students[i]);
        }
    }

    // Main method
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        // Insert at least 5 default students
        insertStudent(1, "Alice", 20);
        insertStudent(2, "Bob", 21);
        insertStudent(3, "Clara", 19);
        insertStudent(4, "David", 22);
        insertStudent(5, "Ella", 23);

        do {
            System.out.println("\n===== STUDENT MANAGEMENT MENU =====");
            System.out.println("1. Insert Student");
            System.out.println("2. Delete Student");
            System.out.println("3. Search Student");
            System.out.println("4. Display All Students");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();
                    insertStudent(id, name, age);
                    break;

                case 2:
                    System.out.print("Enter ID to delete: ");
                    int deleteId = sc.nextInt();
                    deleteStudent(deleteId);
                    break;

                case 3:
                    System.out.print("Enter ID to search: ");
                    int searchId = sc.nextInt();
                    searchStudent(searchId);
                    break;

                case 4:
                    displayAll();
                    break;

                case 0:
                    System.out.println("👋 Exiting program...");
                    break;

                default:
                    System.out.println("❌ Invalid choice. Try again.");
            }
        } while (choice != 0);

        sc.close();
    }
}
