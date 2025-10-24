/**
 * This contains the Junit structure for testing MyLinkedList.
 * Note: new Integer(n) has been deprecated.
 */
import org.junit.*;
import static org.junit.Assert.*;
import java.util.LinkedList;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/**
 * A tester class for MyLinkedList, which contains a setup method and
 * various simple tests for both MyLinkedList and MyListIterator
 */

public class MyLinkedListTester	{
    private MyLinkedList<Integer> empty ;
    private MyLinkedList<Integer> one ;
    private MyLinkedList<Integer> several ;
    private MyLinkedList<String>  slist ;
    private MyLinkedList<String> myEmptyString;
    private MyLinkedList<String> myListString;
    private MyLinkedList<Integer> myEmptyInteger;
    private MyLinkedList<Integer> myListInteger;
    static final int DIM = 5;
    static final int FIBMAX = 30;
    private ListIterator<Integer> iterTest;

    private ListIterator<Integer> myIterInt;
    private ListIterator<String> myIterStr;
    private ListIterator<Integer> realIterInt;
    private ListIterator<String> realIterStr;


    /**
     * Standard Test Fixture. An empty list, a list with one entry (0) and
     * a list with several entries (0,1,2)
     */
    @Before
    public void setUp()	{
        empty = new MyLinkedList<Integer>();
        one = new MyLinkedList<Integer>();
        one.add(0,Integer.valueOf(0));
        several = new MyLinkedList<Integer>() ;
        // List: 1,2,3,...,Dim
        for (int i = DIM; i > 0; i--)
            several.add(0,Integer.valueOf(i));

        // List: "First","Last"
        slist = new MyLinkedList<String>();
        slist.add(0,"First");
        slist.add(1,"Last");
    }

    /** Test if first node of the lists are correct */
    @Test
    public void testGetFirst() {
        assertEquals("Check 0",Integer.valueOf(0),one.get(0)) ;
        assertEquals("Check 0",Integer.valueOf(1),several.get(0)) ;
    }

    /** Test if size of lists are correct */
    @Test
    public void testListSize() {
        assertEquals("Check Empty Size",0,empty.size()) ;
        assertEquals("Check One Size",1,one.size()) ;
        assertEquals("Check Several Size",DIM,several.size()) ;
    }

    /** Test setting a specific entry */
    @Test
    public void testSet() {
        slist.set(1,"Final");
        assertEquals("Setting specific value", "Final",slist.get(1));
    }

    /** Test isEmpty */
    @Test
    public void testEmpty()	{
        assertTrue("empty is empty",empty.isEmpty()) ;
        assertTrue("one is not empty",!one.isEmpty()) ;
        assertTrue("several is not empty",!several.isEmpty()) ;
    }

    /** Test out of bounds exception on get */
    @Test
    public void testGetException() {
        try
        {
            empty.get(0);
            // This is how you can test when an exception is supposed
            // to be thrown
            fail("Should have generated an exception");
        }
        catch(IndexOutOfBoundsException e)
        {
            //  normal
        }
    }

    /** Test iterator on empty list and several list */
    @Test
    public void testIterator() {
        int counter = 0 ;
        ListIterator<Integer> iter;
        for (iter = empty.listIterator() ; iter.hasNext(); )
        {
            fail("Iterating empty list and found element") ;
        }
        counter = 0 ;
        for (iter = several.listIterator() ; iter.hasNext(); iter.next())
            counter++;
        assertEquals("Iterator several count", counter, DIM);
    }

    /* Add your own tests here */

    //////////////////////////////////////////
    //Begin testing on List Iterator methods//
    /////////////////////////////////////////


    /** Test listiterator hasnext method while it goes through the empty
     * and one list
     */
    @Test
    public void testIteratorHasNext() {

        ListIterator<Integer> iter = empty.listIterator();
        ListIterator<Integer> iter1 = one.listIterator();

        assertTrue(!iter.hasNext());
        assertTrue(iter1.hasNext());
    }

