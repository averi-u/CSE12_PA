/**
 * This file simulates a class of Student. 
 * It contains basic getter methods and overrides 
 * some basic methods that a regular class should
 * override. 
 * 
 * Name: Zhizhen Yu
 * Email: zhy008@ucsd.edu
 * References: 
 * https://docs.oracle.com/javase/7/docs/api/java/util/HashSet.html
 */
import java.util.Objects;

/**
 * This class contains the basic properties 
 * of students. It can compare students based on 
 * their instance variables. 
 * 
 * instance variables:
 * firstName - the first name of the student
 * lastName - the first name of the student
 * PID - the PID of the student 
 */
public class Student implements Comparable<Student> {
    /** Constants */
    private static final String ARGUMENT_EXCEPTION 
        = "threw illegal argument exception";

    /** Instance variables */
    private final String firstName;
    private final String lastName;
    private final String PID;


    /**
     * This constructor initialzes the student’s information.
     * It would throws an IllegalArgumentException
     * if any of the arguments are null.
     * 
     * @param firstName to set the first name 
     * @param lastName to set the last name 
     * @param PID to set the PID
     */
    public Student(String firstName, String lastName, String PID) {
        if (firstName == null || lastName ==null || PID == null) 
            throw new IllegalArgumentException(ARGUMENT_EXCEPTION);
        this.firstName = firstName;
        this.lastName = lastName;
        this.PID = PID;
    }

    /**
     * This method returns the last name 
     * of the student.
     * 
     * @return the last name of the student
     */
    public String getLastName() {
        return this.lastName;
    }

    /**
     * This method returns the first name 
     * of the student.
     * 
     * @return the first name of the student
     */
    public String getFirstName() {
        return this.firstName;
    }

    /**
     * This method returns the PID of the student.
     * 
     * @return the PID of the student
     */
    public String getPID() {
        return this.PID;
    }

    /**
     * This method returns true if o is also 
     * a non-null Student and all the instance variables
     * of o equal the instance variable of the object.
     * 
     * @param o the object to compare to 
     * @return true if the all instance variables equals
     */
    @Override
    public boolean equals(Object o) {
        if (o instanceof Student) {
            //typecasting a new student object
            Student copyO = (Student) o;
            //checking if all the instance variables matches
            if (this.getFirstName().equals( copyO.getFirstName() )
                && this.getLastName().equals( copyO.getLastName() ) 
                && this.getPID().equals( copyO.getPID() )  )
                return true;
        }
        return false;
    }

    /**
     * This method rturns the hashcode for the student. 
     * 
     * @return the hashcode for the student
     */
    @Override
    public int hashCode() {
        return Objects.hash(firstName, lastName, PID);
    }

    /**
     * This method compares the two student object 
     * and returns a positive value if the current
     * object comes before the object o lexicographically, 
     * zero if their instance variables are all the same.
     * Other than that, it returns the negative value 
     * if the current object comes after the object
     * lexicographically.
     * 
     * @return the value for comparing
     */
    @Override
    public int compareTo(Student o) {
        if (this.equals(o)) return 0;

        //comparing in the order of last name, first name, and PID
        int intR = this.getLastName().compareTo(o.getLastName());
        if (intR == 0) {
            intR = this.getFirstName().compareTo(o.getFirstName());
            if (intR == 0) 
                intR = this.getPID().compareTo(o.getPID());
        }
        
        return intR;
    }
}

