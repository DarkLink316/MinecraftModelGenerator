package net.fallenshadow.util.model.element.rotation;

import net.fallenshadow.util.enums.Axis;
import net.fallenshadow.util.model.Float3;

/**
 * Handles all the rotation data for elements that is shared between block and item elements.
 * @author DarkLink316 (FallenShadow)
 * @version 1.0
 * @since 2026.11.30
 */
public abstract class Rotation {

    /** The origin of rotation. */
    private Float3 origin;

    /** The axis around which to rotate if angle is defined. */
    private Axis axis;

    /** The angle of rotation if the axis is defined. */
    private Float angle;

    /** Determines whether to scale the faces across the whole block. */
    private Boolean rescale;

    /**
     * Creates a new rotation.
     */
    public Rotation() {

    }

    /**
     * Gets the angle of rotation used if axis is defined.
     * @return The angle of rotation.
     * @see Rotation#angle
     */
    public Float getAngle() {
        return this.angle;
    }

    /**
     * Gets the axis around which to rotate if angle is defined.
     * @return The axis around which to rotate.
     * @see Rotation#axis
     */
    public Axis getAxis() {
        return this.axis;
    }

    /**
     * Gets the origin of rotation.
     * @return The origin of rotation.
     * @see Rotation#origin
     */
    public Float3 getOrigin() {
        return this.origin;
    }

    /**
     * Determines if every value is null.
     * @return Whether all the values are null.
     */
    public Boolean isNull() {
        return this.origin == null && this.axis == null && this.angle == null && this.rescale == null;
    }

    /**
     * Gets whether rescale is applied.
     * @return Whether rescale is applied.
     * @see Rotation#rescale
     */
    public Boolean isRescale() {
        return this.rescale;
    }

    /**
     * Sets the angle of rotation used if axis is defined.
     * @param angle The angle of rotation.
     * @see Rotation#angle
     */
    public void setAngle(Float angle) {
        this.angle = angle;
    }

    /**
     * Sets the axis around which to rotate if angle is defined.
     * @param axis The axis around which to rotate.
     * @see Rotation#axis
     */
    public void setAxis(Axis axis) {
        this.axis = axis;
    }

    /**
     * Sets the origin of rotation.
     * @param position The origin of rotation.
     * @see Rotation#origin
     */
    public void setOrigin(Float3 position) {
        this.origin = position;
    }

    /**
     * Sets whether rescale should be applied.
     * @param v Whether rescale should be applied.
     * @see Rotation#rescale
     */
    public void setRescale(Boolean v) {
        this.rescale = v;
    }
}
