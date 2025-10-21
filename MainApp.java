/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package StudentArray;

public class MainApp {
    public static void main(String[] args) {
        StudentArray studentArray = new StudentArray(10);

        // Initial students (at least 5)
        studentArray.insert(new Student(1, "Alice", 20));
        studentArray.insert(new Student(2, "Bob", 21));
        studentArray.insert(new Student(3, "Clara", 19));
        studentArray.insert(new Student(4, "David", 22));
        studentArray.insert(new Student(5, "Ella", 23));

        studentArray.displayAll();

        // Search example
        int searchId = 3;
        Student found = studentArray.search(searchId);
        if (found != null)
            System.out.println("\nSearch Result: " + found);
        else
            System.out.println("\nStudent with ID " + searchId + " not found.");

        // Delete example
        studentArray.delete(2);

        // Display after deletion
        studentArray.displayAll();

        // Insert new one after deletion
        studentArray.insert(new Student(6, "Frank", 24));
        studentArray.displayAll();
    }
}
