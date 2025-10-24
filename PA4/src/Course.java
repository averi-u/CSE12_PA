/**
 * This file simulates a course. It can perform 
 * basic methods like enrolling a student. 
 * 
 * Name: Zhizhen Yu
 * Email: zhy008@ucsd.edu
 * References: 
 * https://docs.oracle.com/javase/7/docs/api/java/util/HashSet.html
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;

/**
 * This class simulates a course and contains the
 * basic properties of a course should have. 
 * It contains basic basic methods like enrolling a 
 * student. 
 * 
 * Instance variables: 
 * capacity - the maximum number of students 
 * department - the department for which
 * the course falls under 
 * number - the course number
 * description - the description of the course
 */
public class Course {
    /** Constants */
    private static final String ARGUMENT_EXCEPTION 
        = "threw illegal argument exception";
    private static final String SPACE = " ";
    private static final String FIRST_BRACKET = " [";
    private static final String SECOND_BRACKET = "]\n";

    /** Instance variables */
    HashSet<Student> enrolled;
    private final int capacity;
    private final String department;
    private final String number;
    private final String description;

    /**
     * This constructor initializes the course’s
     * information with an initial enrollment of 0 students.
     * 
     * @param department string to set the department
     * @param number string to set the number
     * @param description string to set the description
     * @param capacity value to set the capacity
     */
    public Course(String department, String number, 
            String description, int capacity) {
        if (department == null || number == null || description == null
                || capacity <= 0)
            throw new IllegalArgumentException(ARGUMENT_EXCEPTION);

        this.number = number;
        this.department = department;
        this.description = description;
        this.capacity = capacity;
        this.enrolled = new HashSet<>(capacity);
    }

    /**
     * This method adds the student to the course if
     * there is more room. It returns true if it successfully 
     * adds the student. 
     * 
     * @param student the student to add the student
     * @return true if successfully added, false otherwise
     */
    public boolean enroll(Student student) {
        //check if the course is full
        if (!this.isFull()) {
            return this.enrolled.add(student);
        }
        return false;
    }

    /**
     * This method removes the student from the course.
     * It returns true if successfully unenrolls the
     * student, false otherwise. 
     * 
     * @param student the student to unenroll
     * @return true if successfully unenroll, false otherwise
     */
    public boolean unenroll(Student student) {
        //check if the course contains the student 
        if(this.enrolled.contains(student)) {
            return this.enrolled.remove(student);
        } 
        return false;
    }

    /**
     * This method removes all the students from 
     * the course.
     */
    public void cancel() {
        this.enrolled.clear();
    }

    /**
     * This method returns true if 
     * the course is at its capacity, false otherwise. 
     * 
     * @return true if the hashset is at capacity. 
     */
    public boolean isFull() {
        return this.enrolled.size() == this.capacity;
    }

    /**
     * This method returns the 
     * current number of enrolled students.
     * 
     * @return the current number of students
     */
    public int getEnrolledCount() {
        return this.enrolled.size();
    }

    /**
     * This method returns the number of students 
     * that can still enroll in the course.
     * 
     * @return the number of available seats
     */
    public int getAvailableSeats() {
        return this.capacity - this.enrolled.size();
    }

    /**
     * This method returns a shallow copy 
     * of all the students enrolled in this course.
     * 
     * @return a shallow copy of all the students
     */
    public HashSet<Student> getStudents() {
        HashSet<Student> copy = this.enrolled;
        return copy;
    }

    /**
     * This method turns the collection of enrolled 
     * students into an arrayList collection.
     * 
     * @return the arraylist of the students
     */
    public ArrayList<Student> getRoster() {
        ArrayList<Student> arrListStu = new ArrayList<>();
        for(Student e: this.enrolled) {
            //copying the elements
            arrListStu.add(e);
        }
        Collections.sort(arrListStu);
        return arrListStu;
    }

    /**
     * This method returns a string 
     * representation for a Course object. 
     * 
     * @return the string of the course combined 
     * instance variable
     */
    public String toString() { 
        return this.department + SPACE + this.number
                + FIRST_BRACKET + "" + this.capacity 
                + SECOND_BRACKET + this.description;
    }
}



