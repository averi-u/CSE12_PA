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

/**
 * Your beautiful class header here!
 * (Note, this file won't be graded for style).
 */
public class MyMinHeapTester
{
    private MyMinHeap<Integer> integerHeap;
    private MyMinHeap<Integer> sanityIntegerHeap;
    private MyMinHeap<Character> characterHeap;
    private MyMinHeap<Double> doubleHeap;

    ArrayList<Integer> listIntsRegularHeap;
    ArrayList<Integer> listIntsSmallHeap;
    ArrayList<Integer> listIntsDuplicatesHeap;

    Collection myCollection;

    private static final Integer[] arrIntsRegular = {5, 8, 10, 9, 11};
    private static final Integer[] arrIntsSmall = {3, 4, 5};
    private static final Integer[] arrIntsDup = {5, 8, 9, 8, 10, 11, 11};

    /**
     * This method runs before every method tagged with @Test.
     * Feel free to add your own MyMinHeap variables and their
     * initializations here.
     */
    @Before
    public void setUp() {
        integerHeap = new MyMinHeap<>();
        sanityIntegerHeap = new MyMinHeap<>();
        characterHeap = new MyMinHeap<>();
        doubleHeap = new MyMinHeap<>();
        listIntsRegularHeap = new ArrayList<>(Arrays.asList(arrIntsRegular));
        listIntsSmallHeap = new ArrayList<>(Arrays.asList(arrIntsSmall));
        listIntsDuplicatesHeap = new ArrayList<>(Arrays.asList(arrIntsDup));
    }

    /**
     * Runs the sanity test for swap() given in the write-up.
     */
    @Test
    public void testSwapSanity() {
        List<Integer> startingList = Arrays.asList(new Integer[]{3,1,2});
        sanityIntegerHeap.list = new ArrayList<>(startingList);
        sanityIntegerHeap.swap(0,1);
        Integer[] expected = {1,3,2};
        assertEquals(Arrays.asList(expected), sanityIntegerHeap.list);
    }

    /**
     * Runs the sanity test for getParentIdx() given in the write-up.
     */
    @Test
    public void testGetParentIdxSanity() {
        assertEquals(0, characterHeap.getParentIdx(1));
        assertEquals(new ArrayList<>(), characterHeap.list);
    }

    @Test
    public void testRemove3() {
        // Remove empty
        assertEquals("Remove 1", null, sanityIntegerHeap.remove());
        // Remove the last element
        List<Integer> List1 = Arrays.asList(new Integer[]{1, 2, 3});
        List<Integer> List2 = Arrays.asList(new Integer[]{1, 2});
        integerHeap.list = new ArrayList<>(List1);
        Integer removed3 = integerHeap.deleteIndex(2);
        assertEquals(removed3, new Integer(3));
    }

    /**
     * Runs the sanity test for getLeftChildIdx() given in the write-up.
     */
    @Test
    public void testGetLeftChildIdxSanity() {
        assertEquals(1, characterHeap.getLeftChildIdx(0));
        assertEquals(new ArrayList<>(), characterHeap.list);
    }

    /**
     * Runs the sanity test for getRightChildIdx() given in the write-up.
     */
    @Test
    public void testGetRightChildIdxSanity() {
        assertEquals(2, characterHeap.getRightChildIdx(0));
        assertEquals(new ArrayList<>(), characterHeap.list);
    }

    /**
     * Runs the sanity test for getMinChildIdx() given in the write-up.
     */
    @Test
    public void testGetMinChildIdxSanity() {
        List<Integer> startingList = Arrays.asList(new Integer[]{5,3,4});
        sanityIntegerHeap.list = new ArrayList<>(startingList);
        assertEquals(1, sanityIntegerHeap.getMinChildIdx(0));
        assertEquals(new ArrayList<>(startingList), sanityIntegerHeap.list);
    }

    /**
     * Runs the sanity test for percolateUp() given in the write-up.
     */
    @Test
    public void testPercolateUpSanity() {
        List<Integer> startingList = Arrays.asList(new Integer[]{1,4,4,2,2});
        sanityIntegerHeap.list = new ArrayList<>(startingList);
        sanityIntegerHeap.percolateUp(3);
        Integer[] expected = {1,2,4,4,2};
        assertEquals(Arrays.asList(expected), sanityIntegerHeap.list);
    }

