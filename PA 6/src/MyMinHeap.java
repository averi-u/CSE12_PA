/**
 * This file simulates the abstract data structure of the minimum heap.
 * The file aims to keep the heap property. The heap is implemented using
 * a list.
 *
 * NAME: Zhizhen Yu
 * ID: A16498056
 * EMAIL: zhy008@ucsd.edu
 * REFERENCES:
 * https://docs.oracle.com/javase/8/docs/api/java/util/ArrayList.html
 */
import java.util.List;
import java.util.ArrayList;
import java.util.Collection;

/**
 * This class is an implementation of min heap. It contains the
 * methods to perform the basic operations for min heap.
 *
 * Instance variables:
 * list - the underlying data structure of the min heap
 */
public class MyMinHeap<E extends Comparable<E>> {
    /**Constants*/
    private static final int DOUBLE = 2;
    private static final int FACTOR_TWO = 2;
    private static final int RIGHT_CHILD_OFFSET = 2;
    private static final String NULL = "threw null pointer exception";
    private static final String INDEX_EXCEPTION
            = "threw index out of bound exception";

    /**Instance variables*/
    protected List<E> list;

    /**
     * This constructor initializes the mini heap to an empty
     * arraylist.
     */
    public MyMinHeap() {
        this.list = new ArrayList<>();
    }

    /**
     * This constructor initializes the min heap with the
     * parameter collection and sorts the element.
     *
     * @param collection the collection to initialize the
     * min heap
     */
    public MyMinHeap(Collection<? extends E> collection) {
        if (collection == null || collection.contains(null))
            throw new NullPointerException(NULL);
        this.list = new ArrayList<>(collection);

        //sorts the heap with the collection accordingly
        for (int i = this.list.size()-1; i >= 0; i--)
            this.percolateDown(i);
    }

    /**
     * This method swaps the element at the first given index
     * with the elemtn at the second given index.
     *
     * @param from the index of the element to swap from
     * @param to the index of the element to swap to
     */
    protected void swap(int from, int to) {
        E fromE = this.list.get(from);
        this.list.set(from, this.list.get(to));
        this.list.set(to, fromE);

    }

    /**
     * This method returns the parent index of the
     * element with the given index.
     *
     * @param index of the element to find the parent
     * @return the parent element index
     */
    protected int getParentIdx(int index) {
        //not need to handle this case
        //if (index >= this.list.size())
            //throw new IndexOutOfBoundsException(INDEX_EXCEPTION);

        return (index-1)/DOUBLE;
    }

    /**
     * This method returns the left child index of the
     * element with the given index.
     *
     * @param index of the element to find the left child
     * @return the left child element index
     */
    protected int getLeftChildIdx(int index) {
        //no need to handle this case
        //if (index >= this.list.size())
            //throw new IndexOutOfBoundsException(INDEX_EXCEPTION);

        return index*DOUBLE + 1;
    }

    /**
     * This method calculates and returns the right child index of
     * the element with the parameter index.
     *
     * @param index of the element to get the right child index
     * @return the right child index
     */
    protected int getRightChildIdx(int index) {
        //if (index >= this.list.size())
            //throw new IndexOutOfBoundsException(INDEX_EXCEPTION);

        return index*DOUBLE + RIGHT_CHILD_OFFSET;
    }

    /**
     * This method returns the index of the smaller child
     * of the element at the given index. If the two children
     * are equal, return the index of the left child.
     * If the node at the specified index is a leaf, return -1.
     *
     * @param index of the element to find the min. child index
     * @return index of the smaller child if it exists
     */
    protected int getMinChildIdx(int index) {
        //if the element at the index is a leaf
        if (index >= this.list.size()/FACTOR_TWO) return -1;

        //if the element at the index only has the left child
        if (this.getRightChildIdx(index) > this.list.size()-1)
            return this.getLeftChildIdx(index);

        //if the element at the index has two children, the method
        //starts to compare and return the min child
        if (this.list.get(this.getLeftChildIdx(index)).compareTo(
                this.list.get(this.getRightChildIdx(index))) <= 0)
            return this.getLeftChildIdx(index);

        else return this.getRightChildIdx(index);

    }

    /**
     * This method percolate the element at the parameter index up
     * until no heap properties are violated by this element.
     *
     * @param index of the element to percolate up
     */
    protected void percolateUp(int index) {
        if (index == 0 || this.list.size() == 0) return;

        while(this.list.get(index).compareTo(
                this.list.get(this.getParentIdx(index))) < 0) {
            swap(index, this.getParentIdx(index));
            //update the index to swap the new element with its parent
            index = this.getParentIdx(index);
        }

    }

    /**
     * This method percolates the element at the parameter
     * index down until no heap properties are violated.
     *
     * @param index of the element to percolate
     */
    protected void percolateDown(int index) {
        if (index == this.list.size()-1 || this.list.size() == 0) return;

        while ((this.getMinChildIdx(index) != -1 ) &&
                (this.list.get(index).compareTo(
                        this.list.get(this.getMinChildIdx(index))) > 0)) {
            //get the new min child index
            int indexChanged = this.getMinChildIdx(index);
            swap(index, indexChanged);
            index = indexChanged;
        }

    }

    /**
     * This method deletes the element with the given index
     * and returns the element.
     *
     * @param index of the element to delete
     * @return the deleted element
     */
    protected E deleteIndex(int index) {
        E elementD = this.list.get(index);

        this.swap(index, this.list.size()-1);
        this.list.remove(this.list.size()-1);
        //check if the index used is still within the size range
        if (this.list.size() != 0 && index < this.list.size()) {
            this.percolateUp(index);
            //if the replacement is smaller the original element
            //else, do nothing

            this.percolateDown(index);
            //if the replacement is bigger than the original
            //element, else do nothing
        }

        return elementD;
    }

    /**
     * This method adds the element to the end of the list and
     * percolate the element upward.
     *
     * @param element to insert into the heap
     */
    public void insert(E element) {
        if (element == null)
            throw new NullPointerException();
        this.list.add(element);
        this.percolateUp(this.list.size()-1);
    }

    /**
     * This method gets the minimum data in the min heap,
     * which is the root of the min heap.
     *
     * @return the root of the heap
     */
    public E getMin() {
        if (this.list.isEmpty()) return null;
        return this.list.get(0);
    }

    /**
     * This method removes and returns the root in the heap.
     *
     * @return the root in the heap
     */
    public E remove() {
        if (this.list.isEmpty()) return null;
        return this.deleteIndex(0);
    }

    /**
     * This method returns the number of elements
     * in this min-heap.
     *
     * @return the number of elements
     */
    public int size() {
        return this.list.size();
    }

    /**
     * This method clears out the entire heap.
     */
    public void clear() {
        this.list.clear();
    }		
}
