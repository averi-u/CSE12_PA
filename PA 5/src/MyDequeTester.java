import org.junit.*;
import static org.junit.Assert.*;

public class MyDequeTester{

    private MyDeque<Integer> capZero;
    private MyDeque<Integer> empty;
    private MyDeque<Integer> oneElem;
    private MyDeque<Integer> capOne;
    private MyDeque<Integer> several;
    private MyDeque<Integer> full;
    private MyDeque<Integer> frontBehindRear;
    private final int SIZE = 7;
    private final int SEVERAL = 3;
    private final int DEFAULT_CAP = 15;
    private final int EXPAND_FACTOR = 2;

    @Before
    public void setUp(){
        capZero = new MyDeque<>(0);
        empty = new MyDeque<>(SIZE);
        oneElem = new MyDeque<>(SIZE);
        capOne = new MyDeque<>(1);
        several = new MyDeque<>(SIZE);
        full = new MyDeque<>(SIZE);
        frontBehindRear = new MyDeque<>(SIZE);

        oneElem.data[0] = 0;
        oneElem.size = 1;
        Integer[] severalArr = {0, 1, 2, null, null, null, null};
        several.data = severalArr;
        several.size = SEVERAL;
        several.rear = SEVERAL - 1;

        Integer[] fullArr = {0, 1, 2, 3, 4, 5, 6};
        full.data = fullArr;
        full.size = SIZE;
        full.rear = SIZE - 1;

        Integer[] frontBehindRearArr = {3, 4, null, null, 0, 1, 2};
        frontBehindRear.data = frontBehindRearArr;
        frontBehindRear.front = 4;
        frontBehindRear.rear = 1;
        frontBehindRear.size = 5;
    }

    @Test
    public void testConstructorException(){
        try{
            MyDeque<Integer> illegal = new MyDeque<>(-1);
            fail("Did not catch constructor exception");
        }
        catch(IllegalArgumentException exc){

        }
    }

    @Test
    public void testConstructorNormal(){
        MyDeque<Integer> normal = new MyDeque<>(SIZE);
        assertEquals(new Integer[SIZE],  normal.data);
        assertEquals(0, normal.front);
        assertEquals(0, normal.rear);
        assertEquals(0, normal.size);
    }


    @Test
    public void testAddFirstEmptyMultiple(){
        empty.addFirst(0);
        empty.addFirst(1);
        empty.addFirst(2);
        Integer[] expected = {0, null, null, null, null, 2, 1};
        assertEquals(expected, empty.data);
        assertEquals(5, empty.front);
        assertEquals(0, empty.rear);
        assertEquals(3, empty.size);
    }


    /** When elements are in the middle of the array*/
    @Test
    public void testExpandCapacitySeveralEdge(){
        Integer[] severalEdge = {null, null, 0, 1, 2, null, null};
        several.data = severalEdge;
        several.front = 2;
        several.rear = 4;
        several.expandCapacity();
        Integer[] expanded = {0, 1, 2, null, null, null, null,
                null, null, null, null, null, null, null};
        assertEquals(expanded,  several.data);
        assertEquals(0, several.front);
        assertEquals(SEVERAL - 1, several.rear);
        assertEquals(SEVERAL, several.size);
    }


    @Test
    public void testRemoveLastSeveralEdge(){
        Integer[] severalEdge = {1, null, null, null, null, -1, 0};
        several.data = severalEdge;
        several.front = 5;
        several.rear = 0;
        assertEquals(1, several.removeLast().intValue());
        Integer[] expected = {null, null, null, null, null, -1, 0};
        assertEquals(expected, several.data);
        assertEquals(5, several.front);
        assertEquals(6, several.rear);
        assertEquals(2, several.size);
    }


    //TEST////////////////////////////////////////////////////
    @Test
    public void testSize() {
        assertEquals("Test Size empty", 0, empty.size());
        empty.addFirst(13);
        empty.addFirst(19);
        empty.addLast(200);
        assertEquals("Test Size", 3, empty.size());
        assertEquals("Test front", 6, empty.front);
        assertEquals("Test Last", 1, empty.rear);
    }