    /**
     * Runs the sanity test for percolateDown() given in the write-up.
     */
    @Test
    public void testPercolateDownSanity() {
        List<Integer> startingList = Arrays.asList(new Integer[]{8,4,3,5,2});
        sanityIntegerHeap.list = new ArrayList<>(startingList);
        sanityIntegerHeap.percolateDown(0);
        Integer[] expected = {3,4,8,5,2};
        assertEquals(Arrays.asList(expected), sanityIntegerHeap.list);
    }

    /**
     * Runs a simple test for insert().
     */
    @Test
    public void testInsertSmall() {
        integerHeap.list = listIntsSmallHeap;
        integerHeap.insert(1);
        Integer[] expected = {1, 3, 5, 4};
        assertEquals(Arrays.asList(expected), integerHeap.list);
    }

    /**
     * Runs another simple test for insert().
     */
    @Test
    public void testInsertRegular() {
        integerHeap.list = listIntsRegularHeap;
        integerHeap.insert(1);
        Integer[] expected = {1, 8, 5, 9, 11, 10};
        assertEquals(Arrays.asList(expected), integerHeap.list);
    }

    /**
     * Runs a simple test for getMin().
     */
    @Test
    public void testGetMinSmall() {
        integerHeap.list = listIntsSmallHeap;
        assertEquals(Integer.valueOf(3), integerHeap.getMin());
    }

    /**
     * Runs another simple test for getMin().
     */
    @Test
    public void testGetMinRegular() {
        integerHeap.list = listIntsRegularHeap;
        assertEquals(Integer.valueOf(5), integerHeap.getMin());
    }

    /**
     * Runs a simple test for remove().
     */
    @Test
    public void testRemoveSmall() {
        integerHeap.list = listIntsSmallHeap;
        assertEquals(Integer.valueOf(3), integerHeap.remove());
        Integer[] expected = {4, 5};
        assertEquals(Arrays.asList(expected), integerHeap.list);
    }

    /**
     * Runs another simple test for remove().
     */
    @Test
    public void testRemoveRegular() {
        integerHeap.list = listIntsRegularHeap;
        assertEquals(Integer.valueOf(5), integerHeap.remove());
        Integer[] expected = {8, 9, 10, 11};
        assertEquals(Arrays.asList(expected), integerHeap.list);
    }

    /**
     * Runs a simple test for size().
     */
    @Test
    public void testSizeSmall() {
        integerHeap.list = listIntsSmallHeap;
        assertEquals(3, integerHeap.size());
    }

    /**
     * Runs another simple test for size().
     */
    @Test
    public void testSizeRegular() {
        integerHeap.list = listIntsRegularHeap;
        assertEquals(5, integerHeap.size());
    }

    /**
     * Runs a simple test for clear().
     */
    @Test
    public void testClear() {
        integerHeap.list = listIntsSmallHeap;
        integerHeap.clear();
        assertNotNull(integerHeap.list);
        assertEquals(0, integerHeap.size());
    }

    //////TEST/////////////////////////////////////////////
    @Test
    public void testSwap() {
        List<Integer> List1 = Arrays.asList(new Integer[]{1,4,6});
        integerHeap.list = new ArrayList<>(List1);
        integerHeap.swap(1,2);
        Integer[] expected1 = {1,6,4};
        assertEquals("Swap 1", Arrays.asList(expected1), integerHeap.list);
        integerHeap.swap(0,2);
        Integer[] expected2 = {4,6,1};
        assertEquals("Swap 1", Arrays.asList(expected2), integerHeap.list);
    }

    @Test
    public void testGetParentIdx() {
        List<Integer> List1 = Arrays.asList(new Integer[]{4,2,1,5,71,5,11,2});
        integerHeap.list = new ArrayList<>(List1);
        int P1 = integerHeap.getParentIdx(2);
        assertEquals("getParentIndex 1 List", List1, integerHeap.list);
        assertEquals("getParentIndex 1", 0, P1);
        int P2 = integerHeap.getParentIdx(5);
        assertEquals("getParentIndex 2", 2, P2);
        int P3 = integerHeap.getParentIdx(6);
        assertEquals("getParentIndex 3", 2, P3);
        int P4 = integerHeap.getParentIdx(7);
        assertEquals("getParentIndex 4", 3, P4);
        assertEquals("getParentIndex 4 List", List1, integerHeap.list);
    }

