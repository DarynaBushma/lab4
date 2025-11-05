package task2;

import java.util.Collections;
import java.util.List;

/**
 * A ConcreteStrategy that implements the Bubble Sort algorithm.
 * @param <T> The type of data to be sorted, which must be comparable.
 */
public class BubbleSortStrategy<T extends Comparable<T>> implements SortStrategy<T> {
    /**
     * {@inheritDoc}
     * This implementation uses the Bubble Sort algorithm.
     */
    @Override
    public void sort(List<T> data, boolean ascending) {
        int n = data.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                int comparison = data.get(j).compareTo(data.get(j + 1));
                boolean shouldSwap = ascending ? comparison > 0 : comparison < 0;
                if (shouldSwap) {
                    Collections.swap(data, j, j + 1);
                }
            }
        }
    }
}