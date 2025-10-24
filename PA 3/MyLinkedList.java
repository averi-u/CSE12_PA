/** 
 * This file is used to simulate the data structure of a linked list
 * and a iterator. It contains multiple methods that a linked list 
 * and a iterator should have. 
 * 
 * Author: "Averi" or Zhizhen Yu
 * Email: zhy008@ucsd.edu
 * References: tutors
 */

import java.util.AbstractList;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/** 
 * This class implements structure of a linked list and a iterator.
 * It contains a node innner-class and a iterator inner-class. 
 * 
 * Instance variables:
 * size - the size of nodes 
 * head - the head node (dummy node)
 * tail - the tail node (dummy node)
 */

public class MyLinkedList<E> extends AbstractList<E> {

	/** Constants */
	//Labels for printing the exceptions
	private static final String INDEX_ERROR = "Index is out of bounds";
	private static final String NULL_ERROR = "Null Pointer Exception";
	private static final String NO_ELEMENT = "No Such element";
	private static final String ILLEGAL_STATE = "illegal state";
	
	/** Instance variables */
	int size;
	Node head;
	Node tail;

	/**
     * A Node class that holds data and references to previous and next Nodes
	 * This class is used for both MyLinkedList and MyListIterator.
     */
	protected class Node {
		E data;
		Node next;
		Node prev;

		/** 
		 * Constructor to create singleton Node 
		 * @param element Element to add, can be null	
		 */
		public Node(E element) {
			//Initialise the elements
			this.data = element;
			this.next = null;
			this.prev = null;
		}

		/** 
		 * Set the previous node in the list
		 * @param p new previous node
		 */
		public void setPrev(Node p) {
			//Set the node p on the previous position
			prev = p;
		}

		/** 
		 * Set the next node in the list
		 * @param n new next node
		 */
		public void setNext(Node n) {
			//Set the node n on the next position
			next = n;
		}

		/** 
		 * Set the element 
		 * @param e new element 
		 */
		public void setElement(E e) {
			this.data = e;
		}

		/** 
		 * Accessor to get the next Node in the list 
		 * @return the next node
		 */
		public Node getNext() {
			return this.next;
		}
		/** 
		 * Accessor to get the prev Node in the list
		 * @return the previous node  
		 */
		public Node getPrev() {
			return this.prev;
		} 
		/** 
		 * Accessor to get the Nodes Element 
		 * @return this node's data
		 */
		public E getElement() {
			return this.data;
		} 
	}

	/** ListIterator implementation */ 
	/**
	 * This class implements the iterator for the linked 
	 * list class. It have the simple methods iterators
	 * should have. 
	 * 
	 * Instance variables:
	 * forward - determines the forward direction
	 * canRemoveOrSet - determines can remove or set
	 * left - the left node the iterator points to 
	 * right - the left node the iterator points to 
	 * idx - the index of the next element
	 */
	protected class MyListIterator implements ListIterator<E> {

		boolean forward;
		boolean canRemoveOrSet;
		Node left,right; // Cursor sits between these two nodes
		int idx; // Tracks current position. what next() would return

		/**
		 * Constructor to construct a MyListIterator
		 */
		public MyListIterator() {
			/* Add your implementation here */
			this.forward = true; 
			this.left = head;
			this.right = head.getNext();
			this.canRemoveOrSet = false;
			this.idx = 0;		
		}

		/**
		 * This method adds the data to the end. 
		 * 
		 * @param e the data to add
		 */
		@Override
		public void add(E e) {
			/* Add your implementation here */
			if (e == null) throw new NullPointerException(NULL_ERROR);

			Node newNode = new Node(e);
			newNode.setNext(this.right);
			newNode.setPrev(this.left);

			this.left.setNext(newNode);
			this.right.setPrev(newNode);

			this.left = newNode;

			size++;
			this.idx++;
			this.canRemoveOrSet = false;
		}

		/**
		 * This method determins if there 
		 * are mroe nodes other than the dummy node
		 * in the forward direction. 
		 * 
		 * @return true if there are more nodes
		 */
		@Override
		public boolean hasNext() {
			if (this.right.getNext() != null) return true;
			else return false;  
		}

