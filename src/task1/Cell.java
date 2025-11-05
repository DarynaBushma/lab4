package task1;

/**
 * The Colleague class. Represents a single cell on the game field.
 * Each cell has a state and a reference to the mediator.
 */
public class Cell {
    /** The current state of the cell. */
    private CellState state;
    /** The mediator used for communication with other cells. */
    private final GameMediator mediator;

    /**
     * Constructs a new Cell.
     * @param mediator The game field mediator.
     */
    public Cell(GameMediator mediator) {
        this.mediator = mediator;
        this.state = CellState.EMPTY; // Default state
    }

    /**
     * Gets the current state of the cell.
     * @return The current CellState.
     */
    public CellState getState() {
        return state;
    }

    /**
     * Sets a new state for the cell and notifies the mediator.
     * @param newState The new CellState to set.
     */
    public void setState(CellState newState) {
        this.state = newState;
        mediator.notify(this, "state_changed");
    }

    /**
     * Returns a string representation of the cell's state.
     * @return Formatted string for display.
     */
    @Override
    public String toString() {
        return String.format("%-10s", state);
    }
}