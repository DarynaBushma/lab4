package task1;

/**
 * Enum defining the possible states of a cell on the game field.
 */
public enum CellState {
    /** An empty space. */
    EMPTY,
    /** An obstacle that cannot be passed. */
    OBSTACLE,
    /** The player character. */
    PLAYER,
    /** A bonus item. */
    BONUS,
    /** A trap. */
    TRAP
}