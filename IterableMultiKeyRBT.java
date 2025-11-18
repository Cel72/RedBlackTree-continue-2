import java.util.Collections;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Stack;
public class IterableMultiKeyRBT<T extends Comparable<T>> extends RedBlackTree<KeyListInterface<T>>
        implements IterableMultiKeySortedCollectionInterface<T> {
    // declare starting point
    private Comparable<T> iterationStartPoint;
    // declare a num of keys stored in the tree
    private int numberOfKeys = 0;
    // declare constructor
    public IterableMultiKeyRBT() {
        super();
        this.iterationStartPoint = null;
        this.numberOfKeys = 0;
    }
    
    /**
     * Inserts value into tree that can store multiple objects per key by keeping
     * lists of objects in each node of the tree.
     * @param key object to insert
     * @return true if a new node was inserted, false if the key was added into an existing node
     */
    public boolean insertSingleKey(T key) {
        if (key == null) {
            throw new IllegalArgumentException("Key cannot be null");
        }
        //System.out.println("Attempting to insert: " + key);

        // Check if there is a keyList with the current key
        KeyList<T> potentialKeyList = new KeyList<>(key);
        Node<KeyListInterface<T>> existingNode = this.findNode(potentialKeyList);

        // If the node with the key exists
        if (existingNode != null) {
            // Check if the key already exists in the KeyList of the node
            if (existingNode.data.containsKey(key)) {
                // Key already exists in the tree
                return false;
            }

            // Add the key to the existing KeyList
            existingNode.data.addKey(key);
           // System.out.println("Successfully inserted to the exsting: " + key);
            numberOfKeys++;
            // no new node was created, but key is inserted
            return false;
        } else {
            // Create a new KeyList and insert it into the tree.
            this.insert(potentialKeyList);
            //System.out.println("Successfully inserted to new List: " + key);
            numberOfKeys++;
            // new node is created
            return true;
        }
    }

    /**
     * @return the number of values in the tree.
     */
    public int numKeys() {
        // return the number of keys in the tree
        return numberOfKeys;
    }

    /**
     * Provides an in-order iterator over the tree's keys, starting from the set start point (if provided).
     *
     * @return Iterator<T> Iterates over keys in ascending order, including duplicates.
     */
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            private Stack<Node<KeyListInterface<T>>> nodeStack = getStartStack();
            private Iterator<T> currentListIterator;

            {
                if (!nodeStack.isEmpty()) {
                    currentListIterator = nodeStack.peek().data.iterator();
                } else {
                    currentListIterator = Collections.emptyIterator();
                }
            }

            @Override
            public boolean hasNext() {
                while (!currentListIterator.hasNext() && !nodeStack.isEmpty()) {
                    Node<KeyListInterface<T>> currentNode = nodeStack.pop();

                    if (currentNode.down[1] != null) {
                        currentNode = currentNode.down[1]; // Move to the right child

                        // Push the current node and all its left descendants onto the stack
                        while (currentNode != null) {
                            nodeStack.push(currentNode);
                            currentNode = currentNode.down[0];
                        }
                    }

                    if (!nodeStack.isEmpty()) {
                        currentListIterator = nodeStack.peek().data.iterator();
                    }
                }

                boolean hasNextValue = currentListIterator.hasNext();
                if (!hasNextValue) {
                    // Clear the start point after completing iteration
                    clearIterationStartPoint();
                }
                return hasNextValue;
            }

            @Override
            public T next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                return currentListIterator.next();
            }
        };
    }


    /**
     * Helper method for iterator only to visit the nodes that are equal to or greater
     * than the start point
     *
     */
    protected Stack<Node<KeyListInterface<T>>> getStartStack() {
        Stack<Node<KeyListInterface<T>>> stack = new Stack<>();
        Node<KeyListInterface<T>> current = root;

        while (current != null) {
            // no iteration start point is set
            if (iterationStartPoint == null || iterationStartPoint.compareTo(current.data.iterator().next()) <= 0) {
                //  initialize stack with the nodes on the path from the root
                stack.push(current);
                current = current.down[0];
            } else {
                // iteration start point is set with keys equal to or larger than the start point
                current = current.down[1];
            }
        }
        return stack;
    }


    /**
     * Sets the starting point for iterations. Future iterations will start at the
     * starting point or the key closest to it in the tree. This setting is remembered
     * until it is reset. Passing in null disables the starting point.
     * @param startPoint the start point to set for iterations
     */
    public void setIterationStartPoint(Comparable<T> startPoint) {
        this.iterationStartPoint = startPoint;
    }
    /**
     * Remove all the node from the list
     *
     */
    @Override
    public void clear() {
        super.clear();
        this.numberOfKeys = 0;
    }
    public void clearIterationStartPoint() {
        this.iterationStartPoint = null;
    }

}
