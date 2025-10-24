import java.util.Objects;

public class Student implements Comparable<Student> {
    private final String firstName;
    private final String lastName;
    private final String PID;

    public Student(String firstName, String lastName, String PID) {

    }

    public String getLastName() {
        return "";
    }

    public String getFirstName() {
        return "";
    }

    public String getPID() {
        return "";
    }

    @Override
    public boolean equals(Object o) {
        return false;
    }

    @Override
    public int hashCode() {
        return 0;
    }

    @Override
    public int compareTo(Student o) {
        return 0;
    }
}
