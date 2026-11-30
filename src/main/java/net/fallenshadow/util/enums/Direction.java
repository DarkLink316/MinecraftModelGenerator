package net.fallenshadow.util.enums;

/**
 * Represents the directions of each face of an element.
 * <p>
 * Directions are used to determine faces and to determine the shade direction.
 * @author DarkLink316 (FallenShadow)
 * @version 1.0
 * @since 2026.11.30
 */
public enum Direction {

    /** The downward face. */
    DOWN,

    /** The upward face. */
    UP,

    /** The northward face. */
    NORTH,

    /** The southward face. */
    SOUTH,

    /** The westward face. */
    WEST,

    /** The eastward face. */
    EAST;

    /**
     * Returns the value of the direction as a lowercase string.
     * @return The direction as a lowercase string,
     */
    @Override
    public String toString() {
        return super.toString().toLowerCase();
    }
}
