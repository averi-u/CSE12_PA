/**
 * This file simulates the abstract data strucuture of the priority
 * queue. It can perform the basic operations that a priority queue
 * has.
 *
 * NAME: Zhizhen Yu
 * ID: A16498056
 * EMAIL: zhy008@ucsd.edu
 * REFERENCES:
 * https://docs.oracle.com/en/java/javase/11/
 * docs/api/java.base/java/util/PriorityQueue.html
 */
import java.util.Collection;

/**
 * This class is an implementation of the data structure
 * priority queue. It contains the simple methods that
 * priority queue has.
 *
 * Instance variables:
 * heap - the underlying data structure of the priority queue
 */
public class MyPriorityQueue<E extends Comparable<E>> {
    /**Constants*/
    private static final String NULL = "threw null pointer exception";
    private static final String INDEX_EXCEPTION
            = "threw index out of bound exception";

    /**Instance variables*/
    protected MyMinHeap<E> heap;
    //this heap holds and sorts all elements for the priority queue

    /**
     * This constructor initializes the priority queue
     * as an empty min heap.
     */
    public MyPriorityQueue() {
        this.heap = new MyMinHeap<>();
    }

    /**
     * This constructor initializes the priority queue to an
     * min heap with the passing collection.
     *
     * @param collection the collection to initialize with
     */
    public MyPriorityQueue(Collection<? extends E> collection) {
        this.heap = new MyMinHeap<>(collection);
    }

    /**
     * This method adds an element to the priority queue.
     *
     * @param element to insert into the priority queue
     */
    public void push (E element) {
        if (element == null)
            throw new NullPointerException(NULL);
        //the min heap inserts the element and sorts accordingly
        this.heap.insert(element);
    }

    /**
     * This method returns the element with the highest
     * priority in the priority queue.
     *
     * @return the element with the highest priority
     */
    public E peek() {
        //returns the minimum in the min heap
        //which is the element with the highest priority
        return this.heap.getMin();
    }

    /**
     * This method removes and returns the element
     * with the highest priority.
     *
     * @return the element with the highest priority
     */
    public E pop() {
        return this.heap.remove();
    }

    /**
     * This method returns the number of elements in the
     * priority queue.
     *
     * @return the number of elements in the priority queue
     */
    public int getLength() {
        return this.heap.size();
    }

    /**
     * This method empties the priority queue.
     */
    public void clear() {
        this.heap.clear();
    }
}
