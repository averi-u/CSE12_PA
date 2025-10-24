/**
 * This file intends to simulate the abstract data
 * structure of binary search tree. It simply contains
 * a class of MyBST and an innerclass of MyBSTNode.
 *
 * NAME: Averi Yu or Zhizhen Yu
 * EMAIL: zhy008@ucsd.edu
 * REFERENCES: CSE 12 Lecture
 */

import java.util.ArrayList;

/**
 * This class simulates the abstract data structure of
 * binary search tree. It contains basic methods that
 * a binary search tree should have.
 *
 * Instance variables:
 * root - the root of the BST
 * size - the size of the BST
 */
public class MyBST<K extends Comparable<K>, V> {

    /**Instance variables*/
    MyBSTNode<K, V> root;
    int size;

    /**
     * This constructor initializes the BST  to a null root
     * and a size of zero.
     */
    public MyBST() {
        this.root = null;
        this.size = 0;
    }

    /**
     * This method return a successor of the node passed in.
     *
     * @param node the node to have a successor
     * @return the successor of the node
     */
    protected MyBSTNode<K, V> successor(MyBSTNode<K, V> node) {
        if(node == null) return null;
        return node.successor();
    }

    /**
     * This method returns the size of the binary search tree.
     *
     * @return the size of the binary tree
     */
    public int size() {
        return this.size;
    }

    /**
     * This method inserts a new node containing the arguments
     * key and value into the binary search tree
     * according to the binary search tree properties.
     *
     * @param key the key for the node to insert
     * @param value the value for the node to insert
     * @return the value replaced by the new value
     */
    public V insert(K key, V value) {
        if (key == null)
            throw new NullPointerException();

        if (this.size() == 0) {
            //insert a root if size is zero
            this.root = new MyBSTNode<>(key, value, null);
            this.size++;
            return null; //return null if there is not a replacement
        }
        else {
            MyBSTNode<K, V> curr = this.root;

            while(true) {
                if (curr.getKey().compareTo(key) > 0) {

                    if (curr.getLeft() == null) { //insert a new leaf node
                        MyBSTNode<K, V> newNode
                                = new MyBSTNode<>(key, value, curr);
                         curr.setLeft(newNode);
                        this.size++;
                        return null;
                    }
                    curr = curr.getLeft();
                }
                else if (curr.getKey().compareTo(key) < 0) {

                    if (curr.getRight() == null) { //insert a new leaf node
                        MyBSTNode<K, V> newNode
                                = new MyBSTNode<>(key, value, curr);
                        curr.setRight(newNode);
                        this.size++;
                        return null;
                    }
                    curr = curr.getRight();
                }
                else if (curr != null && curr.getKey().compareTo(key) == 0) {
                    //insert with replace the value with the same key
                    V valueR = curr.getValue();
                    curr.setValue(value);
                    this.size++;
                    return valueR;
                }
            }
        }

    }

    /**
     * This method searches for a node with key equal
     * to key and return the value associated with that node.
     *
     * @param key the key for the node to search for
     * @return the value of the node that is search for
     */
    public V search(K key) {
        if (key == null) return null;

        if (this.size() == 0) {
            return null;
        }
        else {
            MyBSTNode<K, V> curr = this.root;

            while(true) {
                if (curr.getKey().compareTo(key) == 0){
                    return curr.getValue();
                }
                //if the curr node's key is bigger than the key passed in
                else if (curr.getKey().compareTo(key) > 0) {
                    curr = curr.getLeft();
                    if (curr == null) { //if not found
                        return null;
                    }
                }
                //if the curr node's key is smaller than the key passed in
                else if (curr.getKey().compareTo(key) < 0) {
                    curr = curr.getRight();
                    if (curr == null) { //if not found
                        return null;
                    }
                }
            }
        }

    }