    @Test
    public void testGetChildIdx() {
        List<Integer> List1 = Arrays.asList(new Integer[]{4,1,2,5,71,5,11,12});
        integerHeap.list = new ArrayList<>(List1);
        // Test get left child
        int CL1 = integerHeap.getLeftChildIdx(2);
        assertEquals("get left child Index 1 List", List1, integerHeap.list);
        assertEquals("get left child Index 1", 5, CL1);
        int CL2 = integerHeap.getLeftChildIdx(0);
        assertEquals("get left child Index 2", 1, CL2);
        // Test get right child
        int CR1 = integerHeap.getRightChildIdx(0);
        assertEquals("get right child Index 1", 2, CR1);
        int CR2 = integerHeap.getRightChildIdx(2);
        assertEquals("get right child Index 2", 6, CR2);
        assertEquals("get Right child Index 2 List", List1, integerHeap.list);
        // Test get min child 1
        int MI1 = integerHeap.getMinChildIdx(2);
        assertEquals("get min child Index 1", 5, MI1);
        int MI2 = integerHeap.getMinChildIdx(0);
        assertEquals("get min child Index 2", 1, MI2);
        assertEquals("get min child Index 2 List", List1, integerHeap.list);
        // Test get min child 2
        int MI3 = integerHeap.getMinChildIdx(3);
        assertEquals("get min child Index 3", 7, MI3);
        // Test get min child3
        List<Integer> List2 = Arrays.asList(new Integer[]{4,1,1,5,71,5,11,12});
        integerHeap.list = new ArrayList<>(List2);
        int MI4 = integerHeap.getMinChildIdx(0);
        assertEquals("get min child Index 4", 1, MI4);
        assertEquals("get min child Index 4 List", List2, integerHeap.list);
    }

    @Test
    public void testPercolateUp() {
        // PercolateUp once
        List<Integer> List1 = Arrays.asList(new Integer[]{2,3,6,7,1,4,9,11});
        integerHeap.list = new ArrayList<>(List1);
        integerHeap.percolateUp(5);
        Integer[] expected1 = {2,3,4,7,1,6,9,11};
        assertEquals("PercolateUp1", Arrays.asList(expected1), integerHeap.list);
        // PercolateUp multi
        List<Integer> List2 = Arrays.asList(new Integer[]{2,3,6,7,14,4,9,1});
        integerHeap.list = new ArrayList<>(List2);
        integerHeap.percolateUp(7);
        Integer[] expected2 = {1,2,6,3,14,4,9,7};
        assertEquals("PercolateUp multi", Arrays.asList(expected2), integerHeap.list);
        // PercolateUp min heap
        List<Integer> List3 = Arrays.asList(new Integer[]{2,3,4,5,6,7,8,9,10,1});
        integerHeap.list = new ArrayList<>(List3);
        integerHeap.percolateUp(9);
        Integer[] expected3 = {1,2,4,5,3,7,8,9,10,6};
        assertEquals("PercolateUp min", Arrays.asList(expected3), integerHeap.list);
        // PercolateUp not move
        List<Integer> List4 = Arrays.asList(new Integer[]{1,2,3,4,5,6,7});
        integerHeap.list = new ArrayList<>(List4);
        integerHeap.percolateUp(2);
        Integer[] expected4 = {1,2,3,4,5,6,7};
        assertEquals("PercolateUp no", Arrays.asList(expected4), integerHeap.list);
    }

