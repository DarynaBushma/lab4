package task2;

import java.util.Collections;
import java.util.List;

/**
 * A ConcreteStrategy that implements the Selection Sort algorithm.
 * @param <T> The type of data to be sorted, which must be comparable.
 */
public class SelectionSortStrategy<T extends Comparable<T>> implements SortStrategy<T> {
    /**
     * {@inheritDoc}
     * This implementation uses the Selection Sort algorithm.
     */
    @Override
    public void sort(List<T> data, boolean ascending) {
        int n = data.size();
        for (int i = 0; i < n - 1; i++) {
            int targetIndex = i;
            for (int j = i + 1; j < n; j++) {
                int comparison = data.get(j).compareTo(data.get(targetIndex));
                boolean shouldUpdate = ascending ? comparison < 0 : comparison > 0;
                if (shouldUpdate) {
                    targetIndex = j;
                }
            }
            Collections.swap(data, i, targetIndex);
        }
    }
}