    @Test
    public void testExpandCapacity() {
        // Test 1 (Front > rear)
        MyDeque<Integer> TestCapacity1 = new MyDeque<>(4);
        Integer[] ECT1 = {111, null, 4011, 2342};
        TestCapacity1.data = ECT1;
        TestCapacity1.size = 3;
        TestCapacity1.front = 2;
        TestCapacity1.rear = 0;
        TestCapacity1.expandCapacity();
        Integer[] expected1 = {4011, 2342, 111, null, null, null, null, null};
        assertEquals("Test EC1", expected1, TestCapacity1.data);
        assertEquals("Test EC1 size", 3, TestCapacity1.size());
        assertEquals("Test EC1 length", 8, TestCapacity1.data.length);
        assertEquals("Test EC1 front", 0, TestCapacity1.front);
        assertEquals("Test EC1 rear", 2, TestCapacity1.rear);
        // Test 2 (Full capacity)
        MyDeque<Integer> TestCapacity2 = new MyDeque<>(3);
        Integer[] ECT2 = {1263, 124, 666};
        TestCapacity2.data = ECT2;
        TestCapacity2.size = 3;
        TestCapacity2.front = 0;
        TestCapacity2.rear = 2;
        TestCapacity2.expandCapacity();
        Integer[] expected2 = {1263, 124, 666, null, null, null};
        assertEquals("Test EC2", expected2, TestCapacity2.data);
        assertEquals("Test EC2 size", 3, TestCapacity2.size());
        assertEquals("Test EC2 length", 6, TestCapacity2.data.length);
        assertEquals("Test EC2 front", 0, TestCapacity2.front);
        assertEquals("Test EC2 rear", 2, TestCapacity2.rear);
        // Test 3 (One element)
        MyDeque<Integer> TestCapacity3 = new MyDeque<>(5);
        Integer[] ECT3 = {null, null, null, 999, null};
        TestCapacity3.data = ECT3;
        TestCapacity3.size = 1;
        TestCapacity3.front = 3;
        TestCapacity3.rear = 3;
        TestCapacity3.expandCapacity();
        Integer[] expected3 = {999, null, null, null, null, null, null, null, null, null};
        assertEquals("Test EC3", expected3, TestCapacity3.data);
        assertEquals("Test EC3 size", 1, TestCapacity3.size());
        assertEquals("Test EC3 length", 10, TestCapacity3.data.length);
        assertEquals("Test EC3 front", 0, TestCapacity3.front);
        assertEquals("Test EC3 rear", 0, TestCapacity3.rear);
        // Test 4 (Normal)
        MyDeque<Integer> TestCapacity4 = new MyDeque<>(4);
        Integer[] ECT4 = {243523,1234, null, null};
        TestCapacity4.data = ECT4;
        TestCapacity4.size = 2;
        TestCapacity4.front = 0;
        TestCapacity4.rear = 1;
        TestCapacity4.expandCapacity();
        Integer[] expected4 = {243523, 1234, null, null, null, null, null, null};
        assertEquals("Test EC4", expected4, TestCapacity4.data);
        assertEquals("Test EC4 size", 2, TestCapacity4.size());
        assertEquals("Test EC4 length", 8, TestCapacity4.data.length);
        assertEquals("Test EC4 front", 0, TestCapacity4.front);
        assertEquals("Test EC4 rear", 1, TestCapacity4.rear);
        // Test 5 -- 0 capacity
        capZero.expandCapacity();
        assertEquals("Test EC5 size", 0, capZero.size());
        assertEquals("Test EC5 length", 15, capZero.data.length);
        assertEquals("Test EC5 front", 0, capZero.front);
        assertEquals("Test EC5 rear", 0, capZero.rear);
        // Test 6 -- no 0 capacity, size is 0
        MyDeque<Integer> TestCapacity6 = new MyDeque<>(4);
        Integer[] ECT6 = {null,null, null, null};
        TestCapacity6.data = ECT6;
        TestCapacity6.size = 0;
        TestCapacity6.front = 2;
        TestCapacity6.rear = 2;
        TestCapacity6.expandCapacity();
        assertEquals("Test EC6 size", 0, TestCapacity6.size());
        assertEquals("Test EC6 length", 8, TestCapacity6.data.length);
        assertEquals("Test EC6 front", 0, TestCapacity6.front);
        assertEquals("Test EC6 rear", 0, TestCapacity6.rear);
    }

