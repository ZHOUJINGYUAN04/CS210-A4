/**
 * The ordered list of elements indexed from 0.
 *
 * @param <T> the element type
 */
public interface ListADT<T> {

    /**
     * Returns the number of elements.
     *
     * @return the size of the list
     */
    int size();

    /**
     * Tests whether the list is empty or not.
     *
     * @return true if empty
     */
    boolean isEmpty();

    /**
     * Returns the element at a specific index.
     *
     * @param index the element index (0-based)
     * @return the element at index
     * @throws IndexOutOfBoundsException if index is invalid
     */
    T get(int index);

    /**
     * Replaces the element at a specific index.
     *
     * @param index the element index
     * @param element the new element
     * @return the previous element at index
     * @throws IndexOutOfBoundsException if index is invalid
     */
    T set(int index, T element);

    /**
     * Inserts an element at a specific index.
     *
     * @param index the insertion index
     * @param element the element to add
     * @throws IndexOutOfBoundsException if index is invalid
     */
    void add(int index, T element);

    /**
     * Removes and returns the element at a specific index.
     *
     * @param index the element index
     * @return the removed element
     * @throws IndexOutOfBoundsException if index is invalid
     */
    T remove(int index);
}


