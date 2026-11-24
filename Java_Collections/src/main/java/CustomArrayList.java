import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * An array-based implementation of the CustomList interface.
 * @param <E> type of elements in the list.
 */
public class CustomArrayList<E> implements CustomList<E> {
    private Object[] data;
    private int size;
    private int capacity;

    /**
     * Constructs an empty list with an initial capacity of 10 elements.
     */
    public CustomArrayList() {
        this.capacity = 10;
        this.size = 0;
        this.data = new Object[this.capacity];
    }

    /**
     * Adds an element to the list.
     * @param element an element that is added to the list.
     * @throws NullPointerException if element is null.
     */
    public void add(E element) {
        if (element == null) {
            throw new NullPointerException();
        }
        if (this.size == this.capacity) {
            this.capacity = (int) (this.capacity * 1.5);
            this.data = Arrays.copyOf(this.data, this.capacity);
        }
        this.data[size] =  element;
        this.size++;
    }

    /**
     * Returns a list element by its index.
     * @param index index of the returned element.
     * @return the element at the specified index.
     * @throws IndexOutOfBoundsException if the index is out of bounds.
     */
    public E get(int index) {
        if (index < 0 || index >= this.size) {
            throw new IndexOutOfBoundsException();
        }
        return (E) this.data[index];
    }

    /**
     * Returns the element at the specified index and removes it from the list.
     * @param index index of the element to be returned and removed from the list.
     * @return the removed element.
     * @throws IndexOutOfBoundsException if the index is out of bounds.
     */
    public E remove(int index) {
        E res = get(index);
        for (int i = index; i < this.size - 1; i++) {
            this.data[i] = this.data[i + 1];
        }
        this.size--;
        this.data[this.size] = null;
        return res;
    }

    /**
     * Returns the number of elements in the list.
     * @return number of elements in the list.
     */
    public int size() {
        return this.size;
    }

    /**
     * Returns true if the list is empty, otherwise false.
     * @return true if the list is empty, otherwise false.
     */
    public boolean isEmpty() {
        return this.size == 0;
    }

    /**
     * Returns an iterator for traversing the elements of the list.
     * @return an iterator over the elements in this list.
     */
    public Iterator<E> iterator() {
        return new Iterator<E>() {
            private int index = 0;

            /**
             * Returns true if there are still elements to iterate over in the list; otherwise, returns false.
             * @return true if there are still elements to iterate over in the list; otherwise, returns false.
             */
            @Override
            public boolean hasNext() {
                return index < size();
            }

            /**
             * Returns the next element of the list and advances the pointer.
             * @return the next element of the list.
             * @throws NoSuchElementException if there is no next element to traverse.
             */
            @Override
            public E next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                return get(index++);
            }
        };
    }
}
