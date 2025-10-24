/**
 * This file intends to simulate a node iterator
 * in the binary search tree. It contains a MyBSTEC
 * class and a few innerclasses. Moreover, it can
 * perform basic operations that a node iterator
 * in a binary search tree has.
 *
 * NAME: Averi Yu or Zhizhen Yu
 * EMAIL: zhy008@ucsd.edu
 * REFERENCES: CSE 12 Lecture
 */
import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * This class simulates a node iterator in a
 * binary search tree. It contains basic methods
 * that a node iterator should have.
 *
 * Instance variables: none
 */
public class MyBSTEC <K extends Comparable<K>, V> extends MyBST<K, V>{
    /**
     * This is a getter for a MyBSTKeyIterator that
     * starts at the node in this tree with the smallest key.
     *
     * @return a MyBSTKeyIterator
     */
    public MyBSTKeyIterator getKeyIterator() {
        if(this.root == null) //if MyBSTKeyIterator does not have
            //a node to iterate to
            return new MyBSTKeyIterator(null);
        return new MyBSTKeyIterator(this.inorder().get(0));
    }

    /**
     * This  is a getter for a MyBSTValueIterator that
     * starts at the node in this tree with the smallest key.
     *
     * @return a MyBSTValueIterator
     */
    public MyBSTValueIterator getValueIterator() {
        if(this.root == null) //if MyBSTKeyIterator does not have
            //a node to iterate to
            return new MyBSTValueIterator(null);
        return new MyBSTValueIterator(this.inorder().get(0));
    }

    /**
     * This class simulates a node iterator in a
     * binary serach tree. It contains basic methods
     * that a node iterator should have when in
     * binary search tree.
     *
     * Instance variables:
     * next - the next node to iterate to
     * lastVisited - the most recent node visited
     */
    abstract class MyBSTNodeIterator<T> implements Iterator<T> {
        /**Instance variables*/
        MyBSTNode<K, V> next; //if no next node, next would be null
        MyBSTNode<K, V> lastVisited;

        /**
         * This constructor initializes the
         * node iterator with a first node to be the node
         * to iterate.
         *
         * @param first the first node to iterate
         */
        MyBSTNodeIterator(MyBSTNode<K, V> first) {
            this.next = first; //first could be null
            this.lastVisited = null;
        }

        /**
         * This method checks if the node iterator has
         * or does not have the next node to iterate.
         *
         * @return true if the iterator has a next node, vice versa
         */
        public boolean hasNext() {
            if(MyBSTEC.this.size() == 0 || this.next == null)
                return false;
            else return true;
        }

        /**
         * This method advances our iterator to the next
         * node and returns the node we advanced to.
         *
         * @return the node advanced to
         */
        public MyBSTNode<K, V> nextNode() {
            if(this.next == null)
                throw new NoSuchElementException();

            this.lastVisited = this.next;
            //update the next node to be the next node
            //with the smallest key greater than the current
            //key
            this.next = MyBSTEC.this.successor(this.next);

            return this.lastVisited; //the node we advanced to
        }

        /**
         * This method removes the current node of the
         * iterator from the BST.
         */
        public void remove() {
            if(this.lastVisited == null)
                throw new IllegalStateException();

            boolean hasTwoChildren = false;
            if (this.lastVisited.getLeft() != null
                    && this.lastVisited.getRight() != null) {
                hasTwoChildren = true;
            }

            if (this.next != null) {
                MyBSTEC.this.remove(this.lastVisited.getKey());
            }
            if (hasTwoChildren) this.next = this.lastVisited;
            this.lastVisited = null;
        }
    }

    /**
     * This class simulates a node key iterator in a
     * binary search tree. It contains basic methods
     * that a node key iterator in a binary search tree
     * should have.
     */
    class MyBSTKeyIterator extends MyBSTNodeIterator<K> {
        /**
         * This constructor initializes the key iterator
         * with a first node to iterate to.
         *
         * @param first the first node to ierate to
         */
        MyBSTKeyIterator(MyBSTNode<K, V> first) {
            super(first);
        }

        /**
         * This method returns the next node's key.
         *
         * @return the next node's key
         */
        public K next() {
            return this.nextNode().getKey();
            //the next node's key
        }
    }

    /**
     * This class simulates a node value iterator in a
     * binary search tree. It contains a basic method that
     * a node value iterator should have.
     */
    class MyBSTValueIterator extends MyBSTNodeIterator<V> {
        /**
         * This constructor initializes the value iterator
         * with a first node to iterate to.
         *
         * @param first the first node to ierate to
         */
        MyBSTValueIterator(MyBSTNode<K, V> first) {
            super(first);
        }

        /**
         * This method returns the next node's value.
         *
         * @return the next node's value
         */
        public V next() {
            return this.nextNode().getValue();
        }
    }
}
