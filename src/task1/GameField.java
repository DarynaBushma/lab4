package task1;

/**
 * The ConcreteMediator class.
 * Manages the game field and the interaction logic between cells.
 */
public class GameField implements GameMediator {
    /** A 2D array representing the grid of cells. */
    private final Cell[][] cells;
    /** The number of rows in the game field. */
    private final int rows;
    /** The number of columns in the game field. */
    private final int cols;

    /**
     * Constructs a new GameField.
     * @param rows The number of rows for the field.
     * @param cols The number of columns for the field.
     */
    public GameField(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        this.cells = new Cell[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                cells[i][j] = new Cell(this);
            }
        }
    }

    /**
     * Retrieves a cell at the specified coordinates.
     * @param row The row of the cell.
     * @param col The column of the cell.
     * @return The Cell object, or null if coordinates are out of bounds.
     */
    public Cell getCell(int row, int col) {
        if (row >= 0 && row < rows && col >= 0 && col < cols) {
            return cells[row][col];
        }
        return null;
    }

    /**
     * Implements the centralized game logic. This method is called by cells to report events.
     * The business logic is stubbed out with console output.
     * @param cell The cell that triggered the event.
     * @param event A string describing the event.
     */
    @Override
    public void notify(Cell cell, String event) {
        // Business logic stub for demonstration
        System.out.printf("MEDIATOR: Received notification from cell [%s]. Event: %s\n",
                cell.getState(), event);
    }

    /**
     * Displays the current state of the game field to the console.
     */
    public void displayField() {
        System.out.println("\n--- Game Field ---");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print(cells[i][j]);
            }
            System.out.println();
        }
        System.out.println("------------------\n");
    }
}