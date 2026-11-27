
/**
 * Purpose: Stores student information.
 * Author: Your Name
 * Date: 26 November 2026
 */
public class Student {

    private int id;
    private String name;
    private double marks;

    /**
     * Creates a student object.
     * @param id student ID
     * @param name student name
     * @param marks student marks
     */
    public Student(int id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    /**
     * Gets the student ID.
     * @return student ID
     */
    public int getId() {
        return id;
    }

    /**
     * Gets the student name.
     * @return student name
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the student marks.
     * @return student marks
     */
    public double getMarks() {
        return marks;
    }
}