    /**
     * This method dereferences the node passed from its parent.
     *
     * @param nodeRemoved the node that would be removed
     */
    private void unsetParent(MyBSTNode<K, V> nodeRemoved,
                                    MyBSTNode<K, V> newChild) {
        if(nodeRemoved == null) throw new NullPointerException();
        //update its parent's child reference
        if (nodeRemoved.getParent() != null
                && nodeRemoved.getParent().getLeft() == nodeRemoved)
            //if the node is a left child
            nodeRemoved.getParent().setLeft(newChild);
        else if (nodeRemoved.getParent() != null
                    && nodeRemoved.getParent().getRight() == nodeRemoved)
            nodeRemoved.getParent().setRight(newChild);

        //update its parent reference
        nodeRemoved.setParent(null);
    }

    /**
     * This method removes the node with key equal to key
     * and return the value associated with that node.
     * All references should be fixed.
     *
     * @param key the key of the node to remove
     * @return the value of the node removed
     */
    public V remove(K key) {
        if (key == null || this.size() == 0) return null;

        MyBSTNode<K, V> nodeRemoved = this.root;

        while(true) { //search for the element
            if (nodeRemoved.getKey().compareTo(key) == 0) {
                break; //if found
            }

            else if (nodeRemoved.getKey().compareTo(key) > 0) {
                nodeRemoved = nodeRemoved.getLeft();
                if (nodeRemoved == null) { //if not found
                    return null;
                }
            }
            else {
//            else if (nodeRemoved.getKey().compareTo(key) < 0) {
                nodeRemoved = nodeRemoved.getRight();
                if (nodeRemoved == null) { //if not found
                    return null;
                }
            }
        }

        V value = nodeRemoved.getValue();
        MyBSTNode<K, V> rootChild = this.root;

        //if the node is a leaf
        if (nodeRemoved.getLeft() == null
                && nodeRemoved.getRight() == null) {
            //dereference the nodeRemoved from its parent
            unsetParent(nodeRemoved, null);
            nodeRemoved.setRight(null);
        }
        //if the node has a single left child
        else if (nodeRemoved.getRight() == null) {
            rootChild = nodeRemoved.getLeft();
            //update its child reference
            nodeRemoved.getLeft().setParent(nodeRemoved.getParent());
            //update its parent reference
            unsetParent(nodeRemoved, nodeRemoved.getLeft());
            nodeRemoved.setLeft(null);

            if(nodeRemoved == this.root) this.root = rootChild;
        }
        //if the node has a single right child
        else if (nodeRemoved.getLeft() == null) {
            rootChild = nodeRemoved.getRight();
            //update its child reference
            nodeRemoved.getRight().setParent(nodeRemoved.getParent());
            //update its parent reference
            unsetParent(nodeRemoved, nodeRemoved.getRight());

            if(nodeRemoved == this.root) this.root = rootChild;
        }
        //if the node has two children
        else {
            //replace the data with its successor
            MyBSTNode<K, V> successor = this.successor(nodeRemoved);
            nodeRemoved.setValue(successor.getValue());
            nodeRemoved.setKey(successor.getKey());

//            V valueSuc = remove(successor.getKey());
            if(successor.getRight() != null) {
                //update its child reference
                successor.getRight().setParent(successor.getParent());
                //update its parent reference
                unsetParent(successor, successor.getRight());
            }else {
                //dereference the nodeRemoved from its parent
                unsetParent(successor, null);
            }
        }

        this.size--;
        if(this.size() == 0) this.root = null;
        return value;

    }

    /**
     * This method makes an inorder traversal of the
     * binary search tree and adds each node to the end
     * of an arraylist when traverse.
     *
     * @return an arraylist with all the nodes
     */
    public ArrayList<MyBSTNode<K, V>> inorder() {
        ArrayList<MyBSTNode<K, V>> arrTree
                        = new ArrayList<MyBSTNode<K, V>>();
        if (this.size() == 0) return arrTree;

        //initialize the curr node to iterate
        MyBSTNode<K, V> curr = this.root;

        //To get the min node
        while(curr.getLeft() != null) {
                curr = curr.getLeft();
        }
        arrTree.add(curr);

        //keep adding the next node with key bigger than
        // itself using successor
        MyBSTNode<K, V> successor = this.successor(curr);
        while (successor != null) {
            arrTree.add(successor);
            successor = successor.successor();
        }

        return arrTree;
    }


