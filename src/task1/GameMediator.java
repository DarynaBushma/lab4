package task1;

/**
 * The Mediator interface.
 * Defines a method for Colleagues (Cell) to communicate with the Mediator (GameField).
 */
public interface GameMediator {
    /**
     * Notifies the mediator about an event triggered by a cell.
     * @param cell The cell that triggered the event.
     * @param event A string describing the event.
     */
    void notify(Cell cell, String event);
}