    @Test
    public void testPercolateDown() {
        // PercolateDown multi
        List<Integer> List1 = Arrays.asList(new Integer[]{82,2,5,2,7,1,78,3});
        integerHeap.list = new ArrayList<>(List1);
        integerHeap.percolateDown(0);
        Integer[] expected1 = {2,2,5,3,7,1,78,82};
        assertEquals("PercolateDown multi", Arrays.asList(expected1), integerHeap.list);
        // PercolateDown once
        List<Integer> List2 = Arrays.asList(new Integer[]{2,5,5,50,8,9,11,12});
        integerHeap.list = new ArrayList<>(List2);
        integerHeap.percolateDown(3);
        Integer[] expected2 = {2,5,5,12,8,9,11,50};
        assertEquals("PercolateDown one", Arrays.asList(expected2), integerHeap.list);
        // PercolateDown with right
        List<Integer> List3 = Arrays.asList(new Integer[]{20,6,5,7,8,7,6});
        integerHeap.list = new ArrayList<>(List3);
        integerHeap.percolateDown(0);
        Integer[] expected3 = {5,6,6,7,8,7,20};
        assertEquals("PercolateDown right", Arrays.asList(expected3), integerHeap.list);
        // PercolateDown with same and left
        List<Integer> List4 = Arrays.asList(new Integer[]{8,4,4,5,5,6,7,9,6,7,9});
        integerHeap.list = new ArrayList<>(List4);
        integerHeap.percolateDown(0);
        Integer[] expected4 = {4,5,4,6,5,6,7,9,8,7,9};
        assertEquals("PercolateDown same", Arrays.asList(expected4), integerHeap.list);
        // PercolateDown not move
        List<Integer> List5 = Arrays.asList(new Integer[]{1,2,3,4,5,6,7});
        integerHeap.list = new ArrayList<>(List5);
        integerHeap.percolateDown(1);
        Integer[] expected5 = {1,2,3,4,5,6,7};
        assertEquals("PercolateUp no", Arrays.asList(expected5), integerHeap.list);
    }

    @Test
    public void testDeleteIdx() {
        // Delete Index at root 1
        List<Integer> List1 = Arrays.asList(new Integer[]{1,2,3,4,5,6});
        integerHeap.list = new ArrayList<>(List1);
        assertEquals("Delete size 1 before", 6, integerHeap.size());
        Integer delete1 = integerHeap.deleteIndex(0);
        Integer[] expected1 = {2,4,3,6,5};
        assertEquals("Delete index 1", Arrays.asList(expected1), integerHeap.list);
        assertEquals("Delete index element 1", Integer.valueOf(1), delete1);
        assertEquals("Delete size 1", 5, integerHeap.size());
        // Delete Index at middle
        List<Integer> List2 = Arrays.asList(new Integer[]{2,5,6,6,7,7,9});
        integerHeap.list = new ArrayList<>(List2);
        assertEquals("Delete size 2 before", 7, integerHeap.size());
        Integer delete2 = integerHeap.deleteIndex(1);
        Integer[] expected2 = {2,6,6,9,7,7};
        assertEquals("Delete index 2", Arrays.asList(expected2), integerHeap.list);
        assertEquals("Delete index element 2", Integer.valueOf(5), delete2);
        assertEquals("Delete size 2", 6, integerHeap.size());
        // Delete need percolate up
        List<Integer> List3 = Arrays.asList(new Integer[]{3,8,5,9,10,7,6});
        integerHeap.list = new ArrayList<>(List3);
        assertEquals("Delete size 3 before", 7, integerHeap.size());
        Integer delete3 = integerHeap.deleteIndex(4);
        Integer[] expected3 = {3,6,5,9,8,7};
        assertEquals("Delete index 3", Arrays.asList(expected3), integerHeap.list);
        assertEquals("Delete index element 3", Integer.valueOf(10), delete3);
        assertEquals("Delete size 3", 6, integerHeap.size());
        // Delete with same value
        List<Integer> List4 = Arrays.asList(new Integer[]{3,8,5,9,10,7,8});
        integerHeap.list = new ArrayList<>(List4);
        assertEquals("Delete size 4 before", 7, integerHeap.size());
        Integer delete4 = integerHeap.deleteIndex(1);
        Integer[] expected4 = {3,8,5,9,10,7};
        assertEquals("Delete index 4", Arrays.asList(expected4), integerHeap.list);
        assertEquals("Delete index element 4", Integer.valueOf(8), delete4);
        assertEquals("Delete size 4", 6, integerHeap.size());
    }