    /** Test listiterator next method */
    @Test
    public void testIteratorNext() {

        iterTest = several.listIterator();

        assertEquals(Integer.valueOf(1),iterTest.next());
        assertEquals(Integer.valueOf(2),iterTest.next());
        assertEquals(Integer.valueOf(3),iterTest.next());
        assertEquals(Integer.valueOf(4),iterTest.next());
        assertEquals(Integer.valueOf(5),iterTest.next());
    }

    /** Test nextIndex method of list iterator */
    @Test
    public void testIteratorNextIndex() {
        iterTest = several.listIterator();

        //Test the nextIndex method at the start of and end
        //of the list as well as middle of the list
        assertEquals(0, iterTest.nextIndex());

        iterTest.next();
        iterTest.next();
        iterTest.next();

        assertEquals(3, iterTest.nextIndex());

        iterTest.next();
        iterTest.next();

        assertEquals(5, iterTest.nextIndex());
    }

    /** Test the remove method of list iterator */
    @Test
    public void testIteratorRemove() {
        iterTest = several.listIterator();

        //Test whether removes method work after next method
        iterTest.next();
        iterTest.next();
        iterTest.remove();

        assertEquals(Integer.valueOf(1), iterTest.previous());

        //Test whether remove method work after previous method
        iterTest.next();
        iterTest.next();
        iterTest.previous();
        iterTest.remove();

        assertEquals(Integer.valueOf(4), iterTest.next());
    }

    /* Add your own tests here */
    @Before
    public void setUpList(){
        myEmptyInteger = new MyLinkedList<Integer>();
        myEmptyString = new MyLinkedList<String>();
        myListInteger = new MyLinkedList<Integer>();
        myListString = new MyLinkedList<String>();
        myListInteger.add(1);
        myListString.add("1");

        myIterInt = myEmptyInteger.listIterator();
        myIterStr = myEmptyString.listIterator();

        realIterInt = myListInteger.listIterator();
        realIterStr = myListString.listIterator();
    }
    @Test
    public void testMyEmptyInteger(){
        assertEquals(0,myEmptyInteger.size());
        assertEquals(true,myEmptyInteger.isEmpty());

        myEmptyInteger.add(1);                                  //1
        assertEquals((Integer) 1 ,myEmptyInteger.get(0));
        myEmptyInteger.add(2);                                  //1,2
        assertEquals((Integer)2,myEmptyInteger.get(1));
        myEmptyInteger.add(0,0);                    //0,1,2
        assertEquals((Integer)0,myEmptyInteger.get(0));
        myEmptyInteger.add(3,3);                    //0,1,2,3
        assertEquals((Integer)3,myEmptyInteger.get(3));

        assertEquals((Integer)0,myEmptyInteger.remove(0));
        assertEquals((Integer)3,myEmptyInteger.remove(2));

    }

    @Test
    public void testMyEmptyString(){
        assertEquals(0,myEmptyString.size());
        assertEquals(true,myEmptyString.isEmpty());

        myEmptyString.add("1");                                 //1
        assertEquals("1" ,myEmptyString.get(0));
        myEmptyString.add("2");                                 //1,2
        assertEquals("2", myEmptyString.get(1));
        myEmptyString.add(0,"0");                   //0,1,2
        assertEquals("0",myEmptyString.get(0));
        myEmptyString.add(3,"3");                   //0,1,2,3
        assertEquals("3",myEmptyString.get(3));

        assertEquals("0",myEmptyString.remove(0));
        assertEquals("3",myEmptyString.remove(2));
    }

    @Test
    public void testMyListInteger(){
        assertEquals(1,myListInteger.size());
        assertEquals(false,myListInteger.isEmpty());

        myListInteger.set(0,(Integer)0);                        //0
        assertEquals((Integer)0,myListInteger.get(0));

        assertEquals((Integer)0,myListInteger.remove(0)); //
    }

