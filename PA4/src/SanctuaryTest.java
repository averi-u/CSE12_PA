import java.io.ByteArrayInputStream;
import java.io.IOException;
import static org.junit.Assert.*;

import java.util.Collection;
import java.util.Arrays;
import java.util.HashMap;

import org.junit.*;

public class SanctuaryTest {

private Sanctuary sanct1, sanct2, sanct3;

  @Before
  public void setUp() throws Exception {
    sanct1 = new Sanctuary(100, 4);
    sanct2 = new Sanctuary(20, 14);
    sanct3 = new Sanctuary(4, 40);

    // Add additional setup here
  }

  @Test
  public void testInvalidConstructor() {
    try {
      Sanctuary invalid = new Sanctuary(-1, 1);
      fail("Expected IllegalArgumentException");
    } catch (IllegalArgumentException e) {
      // Pass
    }
  }

  @Test
  public void testGetTotalEmpty() {
    assertEquals("Check total num of animals for new sanctuary", 0, sanct1.getTotal());
  }

  // ADD YOUR TESTS HERE

}
