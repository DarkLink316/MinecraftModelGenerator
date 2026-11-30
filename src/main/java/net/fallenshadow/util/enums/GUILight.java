package net.fallenshadow.util.enums;

/**
 * Represents the types of shading for item models in the GUI.
 * <p>
 * GUI lights are used to determine the type of shading for the item models in the GUI.
 * @author DarkLink316 (FallenShadow)
 * @version 1.0
 * @since 2026.11.30
 */
public enum GUILight {

    /** Front shading. Used for flat items. */
    FRONT,

    /** Side shading. Used for block items. */
    SIDE;

    /**
     * Returns the value of the GUI light as a lowercase string.
     * @return The GUI light as a lowercase string,
     */
    @Override
    public String toString() {
        return super.toString().toLowerCase();
    }
}
