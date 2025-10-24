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

}
