import task1.CellState;
import task1.GameField;
import task2.BubbleSortStrategy;
import task2.GenericContainer;
import task2.SelectionSortStrategy;
import task2.SortStrategy;

/**
 * Main class to demonstrate the Mediator and Strategy design patterns.
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("--- Task 1 ---");

        GameField gameField = new GameField(4, 4);

        gameField.getCell(0, 0).setState(CellState.PLAYER);
        gameField.getCell(1, 2).setState(CellState.OBSTACLE);
        gameField.getCell(2, 2).setState(CellState.BONUS);
        gameField.getCell(3, 1).setState(CellState.TRAP);

        System.out.println("Initial field state:");
        gameField.displayField();

        System.out.println("=== Simulating player move from [0,0] to [1,0] ===");
        gameField.getCell(0, 0).setState(CellState.EMPTY);
        gameField.getCell(1, 0).setState(CellState.PLAYER);

        System.out.println("\nFinal field state:");
        gameField.displayField();

        System.out.println("\n\n--- Task 2 ---");

        GenericContainer<Integer> numberContainer = new GenericContainer<>();
        numberContainer.add(5);
        numberContainer.add(1);
        numberContainer.add(9);
        numberContainer.add(3);

        GenericContainer<String> stringContainer = new GenericContainer<>();
        stringContainer.add("Java");
        stringContainer.add("Python");
        stringContainer.add("C++");
        stringContainer.add("Ada");

        SortStrategy<Integer> bubbleSortInt = new BubbleSortStrategy<>();
        SortStrategy<String> selectionSortStr = new SelectionSortStrategy<>();

        System.out.println("\n--- Working with number container ---");
        System.out.print("Initial state: ");
        numberContainer.print();

        numberContainer.setSortStrategy(bubbleSortInt);
        numberContainer.sort(true);
        System.out.print("After bubble sort (ascending): ");
        numberContainer.print();

        System.out.println("\n--- Working with string container ---");
        System.out.print("Initial state: ");
        stringContainer.print();

        stringContainer.setSortStrategy(selectionSortStr);
        stringContainer.sort(false);
        System.out.print("After selection sort (descending): ");
        stringContainer.print();

        stringContainer.setSortStrategy(new BubbleSortStrategy<>());
        stringContainer.sort(true);
        System.out.print("After bubble sort (ascending): ");
        stringContainer.print();
    }
}