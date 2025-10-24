/**
 * This file simulates the abstract data structure of queue.
 * It contains the basic operations that a queue should have.
 *
 * Name: "Averi" Zhizhen Yu
 * Email: zhy008@ucsd.edu
 * References: none
 */

/**
 * This class is an implementation of the ADT of queue.
 * It contains simples methods that a queue has.
 *
 * Instance variables:
 * theQueue - the data structure implemented by a deque
 */
public class MyQueue<E> implements QueueInterface<E> {
    /**Instance variables*/
    MyDeque<E> theQueue;

    /**
     * This constructor initializes the queue with the
     * given capacity.
     *
     * @param initialCapacity the initial capacity
     * that a queue should have
     */
    public MyQueue (int initialCapacity) {
        this.theQueue = new MyDeque<E>(initialCapacity);
    }

    /**
     * This method checks whether the queue is empty.
     *
     * @return True if there are no elements in the QueueInterface, false
     * otherwise.
     */
    public boolean empty() {
        return this.theQueue.size() == 0? true : false;
    }

    /**
     * This method adds the specified element to the tail of
     * this QueueInterface.
     *
     * @param element the element to add to the queue
     */
    public void enqueue(E element) {
        this.theQueue.addLast(element);
        //The enqueue function adds the element at the rear
        //of the queue
    }

    /**
     * This method removes the element at the head of this QueueInterface.
     * This method returns the element removed, or null
     * if there was no such element.
     *
     * @return the element removed, or null if the size was zero.
     */
    public E dequeue(){
        return this.theQueue.removeFirst();
        //The dequeue function removes the element at
        //the front of the queue.
    }

    /**
     * This method returns the element at the head of this QueueInterface,
     * or null if there was no such element.
     *
     * @return the element at the head, or null if the size was zero.
     */
    public E peek() {
        return this.theQueue.peekFirst();
    }

}