package net.fallenshadow.util.model.element;

import net.fallenshadow.util.enums.Direction;
import net.fallenshadow.util.model.Face;
import net.fallenshadow.util.model.Float3;
import net.fallenshadow.util.model.element.rotation.Rotation;

import java.util.HashMap;

/**
 * Handles all the element data for elements that is shared between block and item elements.
 * @author DarkLink316 (FallenShadow)
 * @version 1.0
 * @since 2026.11.30
 */
public abstract class Element<T extends Rotation> {

    /** The negative corner of the element. */
    private Float3 from;

    /** The positive corner of the element. */
    private Float3 to;

    /** The rotation of the element. */
    private T rotation;

    /** Determines if shadows are rendered. */
    private Boolean shade;

    /**
     * Determines if the element should calculate its
     * static terrain cardinal shading as if it was
     * facing in the specified direction instead of
     * its actual orientation.
     */
    private Direction shadeDirectionOverride;

    /** The minimum light level the element can receive. */
    private Integer lightEmission;

    /** The faces of the element. */
    private final HashMap<Direction, Face> faces = new HashMap<>();

    /**
     * Creates a new element with a size and location determined by from and to.
     * @param from The negative corner of the element.
     * @param to The positive corner of the element.
     */
    public Element(Float3 from, Float3 to) {
        setFrom(from);
        setTo(to);
        setLightEmission(0);
    }

    /**
     * Adds the specified face to the element.
     * @param face The face to add to the element.
     */
    public void addFace(Direction face) {
        if (!this.faces.containsKey(face)) {
            this.faces.put(face, new Face());
        }
        else {
            System.out.println("Face of direction " + face + " already exists. Use getFace() to edit this " +
                               "face directly.");
        }
    }

    /**
     * Adds all the specified faces to the element.
     * @param faces The faces to add to the element.
     */
    public void addFaces(Direction... faces) {
        for (int i = 0; i < faces.length; i++) {
            if (!this.faces.containsKey(faces[i])) {
                this.faces.put(faces[i], new Face());
            }
            else {
                System.out.println("Face of direction " + faces[i] + " already exists. Use getFace() to edit " +
                                   "this face directly.");
            }
        }
    }

    /**
     * Used by subclasses to define the object type for the rotation.
     * @param rotation The object type for the rotation.
     */
    void defineRotation(T rotation) {
        this.rotation = rotation;
    }

    /**
     * Gets the specified face of the element.
     * @param face The direction of the face of the element.
     * @return The face of the element.
     * @see Element#faces
     */
    public Face getFace(Direction face) {
        return this.faces.get(face);
    }

    /**
     * Gets all the faces of the element.
     * @return All the faces of the element.
     * @see Element#faces
     */
    public HashMap<Direction, Face> getFaces() {
        return this.faces;
    }

    /**
     * Gets the negative corner of the element.
     * @return The negative corner of the element.
     * @see Element#from
     */
    public Float3 getFrom() {
        return this.from;
    }

    /**
     * Gets the light emission.
     * @return The light emission.
     * @see Element#lightEmission
     */
    public Integer getLightEmission() {
        return this.lightEmission;
    }

    /**
     * Gets the rotation of the element.
     * @return The rotation of the element.
     * @see Element#rotation
     */
    public T getRotation() {
        return this.rotation;
    }

    /**
     * Gets whether the shadows are rendered.
     * @return Whether the shadows are rendered.
     * @see Element#shade
     */
    public Boolean getShade() {
        return this.shade;
    }

    /**
     * Gets the shade direction override.
     * @return The shade direction override.
     * @see Element#shadeDirectionOverride
     */
    public Direction getShadeDirectionOverride() {
        return this.shadeDirectionOverride;
    }

    /**
     * Gets the positive corner of the element.
     * @return The positive corner of the element.
     * @see Element#to
     */
    public Float3 getTo() {
        return this.to;
    }

    /**
     * Removes the specified face from the element.
     * @param face The face to remove from the element.
     */
    public void removeFace(Direction face) {
        this.faces.remove(face);
    }

    /**
     * Removes all the specified faces from the element.
     * @param faces The faces to remove from the element.
     */
    public void removeFaces(Direction... faces) {
        for (int i = 0; i < faces.length; i++) {
            if (this.faces.containsKey(faces[i])) {
                this.faces.remove(faces[i]);
            }
            else {
                System.out.println("Face of direction " + faces[i] + " cannot be removed as it does not exist.");
            }
        }
    }

    /**
     * Sets the negative corner of the element.
     * @param from The negative corner of the element.
     * @see Element#from
     */
    public void setFrom(Float3 from) {
        this.from = from;
    }

    /**
     * Sets the light emission.
     * @param level The light emission.
     * @see Element#lightEmission
     */
    public void setLightEmission(Integer level) {
        this.lightEmission = Math.max(0, Math.min(level, 15));
    }

    /**
     * Sets whether the shadows are rendered.
     * @param v Whether the shadows are rendered.
     * @see Element#shade
     */
    public void setShade(Boolean v) {
        this.shade = v;
    }

    /**
     * Sets the shade direction override.
     * @param direction The shade direction override.
     * @see Element#shadeDirectionOverride
     */
    public void setShadeDirectionOverride(Direction direction) {
        this.shadeDirectionOverride = direction;
    }

    /**
     * Sets the texture of all the currently existing faces on the element.
     * @param texture The texture to applies to the faces.
     */
    public void setTexture(String texture) {
        this.faces.forEach((direction, face) -> {
            face.setTexture(texture);
        });
    }

    /**
     * Sets the positive corner of the element.
     * @param to The positive corner of the element.
     * @see Element#to
     */
    public void setTo(Float3 to) {
        this.to = to;
    }
}