    @Test
    public void testAddFirst() {
        // Test 1 (Null)
        try{
            empty.addFirst(null);
            fail("Null pointer");
        }
        catch(NullPointerException e){
            // Pass
        }
        // Test 2 (At capacity)
        empty.addFirst(35);
        empty.addFirst(2351);
        empty.addFirst(32462);
        empty.addFirst(134);
        empty.addFirst(23462);
        empty.addFirst(887);
        empty.addFirst(923); // At capacity
        Integer[] expectedAtCapa = {35, 923, 887, 23462, 134, 32462, 2351};
        assertEquals("Test data at capacity", expectedAtCapa, empty.data);
        empty.addFirst(66666);
        Integer[] expectedAfter = {923, 887, 23462, 134, 32462, 2351, 35,
                null, null, null, null, null, null, 66666};
        assertEquals("Test data after at capacity", expectedAfter, empty.data);
        assertEquals("Test 2 after size", 8, empty.size());
        assertEquals("Test 2 after length", 14, empty.data.length);
        assertEquals("Test 2 after front", 13, empty.front);
        assertEquals("Test 2 after rear", 6, empty.rear);
    }
    @Test
    public void testAddFirst2() {
        // Test remove + add, the front and rear should not change
        MyDeque<Integer> TestAdd3 = new MyDeque<>(4);
        Integer[] Add3 = {null,null, null, 100};
        TestAdd3.data = Add3;
        TestAdd3.size = 1;
        TestAdd3.front = 3;
        TestAdd3.rear = 3;
        TestAdd3.removeFirst();
        Integer[] expected3 = {null, null, null, null};
        assertEquals("Test 3", expected3, TestAdd3.data);
        assertEquals("Test 3 after size", 0, TestAdd3.size());
        assertEquals("Test 3 after length", 4, TestAdd3.data.length);
        assertEquals("Test 3 after front", 3, TestAdd3.front);
        assertEquals("Test 3 after rear", 3, TestAdd3.rear);
        TestAdd3.addFirst(999);
        Integer[] expected4 = {null, null, null, 999};
        assertEquals("Test 4", expected4, TestAdd3.data);
        assertEquals("Test 4 after size", 1, TestAdd3.size());
        assertEquals("Test 4 after length", 4, TestAdd3.data.length);
        assertEquals("Test 4 after front", 3, TestAdd3.front);
        assertEquals("Test 4 after rear", 3, TestAdd3.rear);
        // Add when capacity is zero
        capZero.addFirst(51325);
        Integer[] expected5 = {51325, null, null, null, null, null, null, null, null,
                null, null, null,null, null, null};
        assertEquals("Test 5", expected5, capZero.data);
        assertEquals("Test 5 after size", 1, capZero.size());
        assertEquals("Test 5 after length", 15, capZero.data.length);
        assertEquals("Test 5 after front", 0, capZero.front);
        assertEquals("Test 5 after rear", 0, capZero.rear);
    }

    @Test
    public void testAddLast() {
        // Test 1 (Null)
        try{
            empty.addLast(null);
            fail("Null pointer");
        }
        catch(NullPointerException e){
            // Pass
        }
        // Test 2 at capacity
        empty.addLast(625);
        empty.addLast(743);
        empty.addLast(345);
        empty.addLast(723);
        empty.addLast(832);
        empty.addLast(903);
        empty.addLast(211); // At capacity
        Integer[] expectedAtCapa = {625, 743, 345, 723, 832, 903, 211};
        assertEquals("Test data at capacity", expectedAtCapa, empty.data);
        empty.addLast(22222);
        Integer[] expectedAfter = {625, 743, 345, 723, 832, 903, 211, 22222,
                null, null, null, null, null, null};
        assertEquals("Test data after at capacity", expectedAfter, empty.data);
        assertEquals("Test 2 after size", 8, empty.size());
        assertEquals("Test 2 after length", 14, empty.data.length);
        assertEquals("Test 2 after front", 0, empty.front);
        assertEquals("Test 2 after rear", 7, empty.rear);
    }