    /**
     * This class simulates a binary search tree node.
     * It contains basic methods that a node should have.
     *
     * Instance variables:
     * key - the key to sort nodes
     * value - the data stored by this MyBSTNode
     * parent - this BSTNode stores a reference to the parent node
     * left - this BSTNode stores a reference to its left child
     * right - this BSTNode stores a reference to its right child
     */
    static class MyBSTNode<K, V> {
        /**Instance variables*/
        K key;
        V value;
        MyBSTNode<K, V> parent;
        MyBSTNode<K, V> left;
        MyBSTNode<K, V> right;

        /**
         * This constructor initializes the BST node with
         * the parameter key, value, and parent and initializes
         * the left and right child to null.
         *
         * @param key the key to initialize to
         * @param value the value to initialize to
         * @param parent the parent to initialize to
         */
        public MyBSTNode(K key, V value, MyBSTNode<K, V> parent) {
            this.key = key;
            this.value = value;
            this.parent = parent;
            this.left = null;
            this.right = null;
        }

        /**
         * This is getter for the key instance variable.
         *
         * @return Instance variable key
         */
        public K getKey() {
            return this.key;
        }

        /**
         * This is a getter for the value instance variable.
         *
         * @return Instance variable value
         */
        public V getValue() {
            return this.value;
        }

        /**
         * This is a getter for the parent instance variable.
         *
         * @return Instance variable parent
         */
        public MyBSTNode<K, V> getParent() {
            return this.parent;
        }

        /**
         * This is a getter for the left instance variable.
         *
         * @return Instance variable left
         */
        public MyBSTNode<K, V> getLeft() {
            return this.left;
        }

        /**
         * This is a getter for the right instance variable.
         *
         * @return Instance variable right
         */
        public MyBSTNode<K, V> getRight() {
            return this.right;
        }

        /**
         * This is a setter for the key instance variable.
         *
         * @param newKey the new key to set to
         */
        public void setKey(K newKey) {
            this.key = newKey;
        }

        /**
         * This is a setter for the value instance variable.
         *
         * @param newValue the new value to set to
         */
        public void setValue(V newValue) {
            this.value = newValue;
        }

        /**
         * This is a setter for the parent instance variable.
         *
         * @param newParent the new parent to set to
         */
        public void setParent(MyBSTNode<K, V> newParent) {
            this.parent = newParent;
        }

        /**
         * This is a setter for the left instance variable.
         *
         * @param newLeft the new left child to set to
         */
        public void setLeft(MyBSTNode<K, V> newLeft) {
            this.left = newLeft;
        }

        /**
         * This is a setter for the right instance variable.
         *
         * @param newRight the new right child to set to
         */
        public void setRight(MyBSTNode<K, V> newRight) {
            this.right = newRight;
        }

        /**
         * This method returns a successor of the node.
         *
         * @return the successor of the node
         */
        public MyBSTNode<K, V> successor() {
            //initialize the curr node for iterating
            MyBSTNode<K, V> curr = this;

            //if there does not exist a successor
            while(curr.getParent() != null)
                curr = curr.getParent();
            MyBSTNode<K, V> possibleRightMostChild = curr;
            while(possibleRightMostChild.getRight() != null)
                possibleRightMostChild = possibleRightMostChild.getRight();
            if (possibleRightMostChild == this)
                return null;

            //initialize the successor
            MyBSTNode<K, V> successor = this;
            curr = this;

            if (this.getRight() == null) {
                do {
                    if (curr.getParent().getRight() == curr) {
                        //if the current node is a right child
                        curr = curr.getParent();
                    }
                    else {//if the current node is a left child
                        successor = curr.getParent();
                        break;
                    }
                } while(curr.getParent() != null);
            }
            else { //if the node has a right subtree
                curr = this.getRight();
                successor = curr;

                while (curr.getLeft() != null) {
                //To get the left most child if there is any
                    curr = curr.getLeft();
                }
                successor = curr;
            }

            return successor;
        }
    }
}
