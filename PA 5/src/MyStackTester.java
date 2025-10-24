import org.junit.*;
import static org.junit.Assert.*;

public class MyStackTester {
    private MyStack<Integer> capZero;
    private MyStack<Integer> empty;
    private MyStack<Integer> several;
    private MyStack<Integer> ququ;
    private final int SIZE = 7;
    private final int SEVERAL = 3;
    private final int DEFAULT_CAP = 15;
    private final int EXPAND_FACTOR = 2;

    @Before
    public void setUp(){
        capZero = new MyStack<>(0);
        empty = new MyStack<>(SIZE);
        several = new MyStack<>(SIZE);
        ququ = new MyStack<>(SIZE);

        Integer[] severalArr = {0, 1, 2, null, null, null, null};
        several.theStack.data = severalArr;
        several.theStack.size = SEVERAL;
        several.theStack.rear = SEVERAL - 1;

        Integer[] ququArr = {612, 999, 2123, null, null, null, 2346};
        ququ.theStack.data = ququArr;
        ququ.theStack.size = 4;
        ququ.theStack.front = 6;
        ququ.theStack.rear = 2;

    }

    @Test
    public void testConstructorException(){
        try{
            MyStack<Integer> illegal = new MyStack<>(-1);
            fail("Did not catch constructor exception");
        }
        catch(IllegalArgumentException exc){
            // Pass
        }
    }

    @Test
    public void testConstructorNormal(){
        MyStack<Integer> normal = new MyStack<>(SIZE);
        assertEquals(new Integer[SIZE],  normal.theStack.data);
        assertEquals(0, normal.theStack.front);
        assertEquals(0, normal.theStack.rear);
        assertEquals(0, normal.theStack.size);
    }
    
    @Test
    public void testEmpty() {
        // Test non empty
        boolean result1 = several.empty();
        assertEquals("Test non empty", false, result1);
        // Test empty
        boolean result2 = empty.empty();
        assertEquals("Test non empty", true, result2);
    }

    @Test
    public void testPush() {
        // Test 1 (Null)
        try{
            several.push(null);
            fail("Null pointer");
        }
        catch(NullPointerException e){
            // Pass
        }
        // Test 2
        several.push(99999);
        Integer[] AfterPush = {0, 1, 2, null, null, null, 99999};
        assertEquals("Test Push", AfterPush, several.theStack.data);
        assertEquals("Test Push front", 6, several.theStack.front);
        assertEquals("Test Push rear", 2, several.theStack.rear);
        assertEquals("Test Push size", 4, several.theStack.size);
    }

    @Test
    public void testPop() {
        // Test 1 empty
        assertEquals("Test pop empty", null, empty.pop());
        // Test 2 have exsiting element
        empty.push(9351);
        empty.push(1662);
        empty.push(3267);
        Integer[] AfterPush1 = {9351, null, null, null, null, 3267, 1662};
        assertEquals("Test pop1 before", AfterPush1, empty.theStack.data);
        int popout1 = empty.pop();
        Integer[] AfterPush2 = {9351, null, null, null, null, null, 1662};
        assertEquals("Test pop1", 3267, popout1);
        assertEquals("Test pop1 after", AfterPush2, empty.theStack.data);
        assertEquals("Test pop1 front", 6, empty.theStack.front);
        assertEquals("Test pop1 rear", 0, empty.theStack.rear);
        assertEquals("Test pop1 size", 2, empty.theStack.size);
        // Test 3
        int popout2 = ququ.pop();
        Integer[] AfterPush3 = {612, 999, 2123, null, null, null, null};
        assertEquals("Test pop1", 2346, popout2);
        assertEquals("Test pop1 after", AfterPush3, ququ.theStack.data);
        assertEquals("Test pop1 front", 0, ququ.theStack.front);
        assertEquals("Test pop1 rear", 2, ququ.theStack.rear);
        assertEquals("Test pop1 size", 3, ququ.theStack.size);
        int popout3 = ququ.pop();
        Integer[] AfterPush4 = {null, 999, 2123, null, null, null, null};
        assertEquals("Test pop1", 612, popout3);
        assertEquals("Test pop1 after", AfterPush4, ququ.theStack.data);
        assertEquals("Test pop1 front", 1, ququ.theStack.front);
        assertEquals("Test pop1 rear", 2, ququ.theStack.rear);
        assertEquals("Test pop1 size", 2, ququ.theStack.size);
    }

    @Test
    public void testPeek() {
        // Test 1 peek
        int peekout1 = ququ.peek();
        Integer[] ququArr = {612, 999, 2123, null, null, null, 2346};
        assertEquals("Test peek 1", 2346, peekout1);
        assertEquals("Test peek1 after", ququArr, ququ.theStack.data);
        assertEquals("Test peek1 front", 6, ququ.theStack.front);
        assertEquals("Test peek1 rear", 2, ququ.theStack.rear);
        assertEquals("Test peek1 size", 4, ququ.theStack.size);
        // Test 2 empty
        assertEquals("Test peek 2", null, empty.peek());
    }

    @Test
    public void testHolistic() {
        //
    }
}