    @Test
    public void testAddLast2() {
        // Test 3 multiple times
        empty.addLast(392);
        empty.addLast(251);
        empty.addLast(1241);
        Integer[] expected3 = {392, 251, 1241, null, null, null, null};
        assertEquals("Test add last3", expected3, empty.data);
        assertEquals("Test add last3 front", 0, empty.front);
        assertEquals("Test add last3 rear", 2, empty.rear);
        assertEquals("Test add last3 size", 3, empty.size);
    }

    @Test
    public void testAddLast3() {
        // Test 4 no element
        empty.addLast(777);
        Integer[] expected4 = {777, null, null, null, null, null, null};
        assertEquals("Test add last4", expected4, empty.data);
        assertEquals("Test add last4 front", 0, empty.front);
        assertEquals("Test add last4 rear", 0, empty.rear);
        assertEquals("Test add last4 size", 1, empty.size);
        // Test 5 rear at end
        MyDeque<Integer> TestLast5 = new MyDeque<>(4);
        Integer[] AddLast = {null, 151, 6272, 234};
        TestLast5.data = AddLast;
        TestLast5.size = 3;
        TestLast5.front = 1;
        TestLast5.rear = 3;
        TestLast5.addLast(998);
        Integer[] expectedAfter = {998, 151, 6272, 234};
        assertEquals("Test add last more", expectedAfter, TestLast5.data);
        assertEquals("Test add last more front", 1, TestLast5.front);
        assertEquals("Test add last more rear", 0, TestLast5.rear);
        assertEquals("Test add last more size", 4, TestLast5.size);
    }

    @Test
    public void testAddLast4() {
        MyDeque<Integer> TestAdd6 = new MyDeque<>(4);
        Integer[] Add6 = {null,null, null, 100};
        TestAdd6.data = Add6;
        TestAdd6.size = 1;
        TestAdd6.front = 3;
        TestAdd6.rear = 3;
        TestAdd6.removeFirst();
        Integer[] expected6 = {null, null, null, null};
        assertEquals("Test 3", expected6, TestAdd6.data);
        assertEquals("Test 3 after size", 0, TestAdd6.size());
        assertEquals("Test 3 after length", 4, TestAdd6.data.length);
        assertEquals("Test 3 after front", 3, TestAdd6.front);
        assertEquals("Test 3 after rear", 3, TestAdd6.rear);
        TestAdd6.addLast(999);
        Integer[] expected7 = {null, null, null, 999};
        assertEquals("Test 4", expected7, TestAdd6.data);
        assertEquals("Test 4 after size", 1, TestAdd6.size());
        assertEquals("Test 4 after length", 4, TestAdd6.data.length);
        assertEquals("Test 4 after front", 3, TestAdd6.front);
        assertEquals("Test 4 after rear", 3, TestAdd6.rear);
    }

