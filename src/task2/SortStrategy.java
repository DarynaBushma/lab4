package task2;

import java.util.List;

/**
 * The Strategy interface.
 * Declares a method for sorting algorithms.
 * @param <T> The type of data to be sorted.
 */
public interface SortStrategy<T> {
    /**
     * Sorts a list of elements.
     * @param data The list of elements to sort.
     * @param ascending true for ascending order, false for descending order.
     */
    void sort(List<T> data, boolean ascending);
}