		/**
		 * This method determins if there 
		 * are mroe nodes other than the dummy node
		 * in the Backward direction. 
		 * 
		 * @return true if there are more nodes
		 */
		@Override
		public boolean hasPrevious() {
			if (this.left.getPrev() != null) return true;
			else return false;  
		}

		/**
		 * This method returns the next element in the list
		 * when going forward, and move the iterator 
		 * forward for one node.
		 * 
		 * @return the next element in the list
		 */
		@Override
		public E next()	{
			if (!this.hasNext()) 
				throw new NoSuchElementException(NO_ELEMENT);

			E dataReturned = this.right.getElement();

			this.left = this.left.getNext();
			this.right = this.right.getNext();
			this.idx++;
			this.forward = true;
			this.canRemoveOrSet = true;

			return dataReturned;   
		}

		/**
		 * This method returns the index of the next element.
		 * It returns the list size if at the end of the list.
		 * 
		 * @return the index of the next element or the size 
		 * of the list if at the end
		 */
		@Override
		public int nextIndex() {
			if (this.right == tail) return size;
			else return this.idx;		
		}

		/**
		 * It returns the next element in the list when 
		 * going backward, and move the iterator backward once.
		 * 
		 * @return the next backward element in the list 
		 */
		@Override
		public E previous() {
			if (!this.hasPrevious()) 
				throw new NoSuchElementException(NO_ELEMENT);

			E dataReturned = this.left.getElement();
			
			this.left = this.left.getPrev();
			this.right = this.right.getPrev();
			this.idx--;
			this.forward = false;
			this.canRemoveOrSet = true;

			return dataReturned; 
		}

		/**
		 * This method returns the index of the next 
		 * element in the backward direction. It returns -1
		 * if at the start of the list.
		 * 
		 * @return the index of the next backward element
		 */
		@Override
		public int previousIndex() {
			if (this.left == head) return -1; 
			else return this.idx-1; 
		}

		/**
		 * This method removes the last element returned
		 * by the most recent call to either next/previous.
		 */
		@Override
		public void remove() {
			/* Add your implementation here */	
			if (this.canRemoveOrSet == false) throw new IllegalStateException(ILLEGAL_STATE);

			Node nodeChanged = new Node(null); 
			if (forward) {
				//changing the left node
				nodeChanged = this.left.getPrev();
				nodeChanged.setNext(this.right);

				this.right.setPrev(nodeChanged);

				this.left = nodeChanged;
				this.idx--;
			}
			else {
				//changing the rigth node
				nodeChanged = this.right.getNext();
				nodeChanged.setPrev(this.left);

				this.left.setNext(nodeChanged);

				this.right = nodeChanged;
			
			}

			this.canRemoveOrSet = false;

			size--;
		}

		/**
		 * This method changes the value in the node
		 * returned by the most recent next/previous 
		 * with the new value.
		 * 
		 * @param e the data to set the new value
		 */
		@Override
		public void set(E e) {
			/* Add your implementation here */
			if (e == null) throw new NullPointerException(NULL_ERROR);
			if (this.canRemoveOrSet == false) throw new IllegalStateException(ILLEGAL_STATE);

			if (this.forward) this.left.setElement(e);
			if(!this.forward) this.right.setElement(e);

		}
	}

	//  Implementation of the MyLinkedList Class
	/** Only 0-argument constructor is defined */

	/**
	 * Constructor to create a linked list. 
	 */
	public MyLinkedList() {
		/* Add your implementation here */
		this.size = 0;

		this.head = new Node(null); 
		this.tail = new Node(null);

		this.head.setNext(this.tail);
		this.tail.setPrev(this.head);
		
	}

	/**
	 * This method returns the size of the linked list. 
	 * 
	 * @return the size of the linked list
	 */
	@Override
	public int size() {
		return this.size;  
	}

	/**
	 * This method returns the data stored in the element 
	 * at the given index. 
	 * 
	 * @param index the index to return the element
	 * @return the element at the index
	 */
	@Override
	public E get(int index) {
		if (index < 0 || index >= this.size) 
			throw new IndexOutOfBoundsException(INDEX_ERROR);
		
		return (E) this.getNth(index).data;   
	}