    @Test
    public void testRemoveFirst() {
        // Remove no element
        assertEquals("Test remove First no element", null, empty.removeFirst());
        // Remove front at various location
        MyDeque<Integer> TestRemove1 = new MyDeque<>(4);
        Integer[] Remove2 = {25211, 623, 711, 852};
        TestRemove1.data = Remove2;
        TestRemove1.size = 4;
        TestRemove1.front = 0;
        TestRemove1.rear = 3;
        int remove2 = TestRemove1.removeFirst();
        Integer[] Remove2After = {null, 623, 711, 852};
        assertEquals("Test remove frist 1", Remove2After, TestRemove1.data);
        assertEquals("Test remove frist 1 front", 1, TestRemove1.front);
        assertEquals("Test remove frist 1 rear", 3, TestRemove1.rear);
        assertEquals("Test remove frist 1 size", 3, TestRemove1.size);
        assertEquals("Test removed front", 25211, remove2);
        // Remove continue
        int remove3 = TestRemove1.removeFirst();
        Integer[] Remove3After = {null, null, 711, 852};
        assertEquals("Test remove frist 2", Remove3After, TestRemove1.data);
        assertEquals("Test remove frist 2 front", 2, TestRemove1.front);
        assertEquals("Test remove frist 2 rear", 3, TestRemove1.rear);
        assertEquals("Test remove frist 2 size", 2, TestRemove1.size);
        assertEquals("Test removed front2", 623, remove3);
        // Remove front at the end
        MyDeque<Integer> TestRemove2 = new MyDeque<>(4);
        Integer[] Remove4 = {1401, 61, null, 129};
        TestRemove2.data = Remove4;
        TestRemove2.size = 3;
        TestRemove2.front = 3;
        TestRemove2.rear = 1;
        int remove4 = TestRemove2.removeFirst();
        Integer[] Remove4After = {1401, 61, null, null};
        assertEquals("Test remove frist 3", Remove4After, TestRemove2.data);
        assertEquals("Test remove frist 3 front", 0, TestRemove2.front);
        assertEquals("Test remove frist 3 rear", 1, TestRemove2.rear);
        assertEquals("Test remove frist 3 size", 2, TestRemove2.size);
        assertEquals("Test removed front3", 129, remove4);
        // Remove only one element
        MyDeque<Integer> TestRemove3 = new MyDeque<>(3);
        Integer[] Remove5 = {null, 2333, null};
        TestRemove3.data = Remove5;
        TestRemove3.size = 1;
        TestRemove3.front = 1;
        TestRemove3.rear = 1;
        int remove5 = TestRemove3.removeFirst();
        Integer[] Remove5After = {null, null, null};
        assertEquals("Test remove frist 3", Remove5After, TestRemove3.data);
        assertEquals("Test remove frist 3 front", 1, TestRemove3.front);
        assertEquals("Test remove frist 3 rear", 1, TestRemove3.rear);
        assertEquals("Test remove frist 3 size", 0, TestRemove3.size);
        assertEquals("Test removed front3", 2333, remove5);
    }

    @Test
    public void testRemoveLast() {
        // Remove no element
        assertEquals("Test remove First no element", null, empty.removeLast());
        // Remove front at various location
        MyDeque<Integer> TestRemove1 = new MyDeque<>(4);
        Integer[] Remove2 = {25211, 623, 711, 852};
        TestRemove1.data = Remove2;
        TestRemove1.size = 4;
        TestRemove1.front = 0;
        TestRemove1.rear = 3;
        int remove2 = TestRemove1.removeLast();
        Integer[] Remove2After = {25211, 623, 711, null};
        assertEquals("Test remove last 1", Remove2After, TestRemove1.data);
        assertEquals("Test remove last 1 front", 0, TestRemove1.front);
        assertEquals("Test remove last 1 rear", 2, TestRemove1.rear);
        assertEquals("Test remove last 1 size", 3, TestRemove1.size);
        assertEquals("Test removed last 1", 852, remove2);
        // Remove continue
        int remove3 = TestRemove1.removeLast();
        Integer[] Remove3After = {25211, 623, null, null};
        assertEquals("Test remove last 2", Remove3After, TestRemove1.data);
        assertEquals("Test remove last 2 front", 0, TestRemove1.front);
        assertEquals("Test remove last 2 rear", 1, TestRemove1.rear);
        assertEquals("Test remove last 2 size", 2, TestRemove1.size);
        assertEquals("Test removed last2", 711, remove3);
        // Remove last at the 0
        MyDeque<Integer> TestRemove2 = new MyDeque<>(4);
        Integer[] Remove4 = {1401, null, null, 129};
        TestRemove2.data = Remove4;
        TestRemove2.size = 2;
        TestRemove2.front = 3;
        TestRemove2.rear = 0;
        int remove4 = TestRemove2.removeLast();
        Integer[] Remove4After = {null, null, null, 129};
        assertEquals("Test remove last 3", Remove4After, TestRemove2.data);
        assertEquals("Test remove last 3 front", 3, TestRemove2.front);
        assertEquals("Test remove last 3 rear", 3, TestRemove2.rear);
        assertEquals("Test remove last 3 size", 1, TestRemove2.size);
        assertEquals("Test removed last3", 1401, remove4);
        // Remove only one element
        MyDeque<Integer> TestRemove3 = new MyDeque<>(3);
        Integer[] Remove5 = {null, 2333, null};
        TestRemove3.data = Remove5;
        TestRemove3.size = 1;
        TestRemove3.front = 1;
        TestRemove3.rear = 1;
        int remove5 = TestRemove3.removeLast();
        Integer[] Remove5After = {null, null, null};
        assertEquals("Test remove last 3", Remove5After, TestRemove3.data);
        assertEquals("Test remove last 3 front", 1, TestRemove3.front);
        assertEquals("Test remove last 3 rear", 1, TestRemove3.rear);
        assertEquals("Test remove last 3 size", 0, TestRemove3.size);
        assertEquals("Test removed last3", 2333, remove5);
    }

