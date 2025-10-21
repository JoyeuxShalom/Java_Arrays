/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package StudentArray;

public class StudentArray {
    private final Student[] students;
    private int size;

    public StudentArray(int capacity) {
        students = new Student[capacity];
        size = 0;
    }

    // Insert student
    public void insert(Student student) {
        if (size < students.length) {
            students[size] = student;
            size++;
            System.out.println("Inserted: " + student);
        } else {
            System.out.println("Array is full! Cannot insert more students.");
        }
    }

    // Delete student by ID
    public void delete(int id) {
        for (int i = 0; i < size; i++) {
            if (students[i].getId() == id) {
                System.out.println("Deleted: " + students[i]);
                // Shift elements to fill the gap
                for (int j = i; j < size - 1; j++) {
                    students[j] = students[j + 1];
                }
                students[size - 1] = null;
                size--;
                return;
            }
        }
        System.out.println("Student with ID " + id + " not found.");
    }

    // Search student by ID
    public Student search(int id) {
        for (int i = 0; i < size; i++) {
            if (students[i].getId() == id) {
                return students[i];
            }
        }
        return null;
    }

    // Display all students
    public void displayAll() {
        System.out.println("\nCurrent Students List:");
        for (int i = 0; i < size; i++) {
            System.out.println(students[i]);
        }
    }
}
