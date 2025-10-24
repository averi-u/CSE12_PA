/**
 * This file simulates the abstract data structure
 * of deque. The internal data structure used to
 * implement the deque is an array. This file contains
 * the basic instance variables and the basic methods
 * that a deque should have.
 *
 * Name: "Averi" Zhizhen Yu
 * Email: zhy008@ucsd.edu
 * References: none
 */

/**
 * This class is an implementation of the abstract
 * data structure of deque. It can perform the
 * basic methods that a deque has.
 *
 * Instance variables:
 * data - the Deque implemented using array
 * size - the number of valid elements
 * rear - its value equals to the index of the last element
 * front - the index of the first element
 */
class MyDeque<E> implements DequeInterface<E> {
    /**Constants*/
    private static final String INVALID_ARGUMENT
            = "threw invalid argument exception";
    private static final String NULL_POINTER
            = "threw null pointer exception";
    private static final int DOUBLING = 2;
    private static final int DEFAULT_SIZE = 15;

    /**Instance variables*/
    Object[] data; //deque is implemented using an array
    int size;
    int rear;
    int front;

    /**
     * This constructor initializes the deque with
     * the given initial capacity.
     *
     * @param initialCapacity the initial capacity for the deque
     */
    public MyDeque(int initialCapacity) {
        if (initialCapacity < 0 )
            throw new
                    IllegalArgumentException(INVALID_ARGUMENT);
        this.data = new Object [initialCapacity];
        this.size = 0;
        this.rear = 0;
        this.front = 0;
    }

    /**
     * This method returns the number of elements existing in the deque.
     *
     * @return the number of elements
     */
    @Override
    public int size() {
        return this.size;
    }

    /**
     * This method expands the capacity by doubling the current capacity.
     * It sets the capacity to 15 when the capacity is zero.
     * Moreover, the elements in the deque that is expanded need to be
     * contigous after the expansion.
     */
    @Override
    public void expandCapacity() {
        if (this.data.length == 0) this.data = new Object[DEFAULT_SIZE];
        //setting the default capacity if the capacity is zero.
        else {
            Object[] dataCopy = new Object[this.data.length * DOUBLING];
            //doubling the capacity
            if (this.front <= this.rear)
                System.arraycopy(this.data, this.front, dataCopy,
                        0, this.rear - this.front + 1);
            else {
                //setting elements to be continuous if they are not
                System.arraycopy(this.data, this.front, dataCopy,
                        0, this.data.length-this.front);
                System.arraycopy(this.data, 0, dataCopy,
                        this.data.length-this.front, this.rear+1);
            }
            this.data = dataCopy;
            this.front = 0;
            this.rear = (this.size >= 1) ? this.size -1 : 0;
        }
    }

    /**
     * This method adds the given element to the deque at front
     * and updates all the instance variables accordingly.
     *
     * @param element the element to add to the front of the array
     */
    @Override
    public void addFirst(E element) {
        if (element == null)
            throw new NullPointerException(NULL_POINTER);

        if (this.data.length == this.size)
            this.expandCapacity();

        if (this.size == 0) {}
        //don't update front when adding the first element if deque is empty
        else {
            this.front = (this.front == 0)? this.data.length-1
                    : this.front-1;
        }
        this.data[this.front] = element;
        this.size++;
    }

    /**
     * This method adds the given element to the deque at rear
     * and updates all the instance variables accordingly.
     *
     * @param element the element to add to the back of the array
     */
    @Override
    public void addLast(E element) {
        if (element == null)
            throw new NullPointerException(NULL_POINTER);

        if (this.data.length == this.size)
            this.expandCapacity();

        if(this.size == 0) {}
        //don't update front when adding the last element if deque is empty
        else {
            this.rear = (this.rear == this.data.length-1)? 0 : this.rear+1;
        }
        this.data[this.rear] = element;
        this.size++;
    }

    /**
     * This method removes the element at front of the deque
     * if there is such an element.
     *
     * @return the element removed or null if size is zero.
     */
    @Override
    @SuppressWarnings("unchecked")
    public E removeFirst() {
        if (this.size == 0) return null;

        E elementR = (E) this.data[this.front];

        this.data[this.front] = null;
        if (this.size != 1) {
            //do not update front when remove the final element
            this.front = (this.front == this.data.length - 1) ?
                    0 : this.front+1;
        }
        this.size--;

        return elementR;
    }

    /**
     * This method removes the element at the ear of the deque
     * if there is such an element, else returns null.
     *
     * @return the element removed or null
     */
    @Override
    @SuppressWarnings("unchecked")
    public E removeLast() {
        if (this.size == 0) return null;

        E elementR = (E) this.data[this.rear];
        this.data[this.rear] = null;

        if (this.size != 1) {
            this.rear = (this.rear == 0) ? this.data.length-1 : this.rear-1;
        }
        this.size--;

        return elementR;
    }

    /**
     * This method returns the element at the front of the deque
     * if there is such an element, else returns null.
     *
     * @return the element at the front of the deque or null
     */
    @Override
    @SuppressWarnings("unchecked")
    public E peekFirst() {
        if (this.size == 0) return null;

        return (E) this.data[this.front];
    }

    /**
     * This method returns the element at the rear of the deque
     * if there is such an element, else returns null.
     *
     * @return  the element at the rear of the deque or null
     */
    @Override
    @SuppressWarnings("unchecked")
    public E peekLast() {
        if (this.size == 0) return null;

        return (E) this.data[this.rear];
    }

}