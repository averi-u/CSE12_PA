/**
 * Name: Zhizhen Yu
 * ID: A16498056
 * Email: zhy008@ucsd.edu
 * Sources used: tutor Hannah Hui, tutor Tim Jiang, Emma Yuan.
 * 
 * This file simulates the data structure of ArrayList using a array. 
 * It contains some simple methods that a arraylist should have. 
 * The arraylist intened is of a generic type. 
 */

 /**
  * This class implements the MyList interface. It is able to perform 
  * simple operations of a arraylist. 
  * 
  * Instance variables: 
  * data - the array to start with
  * size - the number of elements
  */
 class MyArrayList<E> implements MyList<E> {
    private static final int DEFAULT_CAPACITY = 5;
    private static final String ILLEGAL_ARGUMENT 
            = "The number passed is out the assumed range.";
    private static final String INDEX_ERROR
            = "The index is out of the bounds.";
    private static final int MULTIPLES_CAPACITY = 2;
    
    /** Instance variables */
    Object[] data; //the array's length is the capacity of the arraylist
    int size; 
    
    /**
     * The constructor initializes the array data with the default capacity.
     */
    public MyArrayList() {
        this.data = new Object[DEFAULT_CAPACITY];
        this.size = 0;
    }

    /**
     * The constructor initializes the array data with the length of
     * capacity indicated by the user. 
     * 
     * @param initialCapacity value of length of the array to set to
     */
    public MyArrayList(int initialCapacity) {
        if (initialCapacity < 0) {
            throw new IllegalArgumentException(ILLEGAL_ARGUMENT); 
        }
        this.data = new Object[initialCapacity];
        this.size = 0;
    }

    /**
     * The constructor initializes the array data with the parameter 
     * array indicated by the user. 
     * 
     * @param arr the array to set to
     */
    public MyArrayList(E[] arr) {
        if (arr == null) {
            this.data = new Object[DEFAULT_CAPACITY];
        }
        this.data = arr;
        this.size = arr.length; 
    }

    /**
     * This method expands the capacity for the following scenarios. 
     * If the current capacity is non-zero, double the current capacity. 
     * If the current capacity is 0, reset the capacity to 
     * the default capacity. If the capacity is still not enough, 
     * then set the capacity to requiredCapacity. 
     * This method should preserve all other elements. 
     * 
     * @param requiredCapacity the capacity required
     */
    public void expandCapacity(int requiredCapacity) {
        if (requiredCapacity < this.data.length) 
            throw new IndexOutOfBoundsException(INDEX_ERROR);
        
        int newCapacity = this.data.length;
        if (this.data.length != 0) 
            newCapacity = this.data.length * MULTIPLES_CAPACITY;
        else if (this.data.length == 0) newCapacity = DEFAULT_CAPACITY;

        if (newCapacity < requiredCapacity) newCapacity = requiredCapacity;
        
        Object[] newData = new Object[newCapacity];
        for (int i = 0; i < this.size; i++) {
            newData[i] = this.data[i];
        }
        this.data = newData;
    }

    /**
     * This is a getter for the capacity of the data array. 
     * 
     * @return the capacity of the data array
     */
    public int getCapacity() {
        return this.data.length;
    }

    /**
     * This method inserts an element at the specified index.
     * If the array is at capacity before insertion, update the capacity.
     * 
     * @param index the index to insert an element at
     * @param element the element to insert in
     */
    public void insert(int index, E element) {
        if (index < 0 || index > this.size) 
            throw new IndexOutOfBoundsException(INDEX_ERROR);

        if (this.size == this.data.length) {
            this.expandCapacity(this.size + 1);
        }
        
        if (this.size == 0) this.data[0] = element;
        else {
            for (int i = this.size; i > index; i--) {
                //shifting the elements before inserting
                this.data[i] = this.data[i-1]; 
            }
            this.data[index] = element;
        }

        this.size++;
    }

    /**
     * This method adds an element at the end of the list.
     * If the array is at full capacity, update the capacity.
     * 
     * @param element element to append
     */
    public void append(E element) {
        if (this.data.length == this.size) {
            this.expandCapacity(this.size + 1);
        }

        this.data[this.size] = element;
        this.size++;
    }

    /**
     * This method adds an element at the beginning of the list.
     * If the array is at capacity, update the capacity.
     * 
     * @param element element to insert at the beginning
     */
    public void prepend(E element) {
        if (this.data.length == this.size) { 
            this.expandCapacity(this.size + 1);
        }

        insert(0, element);
    }
    
    /**
     * This methods gets an element at the specified index.
     * 
     * @param index the index to get an element
     * @return the element at index given
     */
    @SuppressWarnings("unchecked")
    public E get(int index) {
        if (index < 0 || index >= this.size) 
            throw new IndexOutOfBoundsException(INDEX_ERROR);

        return (E) data[index];
    }

    /**
     * This method sets the given element at the specified
     * index and return the overwritten element.
     * 
     * @param index the index to change the element
     * @param element the element to change to
     * @return the overwritten element
     */
    @SuppressWarnings("unchecked")
    public E set(int index, E element) {
        if (index < 0 || index >= this.size) 
            throw new IndexOutOfBoundsException(INDEX_ERROR);

        E elementReturned = (E) this.data[index]; 
        this.data[index] = element;

        return elementReturned;
    }

    /**
     * This method removes and the returns the element at
     * the specified index.
     * 
     * @param index the index to remove the element 
     * @return the element at the specified index
     */
    @SuppressWarnings("unchecked")
    public E remove(int index) { 
        if (index < 0 || index >= this.size) 
            throw new IndexOutOfBoundsException(INDEX_ERROR);

        
        E elementReturned = (E) this.data[index];
        for (int i = index; i < this.size - 1; i++) {
            this.data[i] = this.data[i+1]; 
        }

        //the last element in arrayList becomes null
        this.data[this.size-1] = null;
        this.size--;
        return elementReturned;
    }

    /**
     * This method returns the number of elements in the arraylist.
     * It only returns non-null elements in the array within the size.
     * 
     * @return the number of elements in the arraylist
     */
    public int size() {
        return this.size;
    }

    /**
     * This method adjusts the capacity of the array to be the same 
     * as the number of elements in the array.
     */
    public void trimToSize() {
        Object[] newData = new Object[this.size];
        if (this.size == 0) {
            this.data = newData;
        }
        else if (this.size <= this.data.length) {
            for (int i = 0; i < this.size; i++) {
                newData[i] = this.data[i];
            }
            this.data = newData;
        }
        
    }
    
    /**
     * This method returns the index of the first occurence of the element.
     * If the array list does not contain the element E, then return -1.
     * 
     * @param element the element to search
     * @return the index of the first occurence of the element 
     */
    public int indexOf(E element) {
        int elementReturned = -1; 
        if (element == null) {
            for (int i = 0; i < this.size; i++) {
                if (this.data[i] == null) {
                    elementReturned = i;
                    break;
                }
            }
        }
        else {
            for (int i = 0; i < this.size; i++) {
                if (this.data[i] != null) 
                    if (this.data[i].equals(element)) {
                        elementReturned = i;
                        break;
                    }

            }
        }

        return elementReturned;
    }
 }