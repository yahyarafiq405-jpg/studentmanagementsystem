
/**
 * Purpose: Manages student records.
 * Author: Your Name
 * Date: 26 November 2026
 */

import java.util.ArrayList;

public class StudentManager {

    private ArrayList<Student> students = new ArrayList<>();

    /**
     * Adds a student to the list.
     * @param student student object
     */
    public void addStudent(Student student) {
        students.add(student);
    }

    /**
     * Displays all student records.
     */
    public void displayStudents() {

        for (Student student : students) {
            System.out.println("ID: " + student.getId());
            System.out.println("Name: " + student.getName());
            System.out.println("Marks: " + student.getMarks());
            System.out.println("----------------");
        }
    }
}
