package sorteddata.avltree;

import java.util.Comparator;
import java.util.Iterator;

/**
 * AVLIterator defines a way of searching through an AVLTree given by a particular comparator
 * to find a particular number of elements in a particular direction
 * NOTE: This class has not yet been implemented! We'll implement it shortly
 * as soon as we need its functionality.
 * @param <T> the element type
 */
public class AVLIterator<T> implements Iterator<T> {

    public AVLIterator(T begin, AVLNode<T> root, Comparator<T> comparator, int count, boolean backwards) {
        throw new UnsupportedOperationException("AVLIterator is not yet implemented.");
    }
    @Override
    public boolean hasNext() {
        throw new UnsupportedOperationException("AVLIterator is not yet implemented.");
    }

    @Override
    public T next() {
        throw new UnsupportedOperationException("AVLIterator is not yet implemented.");
    }
}