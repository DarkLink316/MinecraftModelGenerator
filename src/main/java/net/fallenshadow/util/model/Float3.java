package net.fallenshadow.util.model;

import java.util.List;

/**
 * Handles values for transformations.
 * @author DarkLink316 (FallenShadow)
 * @version 1.0
 * @since 2026.11.30
 */
public final class Float3 {

    /** The x, y, and, z values as (x, y, z) */
    private List<Float> position;

    /**
     * Creates a new Float3 with the specified values.
     * @param x The x-value.
     * @param y The y-value.
     * @param z The z-value.
     */
    public Float3(float x, float y, float z) {
        setPosition(List.of(x, y, z));
    }

    /**
     * Gets the position.
     * @return The position.
     * @see Float3#position
     */
    public List<Float> getPosition() {
        return this.position;
    }

    /**
     * Gets the x-value.
     * @return The x-value.
     */
    public float getX() {
        return this.position.get(0);
    }

    /**
     * Gets the y-value.
     * @return The y-value.
     */
    public float getY() {
        return this.position.get(1);
    }

    /**
     * Gets the z-value.
     * @return The z-value.
     */
    public float getZ() {
        return this.position.get(2);
    }

    /**
     * Sets the position.
     * @param position Sets the position.
     * @see Float3#position
     */
    public void setPosition(List<Float> position) {
        this.position = position;
    }

    /**
     * Sets the x-value.
     * @param x The x-value.
     */
    public void setX(float x) {
        this.position.set(0, x);
    }

    /**
     * Sets the y-value.
     * @param y The y-value.
     */
    public void setY(float y) {
        this.position.set(0, y);
    }

    /**
     * Sets the z-value.
     * @param z The z-value.
     */
    public void setZ(float z) {
        this.position.set(0, z);
    }

    /**
     * Returns the position as a string as [x, y, z]
     * @return The position as a string.
     */
    @Override
    public String toString() {
        return this.getPosition().toString();
    }
}
