package net.fallenshadow.util.model;

import net.fallenshadow.util.enums.Direction;

import java.util.List;

/**
 * Handles the faces of elements.
 * @author DarkLink316 (FallenShadow)
 * @version 1.0
 * @since 2026.11.30
 */
public final class Face {

    /** The UV coordinates of the texture defined as [x1, y1, x2, y2] */
    private List<Float> uv;

    /** The texture of the face defined by the texture key. */
    private String texture;

    /**
     * Specifies whether the face does not need to be rendered
     * when there is a block touching it in the specified position.
     */
    private Direction cullface;

    /** The rotation of the texture. Can be 0, 90, 180, or 270. */
    private Integer rotation;

    /**
     * Tints the texture on the face using a tint value referenced
     * from the Items model definition.
     */
    private Integer tintIndex;

    /**
     * Creates a new face.
     */
    public Face() {
        setTintIndex(-1);
        setRotation(0);
    }

    /**
     * Gets the cullface of the face.
     * @return The cullface of the face.
     * @see Face#cullface
     */
    public Direction getCullface() {
        return this.cullface;
    }

    /**
     * Gets the rotation of the texture on the face.
     * @return The rotation of the texture on the face.
     * @see Face#rotation
     */
    public Integer getRotation() {
        return this.rotation;
    }

    /**
     * Gets the texture on the face.
     * @return The texture on the face.
     * @see Face#texture
     */
    public String getTexture() {
        return this.texture;
    }

    /**
     * Gets the tint index of the face.
     * @return The tint index of the face.
     * @see Face#tintIndex
     */
    public Integer getTintIndex() {
        return this.tintIndex;
    }

    /**
     * Gets the UV of the face.
     * @return The UV of the face.
     * @see Face#uv
     */
    public List<Float> getUV() {
        return this.uv;
    }

    /**
     * Sets the cullface of the face.
     * @param face The cullface of the face.
     * @see Face#cullface
     */
    public void setCullface(Direction face) {
        this.cullface = face;
    }

    /**
     * Sets the rotation of the texture on the rotation.
     * @param angle The angle of rotation of the texture. Can be 0, 90, 180, or 270.
     * @see Face#rotation
     */
    public void setRotation(Integer angle) {
        List<Integer> rotations = List.of(0, 90, 180, 270);
        boolean isSet = false;
        if (rotations.contains(angle)) {
            this.rotation = angle;
            isSet = true;
        }

        if (!isSet) {
            System.out.println("Invalid rotation angle of " + angle + ". Angle must be 0, 90, 180, or 270.");
        }
    }

    /**
     * Sets the texture on the face.
     * @param texture The texture on the face.
     * @see Face#texture
     */
    public void setTexture(String texture) {
        this.texture = "#" + texture;
    }

    /**
     * Sets the tint index of the face.
     * @param index The tint index of the face.
     * @see Face#tintIndex
     */
    public void setTintIndex(Integer index) {
        this.tintIndex = index;
    }

    /**
     * Sets the UV of the face.
     * @param uv The UV of the face.
     * @see Face#uv
     */
    public void setUV(List<Float> uv) {
        this.uv = uv;
    }
}
