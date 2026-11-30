package net.fallenshadow.util.enums;

/**
 * Represents the three axis in R3.
 * <p>
 * Axis are used to determine the axis of rotation for elements in block models.
 * @author DarkLink316 (FallenShadow)
 * @version 1.0
 * @since 2026.11.30
 */
public enum Axis {

    /** The x-axis. */
    X,

    /** The y-axis. */
    Y,

    /** The z-axis. */
    Z;

    /**
     * Returns the value of the axis as a lowercase string.
     * @return The axis as a lowercase string,
     */
    @Override
    public String toString() {
        return super.toString().toLowerCase();
    }
}
