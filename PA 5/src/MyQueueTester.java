import org.junit.*;
import static org.junit.Assert.*;

public class MyQueueTester {
    private MyQueue<Integer> capZero;
    private MyQueue<Integer> empty;
    private MyQueue<Integer> several;
    private MyQueue<Integer> ququ;
    private final int SIZE = 7;
    private final int SEVERAL = 3;
    private final int DEFAULT_CAP = 15;
    private final int EXPAND_FACTOR = 2;

    @Before
    public void setUp(){
        capZero = new MyQueue<>(0);
        empty = new MyQueue<>(SIZE);
        several = new MyQueue<>(SIZE);
        ququ = new MyQueue<>(SIZE);

        Integer[] severalArr = {0, 1, 2, null, null, null, null};
        several.theQueue.data = severalArr;
        several.theQueue.size = SEVERAL;
        several.theQueue.rear = SEVERAL - 1;

        Integer[] ququArr = {612, 999, 2123, null, null, null, 2346};
        ququ.theQueue.data = ququArr;
        ququ.theQueue.size = 4;
        ququ.theQueue.front = 6;
        ququ.theQueue.rear = 2;

    }

    @Test
    public void testConstructorException(){
        try{
            MyQueue<Integer> illegal = new MyQueue<>(-1);
            fail("Did not catch constructor exception");
        }
        catch(IllegalArgumentException e){
            // Pass
        }
    }

    @Test
    public void testConstructorNormal(){
        MyQueue<Integer> normal = new MyQueue<>(SIZE);
        assertEquals(new Integer[SIZE],  normal.theQueue.data);
        assertEquals(0, normal.theQueue.front);
        assertEquals(0, normal.theQueue.rear);
        assertEquals(0, normal.theQueue.size);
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
    public void testEnqueue() {
        // Enqueue null
        try{
            empty.enqueue(null);
            fail("Null pointer");
        }
        catch(NullPointerException e){
            // Pass
        }
        // Enqueue once
        several.enqueue(9194);
        Integer[] afterEnq = {0, 1, 2, 9194, null, null, null};
        assertEquals("Test enq1 after", afterEnq, several.theQueue.data);
        assertEquals("Test enq1 front", 0, several.theQueue.front);
        assertEquals("Test enq1 rear", 3, several.theQueue.rear);
        assertEquals("Test enq1 size", 4, several.theQueue.size);
        // Enqueue once
        several.enqueue(1251);
        Integer[] afterEnq2 = {0, 1, 2, 9194, 1251, null, null};
        assertEquals("Test enq2 after", afterEnq2, several.theQueue.data);
        assertEquals("Test enq2 front", 0, several.theQueue.front);
        assertEquals("Test enq2 rear", 4, several.theQueue.rear);
        assertEquals("Test enq2 size", 5, several.theQueue.size);
        // Enqueue at middle
        ququ.enqueue(5125);
        Integer[] afterEnq3 = {612, 999, 2123, 5125, null, null, 2346};
        assertEquals("Test enq3 after", afterEnq3, ququ.theQueue.data);
        assertEquals("Test enq3 front", 6, ququ.theQueue.front);
        assertEquals("Test enq3 rear", 3, ququ.theQueue.rear);
        assertEquals("Test enq3 size", 5, ququ.theQueue.size);
    }

    @Test
    public void testDequeue() {
        // Dequeue empty
        assertEquals("Test dequeue empty", null, empty.dequeue());
        // Dequeue existing 1
        int deq1 = several.dequeue();
        Integer[] afterDeq1 = {null, 1, 2, null, null, null, null};
        assertEquals("Test deq1", 0, deq1);
        assertEquals("Test deq1 after", afterDeq1, several.theQueue.data);
        assertEquals("Test deq1 front", 1, several.theQueue.front);
        assertEquals("Test deq1 rear", 2, several.theQueue.rear);
        assertEquals("Test deq1 size", 2, several.theQueue.size);
        // Dequeue existing 2
        int deq2 = ququ.dequeue();
        Integer[] afterDeq2 = {612, 999, 2123, null, null, null, null};
        assertEquals("Test deq2", 2346, deq2);
        assertEquals("Test deq2 after", afterDeq2, ququ.theQueue.data);
        assertEquals("Test deq2 front", 0, ququ.theQueue.front);
        assertEquals("Test deq2 rear", 2, ququ.theQueue.rear);
        assertEquals("Test deq2 size", 3, ququ.theQueue.size);
        // Dequeue existing 3&4
        int deq3 = ququ.dequeue();
        int deq4 = ququ.dequeue();
        Integer[] afterDeq4 = {null, null, 2123, null, null, null, null};
        assertEquals("Test deq3", 612, deq3);
        assertEquals("Test deq4", 999, deq4);
        assertEquals("Test deq4 after", afterDeq4, ququ.theQueue.data);
        assertEquals("Test deq4 front", 2, ququ.theQueue.front);
        assertEquals("Test deq4 rear", 2, ququ.theQueue.rear);
        assertEquals("Test deq4 size", 1, ququ.theQueue.size);
        // Dequeue existing 5
        int deq5 = ququ.dequeue();
        Integer[] afterDeq5 = {null, null, null, null, null, null, null};
        assertEquals("Test deq5", 2123, deq5);
        assertEquals("Test deq5 after", afterDeq5, ququ.theQueue.data);
        assertEquals("Test deq5 front", 2, ququ.theQueue.front);
        assertEquals("Test deq5 rear", 2, ququ.theQueue.rear);
        assertEquals("Test deq5 size", 0, ququ.theQueue.size);
    }

    @Test
    public void testPeek() {
        // Test 1 peek
        int peekout1 = ququ.peek();
        Integer[] ququArr = {612, 999, 2123, null, null, null, 2346};
        assertEquals("Test peek 1", 2346, peekout1);
        assertEquals("Test peek1 after", ququArr, ququ.theQueue.data);
        assertEquals("Test peek1 front", 6, ququ.theQueue.front);
        assertEquals("Test peek1 rear", 2, ququ.theQueue.rear);
        assertEquals("Test peek1 size", 4, ququ.theQueue.size);
        // Test 2 empty
        assertEquals("Test peek 2", null, empty.peek());
    }

    @Test
    public void testHolistic() {
        //
    }
}
