
/**
 * Purpose: Runs the Student Management System.
 * Author: Your Name
 * Date: 26 November 2026
 */

public class Main {

    /**
     * Main method starts the program.
     * @param args command line arguments
     */
    public static void main(String[] args) {

        StudentManager manager = new StudentManager();

        Student s1 = new Student(1, "Ali", 85);
        Student s2 = new Student(2, "Ahmed", 90);
        Student s3 = new Student(3, "Yahya", 88);

        manager.addStudent(s1);
        manager.addStudent(s2);
        manager.addStudent(s3);

        manager.displayStudents();
    }
}
