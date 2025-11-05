package task2;

import java.util.ArrayList;
import java.util.List;

/**
 * The Context class.
 * Stores data and uses a Strategy object to perform an operation (sorting).
 * @param <T> The type of data stored, which must be comparable.
 */
public class GenericContainer<T extends Comparable<T>> {
    /** The list of elements stored in the container. */
    private final List<T> elements = new ArrayList<>();
    /** The current sorting strategy. */
    private SortStrategy<T> strategy;

    /**
     * Sets the sorting strategy to be used by the container.
     * @param strategy The SortStrategy implementation to use.
     */
    public void setSortStrategy(SortStrategy<T> strategy) {
        this.strategy = strategy;
    }

    /**
     * Adds an element to the container.
     * @param element The element to add.
     */
    public void add(T element) {
        elements.add(element);
    }

    /**
     * Sorts the elements in the container using the currently set strategy.
     * @param ascending true for ascending order, false for descending order.
     */
    public void sort(boolean ascending) {
        if (strategy == null) {
            System.out.println("Error: Sort strategy is not set!");
            return;
        }
        System.out.printf("Executing sort with strategy: %s\n", strategy.getClass().getSimpleName());
        strategy.sort(elements, ascending);
    }

    /**
     * Prints the contents of the container to the console.
     */
    public void print() {
        System.out.println("Container contents: " + elements);
    }
}