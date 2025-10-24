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
import java.io.ByteArrayInputStream;
import java.io.IOException;
import static org.junit.Assert.*;
import java.util.Collection;
import java.util.Arrays;
import java.util.HashSet;

import org.junit.*;

public class CourseTest {

private Course course1;
private Student student1, student2;

  @Before
  public void setUp() throws Exception {
    // Add additional setup here
    course1 = new Course("CSE", "12", "Data Structures", 200);
  }

  @Test
  public void testInvalidConstructor() {
    try {
      Course invalidCourse = new Course(null, null, null, 0);
      fail("Expected IllegalArgumentException");
    } catch (IllegalArgumentException e) {
      // Pass
    }
  }

  @Test
  public void testCourseToString() {
    assertEquals("Check string description of a course", "CSE 12 [200]\nData Structures", course1.toString());
  }

  // ADD YOUR TESTS HERE
  @Test
  public void test1() {
    Course dsc = new Course("DSC", "140A", "sb course", 140);
    Student tutu1 = new Student("tutu1", "hu1", "A1");
    Student tutu2 = new Student("tutu2", "hu2", "A2");
    Student tutu3 = new Student("tutu3", "hu3", "A3");
    Student tutu4 = new Student("tutu4", "hu4", "A4");
    Student tutu5 = new Student("tutu5", "hu5", "A5");
    Student tutu6 = new Student("tutu6", "hu6", "A6");
    Student tutu7 = new Student("tutu7", "hu7", "A7");
    dsc.enroll(tutu1);
    dsc.enroll(tutu2);
    HashSet<Student> dsc1 = dsc.enrolled;
    HashSet<Student> dsc2 = dsc.getStudents();
    System.out.println(dsc1.equals(dsc2));
  }

}