	/**
	 * This method adds an element with the given data
	 * at the given index. 
	 * 
	 * @param index the index to add an element
	 * @param data the data to add in the linked list
	 */
	@Override
	public void add(int index, E data) {
		/* Add your implementation here */
		if (data == null) throw new NullPointerException(NULL_ERROR);
		if (index < 0 || index > this.size) 
			throw new IndexOutOfBoundsException(INDEX_ERROR);

		Node nodeBefore = this.head;
		Node nodeAfter;
		if (this.size == 0) {
			nodeBefore = this.head;
			nodeAfter = this.tail;
		}
		else {
			for (int i = 0; i < index; i++) {
				nodeBefore = nodeBefore.getNext();
			}
		 	nodeAfter = nodeBefore.getNext();
		}
		
		Node newNode = new Node(data); 
		
		nodeBefore.setNext(newNode);
		nodeAfter.setPrev(newNode);

		newNode.setNext(nodeAfter);
		newNode.setPrev(nodeBefore);

		this.size++;
	}

	/**
	 * This method adds a node at the end in the list and would always
	 * returns true. 
	 * 
	 * @param data the data in the node added. 
	 * @return true as default
	 */
	public boolean add(E data) {
		if (data == null) throw new NullPointerException(NULL_ERROR);

		Node nodeBefore = this.tail.getPrev();
		
		Node newNode = new Node(data); 
		newNode.next = this.tail;
		newNode.setPrev(nodeBefore);

		nodeBefore.setNext(newNode);
		this.tail.setPrev(newNode);

		this.size++;
		return true;  
	}

	/**
	 * This method sets the element at the given 
	 * index and returns the element at the orginal index. 
	 * 
	 * @param index the index to set the element
	 * @param data the data to set the element
	 */
	public E set(int index, E data) {
		if (data == null) throw new NullPointerException(NULL_ERROR);
		if (index < 0 || index >= this.size) 
			throw new IndexOutOfBoundsException(INDEX_ERROR);
		
		E dataReturned = this.getNth(index).data;

		this.getNth(index).setElement(data);
		return dataReturned;  
	}

	/**
	 * This method removes the data in the given index
	 * and returns the data previously stored in the index. 
	 * 
	 * @param index the index to remove the element
	 * @return the data previously stored in the index
	 */
	public E remove(int index) {
		if (index < 0 || index >= this.size) 
			throw new IndexOutOfBoundsException(INDEX_ERROR);
		
		E dataReturned = this.getNth(index).data;

		Node nodeBefore = this.getNth(index).getPrev();
		Node nodeAfter = this.getNth(index).getNext();
		nodeBefore.setNext(nodeAfter);
		nodeAfter.setPrev(nodeBefore);

		this.size--;
		return dataReturned;  
	}

	/**
	 * This method clears all the data in the linked list. 
	 */
	public void clear() {
		/* Add your implementation here */
		this.head.setNext(this.tail);
		this.tail.setPrev(this.head);

		this.size = 0;
	}

	/**
	 * This method determins if the list is empty. 
	 * 
	 * @return true if the list is empty, vice versa
	 */
	public boolean isEmpty() {
		boolean bReturned = false;
		if (this.size == 0) bReturned = true;
		return bReturned;   
	}

	/**
	 * This method returns the elemnt at the given index
	 * @param index the index to return the element at
	 * @return the element at the given index
	 */
	protected Node getNth(int index) {
		if (index < 0 || index >= this.size)
			throw new IndexOutOfBoundsException(INDEX_ERROR);
		Node nodeReturned = this.head; 

		for (int i = 0; i <= index; i++) {
			nodeReturned = nodeReturned.getNext();
		}
		return nodeReturned;   
	}

	/**
	 * This method returns new MyListIterator object.
	 * 
	 * @return a new MyListIterator object
	 */
	public Iterator<E> iterator() {
		return new MyListIterator();  
	}

	/**
	 * This method returns new MyListIterator object.
	 * 
	 * @return a new MyListIterator object
	 */
	public ListIterator<E> listIterator() {
		return new MyListIterator();  
	}

}
