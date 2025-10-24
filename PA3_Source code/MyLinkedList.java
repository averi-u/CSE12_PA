/** 
 * TODO: Add file header here 
 * Author:
 * Email: 
 * References: 
 */

import java.util.AbstractList;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/** 
 * TODO: Add class header here 
 */

public class MyLinkedList<E> extends AbstractList<E> {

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
	protected class MyListIterator implements ListIterator<E> {

		boolean forward;
		boolean canRemoveOrSet;
		Node left,right; // Cursor sits between these two nodes
		int idx; // Tracks current position. what next() would return

		/**
		 * TODO: Add method header here and for all methods below
		 */
		public MyListIterator() {
			/* Add your implementation here */			
		}

		@Override
		public void add(E e) {
			/* Add your implementation here */
		}

		@Override
		public boolean hasNext() {
			return false; // TODO
		}

		@Override
		public boolean hasPrevious() {
			return false; // TODO
		}

		@Override
		public E next()	{
			return (E) null;  // TODO
		}

		@Override
		public int nextIndex() {
			return 0; // TODO			
		}

		@Override
		public E previous() {
			return (E) null; // TODO
		}

		@Override
		public int previousIndex() {
			return 0;  // TODO
		}

		@Override
		public void remove() {
			/* Add your implementation here */	
		}

		@Override
		public void set(E e) {
			/* Add your implementation here */
		}
	}

	//  Implementation of the MyLinkedList Class
	/** Only 0-argument constructor is defined */
	public MyLinkedList() {
		/* Add your implementation here */
	}

	@Override
	public int size() {
		// need to implement the size method
		return 0; // TODO
	}

	@Override
	public E get(int index) {
		return (E) null;  // TODO
	}

	@Override
	public void add(int index, E data) {
		/* Add your implementation here */
	}

	public boolean add(E data) {
		return true; // TODO
	}

	public E set(int index, E data) {
		return (E) null; // TODO
	}

	public E remove(int index) {
		return (E) null; // TODO
	}

	public void clear() {
		/* Add your implementation here */
	}

	public boolean isEmpty() {
		return true;  // TODO
	}

	protected Node getNth(int index) {
		return (Node) null;  // TODO
	}

	public Iterator<E> iterator() {
		return null; // TODO
	}
	public ListIterator<E> listIterator() {
		return null; // TODO
	}

}
