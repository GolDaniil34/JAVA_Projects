/**
 * Represents a list of elements.
 * @param <E> type of elements in the list.
 */
public interface CustomList<E> extends Iterable<E> {
    /**
     * Adds an element to the list.
     * @param element an element that is added to the list.
     * @throws NullPointerException if element is null.
     */
    void add(E element);

    /**
     * Returns a list element by its index.
     * @param index index of the returned element.
     * @return the element at the specified index.
     * @throws IndexOutOfBoundsException if the index is out of bounds.
     */
    E get(int index);

    /**
     * Returns the element at the specified index and removes it from the list.
     * @param index index of the element to be returned and removed from the list.
     * @return the removed element.
     * @throws IndexOutOfBoundsException if the index is out of bounds.
     */
    E remove(int index);

    /**
     * Returns the number of elements in the list.
     * @return number of elements in the list.
     */
    int size();

    /**
     * Returns true if the list is empty, otherwise false.
     * @return true if the list is empty, otherwise false.
     */
    boolean isEmpty();
}
