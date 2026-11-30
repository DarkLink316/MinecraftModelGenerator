package net.fallenshadow.util.model.element.rotation;

/**
 * Handles the rotation data for block elements.
 * @author DarkLink316 (FallenShadow)
 * @version 1.0
 * @since 2026.11.30
 */
public final class BlockRotation extends Rotation {

    /** The rotation around the x-axis. Ignored if axis and angle are defined. */
    private Float x;

    /** The rotation around the y-axis. Ignored if axis and angle are defined. */
    private Float y;

    /** The rotation around the z-axis. Ignored if axis and angle are defined. */
    private Float z;

    /**
     * Creates a new block rotation and defaults all rotation values to 0.
     * @see Rotation
     */
    public BlockRotation() {
        super();
        setX(0.0f);
        setY(0.0f);
        setZ(0.0f);
    }

    /**
     * Gets the rotation around the x-axis.
     * @return The rotation around the x-axis
     * @see BlockRotation#x
     */
    public Float getX() {
        return this.x;
    }

    /**
     * Gets the rotation around the y-axis.
     * @return The rotation around the y-axis
     * @see BlockRotation#y
     */
    public Float getY() {
        return this.y;
    }

    /**
     * Gets the rotation around the z-axis.
     * @return The rotation around the z-axis
     * @see BlockRotation#z
     */
    public Float getZ() {
        return this.z;
    }

    /**
     * Determines if every value is null. Block rotations will never be null.
     * @return Whether all the values are null. Always returns false.
     */
    @Override
    public Boolean isNull() {
        // Returns false by default as the rotations around the
        // x, y, and z axis are always set when the object is instantiated.
        return false;
    }

    /**
     * Sets the rotation around the x-axis.
     * @param angle The rotation around the x-axis.
     * @see BlockRotation#x
     */
    public void setX(Float angle) {
        this.x = angle;
    }

    /**
     * Sets the rotation around the y-axis.
     * @param angle The rotation around the y-axis.
     * @see BlockRotation#y
     */
    public void setY(Float angle) {
        this.y = angle;
    }

    /**
     * Sets the rotation around the z-axis.
     * @param angle The rotation around the z-axis.
     * @see BlockRotation#z
     */
    public void setZ(Float angle) {
        this.z = angle;
    }
}