    @Test
    public void testConstructor2() {
        // Normal constructor
        integerHeap = new MyMinHeap<>();
        assertEquals("Constructor1", 0, integerHeap.list.size());
        // Invalid constructor
        Integer[] arrIntsRegular = {5, 8, null, 9, 11};
        listIntsRegularHeap = new ArrayList<>(Arrays.asList(arrIntsRegular));
        try {
            sanityIntegerHeap = new MyMinHeap<>(listIntsRegularHeap);
            fail("Expected NullPointerException");
        } catch (NullPointerException e) {
            // pass
        }
    }

    @Test
    public void testConstructor3() {
        // Valid constructor
        Integer[] arrIntsRegular = {1,2,3,4,5};
        listIntsRegularHeap = new ArrayList<>(Arrays.asList(arrIntsRegular));
        sanityIntegerHeap = new MyMinHeap<>(listIntsRegularHeap);
        assertEquals("Constructor3 size", 5, sanityIntegerHeap.list.size());
    }

    @Test
    public void testConstructor4() {
        listIntsRegularHeap = null;
        try {
            sanityIntegerHeap = new MyMinHeap<>(listIntsRegularHeap);
            fail("Expected NullPointerException");
        } catch (NullPointerException e) {
            // pass
        }
    }

    @Test
    public void testConstructor5() {
        myCollection = null;
        try {
            sanityIntegerHeap = new MyMinHeap<>(myCollection);
            fail("Expected NullPointerException");
        } catch (NullPointerException e) {
            // pass
        }
    }


    @Test
    public void testInsert1() {
        // Add invalid
        List<Integer> List1 = Arrays.asList(new Integer[]{1,2,3,4,5,6});
        integerHeap.list = new ArrayList<>(List1);
        try {
            integerHeap.insert(null);
            fail("Expected NullPointerException");
        } catch (NullPointerException e) {
            // pass
        }
    }

    @Test
    public void testInsert2() {
        // Insert at end
        List<Integer> List1 = Arrays.asList(new Integer[]{2,4,5,6,7,8});
        integerHeap.list = new ArrayList<>(List1);
        integerHeap.insert(9);
        Integer[] expected1 = {2,4,5,6,7,8,9};
        assertEquals("Insert 1", Arrays.asList(expected1), integerHeap.list);
        assertEquals("Insert 1 size", 7, integerHeap.size());
        // Insert to root
        integerHeap.insert(1);
        Integer[] expected2 = {1,2,5,4,7,8,9,6};
        assertEquals("Insert 2", Arrays.asList(expected2), integerHeap.list);
        assertEquals("Insert 2 size", 8, integerHeap.size());
        // Insert to middle
        integerHeap.insert(3);
        Integer[] expected3 = {1,2,5,3,7,8,9,6,4};
        assertEquals("Insert 3", Arrays.asList(expected3), integerHeap.list);
        assertEquals("Insert 3 size", 9, integerHeap.size());
    }

    @Test
    public void testGetMin() {
        // GetMin regular
        List<Integer> List1 = Arrays.asList(new Integer[]{2,4,5,6,7,8});
        integerHeap.list = new ArrayList<>(List1);
        assertEquals("getMin 1", Integer.valueOf(2), integerHeap.getMin());
        // Get empty
        assertEquals("getMin 2", null, sanityIntegerHeap.getMin());
    }

    @Test
    public void testRemove() {
        // Remove empty
        assertEquals("Remove 1", null, sanityIntegerHeap.remove());
        // Remove root
        List<Integer> List1 = Arrays.asList(new Integer[]{1,2,3,4,5,6,7});
        integerHeap.list = new ArrayList<>(List1);
        Integer removed1 = integerHeap.remove();
        Integer[] expected1 = {2,4,3,7,5,6};
        assertEquals("Remove 1", Arrays.asList(expected1), integerHeap.list);
        assertEquals("Removed 1", Integer.valueOf(1), removed1);
        assertEquals("Remove 1 size", 6, integerHeap.size());
        Integer removed2 = integerHeap.remove();
        Integer[] expected2 = {3,4,6,7,5};
        assertEquals("Remove 2", Arrays.asList(expected2), integerHeap.list);
        assertEquals("Removed 2", Integer.valueOf(2), removed2);
        assertEquals("Remove 2 size", 5, integerHeap.size());
    }


}