    @Test
    public void testMyListString(){
        assertEquals(1,myListString.size());
        assertEquals(false,myListInteger.isEmpty());

        myListString.set(0,"0");                                //0
        assertEquals("0",myListString.get(0));

        assertEquals("0",myListString.remove(0)); //
    }
    @Test (expected = IndexOutOfBoundsException.class)
    public void testIndexOfBoundsException(){
        myEmptyInteger.getNth(-1);
        myEmptyString.getNth(-1);

        myEmptyInteger.getNth(0);
        myEmptyString.getNth(0);

        myEmptyInteger.getNth(1);
        myEmptyString.getNth(1);

        myEmptyInteger.getNth(-1);
        myEmptyString.getNth(-1);

        myEmptyInteger.get(0);
        myEmptyString.get(0);

        myEmptyInteger.add(-1,(Integer)(-1));
        myEmptyString.add(-1,"-1");

        myEmptyInteger.set(-1,(Integer)0);
        myEmptyString.set(-1,"0");

        myEmptyInteger.remove(-1);
        myEmptyString.remove(-1);

        myEmptyInteger.add(-1,null);
        myEmptyString.add(-1,null);
    }

    @Test(expected = NullPointerException.class)
    public void testNullPointerException(){
        myEmptyInteger.add(null);
        myEmptyString.add(null);

        myEmptyInteger.set(0,null);
        myEmptyString.set(0,null);

        myEmptyInteger.add(0,null);
        myEmptyString.add(0,null);

        myEmptyInteger.add(-1,null);
        myEmptyString.add(-1,null);
    }

    @Test
    public void testMyIterator(){
        assertFalse(myIterInt.hasNext()); ;
        assertFalse(myIterStr.hasNext());
        assertFalse(myIterInt.hasPrevious());
        assertFalse(myIterStr.hasPrevious());
        assertEquals(0,myIterInt.nextIndex());
        assertEquals(0,myIterStr.nextIndex());
        assertEquals(-1,myIterInt.previousIndex());
        assertEquals(-1,myIterStr.previousIndex());

        assertTrue(realIterInt.hasNext());
        assertTrue(realIterStr.hasNext());
        assertEquals((Integer)1,realIterInt.next());
        assertEquals("1",realIterStr.next());
        assertFalse(realIterStr.hasNext());
        assertFalse(realIterInt.hasNext());
        assertTrue(realIterInt.hasPrevious());
        assertTrue(realIterStr.hasPrevious());
        assertEquals((Integer)1,realIterInt.previous());
        assertEquals("1",realIterStr.previous());
        assertFalse(realIterInt.hasPrevious());
        assertFalse(realIterStr.hasPrevious());
        assertEquals(0,realIterInt.nextIndex());
        assertEquals(0,realIterStr.nextIndex());
        assertEquals(-1,realIterStr.previousIndex());
        assertEquals(-1,realIterInt.previousIndex());
        assertEquals((Integer)1,realIterInt.next());
        assertEquals("1",realIterStr.next());
        assertEquals(0,realIterInt.previousIndex());
        assertEquals(0,realIterStr.previousIndex());

    }
    @Test(expected = NullPointerException.class)
    public void testNullPointerExceptionIter(){
        myIterStr.set(null);
        myIterInt.set(null);
        myIterStr.add(null);
        myIterInt.add(null);
        realIterStr.set(null);
        realIterInt.set(null);

    }

    @Test(expected = IllegalStateException.class)
    public void testIllegalStateException(){//fix me
        realIterStr.set("2");
        realIterInt.set((Integer)2);
        realIterStr.remove();
        realIterInt.remove();
        assertEquals((Integer)1,realIterInt.next());
        assertEquals("1",realIterStr.next());
        realIterStr.add("2");
        realIterInt.add((Integer)2);
        realIterStr.set("2");
        realIterInt.set((Integer)2);
        realIterStr.remove();
        realIterInt.remove();
        realIterStr.set("2");
        realIterInt.set((Integer)2);
    }
    @Test(expected = NoSuchElementException.class)
    public void testNoSuchElementException(){
        myIterInt.next();
        myIterStr.next();
        myIterInt.previous();
        myIterStr.previous();
    }

}
