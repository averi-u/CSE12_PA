/**
 * This file
 *
 * NAME: Zhizhen Yu
 * ID: A16498056
 * EMAIL: zhy008@ucsd.edu
 * REFERENCES:
 */
import org.junit.*;
import static org.junit.Assert.*;
import java.util.*;

public class MyPriorityQueueTester {
    private MyPriorityQueue<Integer> integerPriorityQueue;
    private MyPriorityQueue<Integer> sanityIntegerPriorityQueue;
    private MyPriorityQueue<Character> characterPriorityQueue;

    Collection myCollection;
    ArrayList<Integer> listIntsRegularHeap;

    @Before
    public void setUp() {
        integerPriorityQueue = new MyPriorityQueue<>();
        sanityIntegerPriorityQueue = new MyPriorityQueue<>();
        characterPriorityQueue = new MyPriorityQueue<>();
    }

    @Test
    public void testConstructor() {
        // No-arg constructor
        integerPriorityQueue = new MyPriorityQueue<>();
        assertEquals("Constructor1", 0, integerPriorityQueue.heap.list.size());
        // Invalid constructor
        Integer[] arrIntsRegular = {5, 8, null, 9, 11};
        listIntsRegularHeap = new ArrayList<>(Arrays.asList(arrIntsRegular));
        try {
            sanityIntegerPriorityQueue = new MyPriorityQueue<>(listIntsRegularHeap);
            fail("Expected NullPointerException");
        } catch (NullPointerException e) {
            // pass
        }
    }

    @Test
    public void testConstructor2() {
        // Valid constructor
        Integer[] arrIntsRegular = {1,2,3,4,5};
        listIntsRegularHeap = new ArrayList<>(Arrays.asList(arrIntsRegular));
        integerPriorityQueue = new MyPriorityQueue<>(listIntsRegularHeap);
        assertEquals("Constructor3 size", 5, integerPriorityQueue.heap.list.size());
    }

    @Test
    public void testConstructor3() {
        myCollection = null;
        try {
            sanityIntegerPriorityQueue = new MyPriorityQueue<>(myCollection);
            fail("Expected NullPointerException");
        } catch (NullPointerException e) {
            // pass
        }
    }

    @Test
    public void testPush() {
        // Invalid
        Integer[] arrIntsRegular = {1,2,3,4,5};
        listIntsRegularHeap = new ArrayList<>(Arrays.asList(arrIntsRegular));
        integerPriorityQueue = new MyPriorityQueue<>(listIntsRegularHeap);
        try {
            integerPriorityQueue.push(null);
            fail("Expected NullPointerException");
        } catch (NullPointerException e) {
            // pass
        }
    }

    @Test
    public void testPush2() {
        // Push 1
        List<Integer> List1 = Arrays.asList(new Integer[]{2,4,5,6,7,8});
        integerPriorityQueue.heap.list = new ArrayList<>(List1);
        integerPriorityQueue.push(9);;
        Integer[] expected1 = {2,4,5,6,7,8,9};
        assertEquals("Push 1", Arrays.asList(expected1), integerPriorityQueue.heap.list);
        assertEquals("Push 1 size", 7, integerPriorityQueue.heap.size());
        // Push to root
        integerPriorityQueue.push(1);
        Integer[] expected2 = {1,2,5,4,7,8,9,6};
        assertEquals("Push 2", Arrays.asList(expected2), integerPriorityQueue.heap.list);
        assertEquals("Push 2 size", 8, integerPriorityQueue.heap.size());
    }

    @Test
    public void testPeek() {
        // Peek empty
        assertEquals("Peek 1", null, integerPriorityQueue.peek());
        // Peek nonempty
        List<Integer> List1 = Arrays.asList(new Integer[]{2,4,5,6,7,8});
        integerPriorityQueue.heap.list = new ArrayList<>(List1);
        Integer peek1 = integerPriorityQueue.peek();
        assertEquals("Peek 1 value", Integer.valueOf(2), peek1);
        assertEquals("Peek 1", List1, integerPriorityQueue.heap.list);
        assertEquals("Peek 1 size", 6, integerPriorityQueue.heap.size());
    }

    @Test
    public void testPop() {
        // Pop empty
        assertEquals("Pop 1", null, integerPriorityQueue.pop());
        // Pop nonempty
        List<Integer> List1 = Arrays.asList(new Integer[]{1,2,3,4,5,6});
        integerPriorityQueue.heap.list = new ArrayList<>(List1);
        Integer pop1 = integerPriorityQueue.pop();
        Integer[] expected1 = {2,4,3,6,5};
        assertEquals("Pop 1 value", Integer.valueOf(1), pop1);
        assertEquals("Pop 1", Arrays.asList(expected1), integerPriorityQueue.heap.list);
        assertEquals("Pop 1 size", 5, integerPriorityQueue.heap.size());
        Integer pop2 = integerPriorityQueue.pop();
        Integer[] expected2 = {3,4,5,6};
        assertEquals("Pop 2 value", Integer.valueOf(2), pop2);
        assertEquals("Pop 2", Arrays.asList(expected2), integerPriorityQueue.heap.list);
        assertEquals("Pop 2 size", 4, integerPriorityQueue.heap.size());
    }

    @Test
    public void testGetLength() {
        List<Integer> List1 = Arrays.asList(new Integer[]{1,2,3,4,5,6});
        integerPriorityQueue.heap.list = new ArrayList<>(List1);
        int size1 = integerPriorityQueue.getLength();
        assertEquals("Get length 1", 6, size1);
        integerPriorityQueue.pop();
        int size2 = integerPriorityQueue.getLength();
        assertEquals("Get length 2", 5, size2);
    }

    @Test
    public void testClear() {
        List<Integer> List1 = Arrays.asList(new Integer[]{1,2,3,4,5,6});
        integerPriorityQueue.heap.list = new ArrayList<>(List1);
        assertEquals("clear before", 6, integerPriorityQueue.heap.list.size());
        integerPriorityQueue.clear();
        assertNotNull(integerPriorityQueue.heap.list);
        assertEquals("clear after", 0, integerPriorityQueue.heap.list.size());
    }
}
