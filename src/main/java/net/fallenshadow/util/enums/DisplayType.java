package net.fallenshadow.util.enums;

/**
 * Represents the display types for models.
 * <p>
 * Display types are used to determine the display component.
 * @author DarkLink316 (FallenShadow)
 * @version 1.0
 * @since 2026.11.30
 */
public enum DisplayType {

    /** The thirdperson_righthand view. */
    THIRDPERSON_RIGHTHAND,

    /** The thirdperson_lefthand view. */
    THIRDPERSON_LEFTHAND,

    /** The firstperson_righthand view. */
    FIRSTPERSON_RIGHTHAND,

    /** The firstperson_righthand view. */
    FIRSTPERSON_LEFTHAND,

    /** The GUI view. */
    GUI,

    /** The head view. */
    HEAD,

    /** The ground view. */
    GROUND,

    /** The item frame view. */
    FIXED,

    /** The shelf view. */
    ON_SHELF;

    /**
     * Returns the value of the display type as a lowercase string.
     * @return The display type as a lowercase string,
     */
    @Override
    public String toString() {
        return super.toString().toLowerCase();
    }
}
