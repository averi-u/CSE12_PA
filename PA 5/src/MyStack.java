/**
 * This file simulates the abstract data structure of stack.
 * It contains the basic operations that a stack should have.
 * It employs a deque to implement stack.
 *
 * Name: "Averi" Zhizhen Yu
 * Email: zhy008@ucsd.edu
 * References: none
 */

/**
 * This class is an implementation of stack. It contains
 * basic methods that a stack has.
 *
 * Instance variables:
 * theStack - the data structure implemented using
 * a deque
 */
public class MyStack<E> implements StackInterface<E>{
    /**Constants*/
    private static final String NULL_POINTER
            = "threw null pointer";

    /**Instance variables*/
    MyDeque<E> theStack;
    //The stack is implemented using a deque.

    /**
     * This constructor initializes the stack with the given capacity.
     *
     * @param initialCapacity the capacity to initialize the stack
     */
    public MyStack (int initialCapacity) {
        this.theStack = new MyDeque<E>(initialCapacity);
    }

    /**
     * This method checks whether the stack is empty.
     *
     * @return True if there are no elements in the
     * StackInterface, false otherwise.
     */
    public boolean empty(){
        return this.theStack.size() == 0? true : false;
    }

    /**
     * This method pushes the specified element to the top of the stack.
     *
     * @param element the element to add to the stack
     */
    public void push(E element){
        this.theStack.addFirst(element);
        //the push function adds the element at
        //the top of the data structure.
    }

    /**
     * This method removes the element at the top of
     * this StackInterface. It returns the element removed,
     * or null if there was no such element.
     *
     * @return  the element removed, or null if the
     * size was zero.
     */
    public E pop(){
        return this.theStack.removeFirst();
        //the pop function removes the data at the
        //top of the data structure.
    }

    /**
     * This method returns the element at the top
     * of this StackInterface.
     *
     * @return  the element at the top,
     * or null if the size was zero.
     */
    public E peek(){
        return this.theStack.peekFirst();
    }
}