    @Test
    public void testPeakFrist() {
        // Peek at the beginning
        MyDeque<Integer> TestPeekF1 = new MyDeque<>(4);
        Integer[] PeeekF1 = {612, 214, null, null};
        TestPeekF1.data = PeeekF1;
        TestPeekF1.size = 2;
        TestPeekF1.front = 0;
        TestPeekF1.rear = 1;
        int peek1 = TestPeekF1.peekFirst();
        assertEquals("Test peek 1 value", 612, peek1);
        assertEquals("Test peek 1", PeeekF1, TestPeekF1.data);
        assertEquals("Test peek 1 front", 0, TestPeekF1.front);
        assertEquals("Test peek 1 rear", 1, TestPeekF1.rear);
        assertEquals("Test peek 1 size", 2, TestPeekF1.size);
        // Peek at the end
        MyDeque<Integer> TestPeekF2 = new MyDeque<>(4);
        Integer[] PeeekF2 = {612, 214, null, 196};
        TestPeekF2.data = PeeekF2;
        TestPeekF2.size = 3;
        TestPeekF2.front = 3;
        TestPeekF2.rear = 1;
        int peek2 = TestPeekF2.peekFirst();
        assertEquals("Test peek 2 value", 196, peek2);
        assertEquals("Test peek 2", PeeekF2, TestPeekF2.data);
        assertEquals("Test peek 2 front", 3, TestPeekF2.front);
        assertEquals("Test peek 2 rear", 1, TestPeekF2.rear);
        assertEquals("Test peek 2 size", 3, TestPeekF2.size);
    }

    @Test
    public void testPeakLast() {
        // Peek at the beginning
        MyDeque<Integer> TestPeekL1 = new MyDeque<>(4);
        Integer[] PeeekL1 = {612, 214, null, null};
        TestPeekL1.data = PeeekL1;
        TestPeekL1.size = 2;
        TestPeekL1.front = 0;
        TestPeekL1.rear = 1;
        int peek1 = TestPeekL1.peekLast();
        assertEquals("Test peek 1 value", 214, peek1);
        assertEquals("Test peek 1", PeeekL1, TestPeekL1.data);
        assertEquals("Test peek 1 front", 0, TestPeekL1.front);
        assertEquals("Test peek 1 rear", 1, TestPeekL1.rear);
        assertEquals("Test peek 1 size", 2, TestPeekL1.size);
        // Peek at the end
        MyDeque<Integer> TestPeekL2 = new MyDeque<>(4);
        Integer[] PeeekL2 = {612, 214, null, 196};
        TestPeekL2.data = PeeekL2;
        TestPeekL2.size = 3;
        TestPeekL2.front = 3;
        TestPeekL2.rear = 1;
        int peek2 = TestPeekL2.peekLast();
        assertEquals("Test peek 2 value", 214, peek2);
        assertEquals("Test peek 2", PeeekL2, TestPeekL2.data);
        assertEquals("Test peek 2 front", 3, TestPeekL2.front);
        assertEquals("Test peek 2 rear", 1, TestPeekL2.rear);
        assertEquals("Test peek 2 size", 3, TestPeekL2.size);
    }
}