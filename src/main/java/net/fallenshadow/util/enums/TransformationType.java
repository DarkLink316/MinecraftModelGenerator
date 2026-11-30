package net.fallenshadow.util.enums;

/**
 * Represents the types of transformations that can be applied to model elements and display subcomponents.
 * <p>
 * Transformation types are used to determine the transformations applies to model elements and display subcomponents,
 * @author DarkLink316 (FallenShadow)
 * @version 1.0
 * @since 2026.11.30
 */
public enum TransformationType {

    /** The translation transformation. */
    TRANSLATION,

    /** The rotation transformation. */
    ROTATION,

    /** The scale transformation. */
    SCALE;

    /**
     * Returns the value of the transformation type as a lowercase string.
     * @return The transformation type as a lowercase string,
     */
    @Override
    public String toString() {
        return super.toString().toLowerCase();
    }
}
