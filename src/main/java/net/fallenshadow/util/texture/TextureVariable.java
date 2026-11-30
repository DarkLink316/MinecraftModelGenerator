package net.fallenshadow.util.texture;

/**
 * Handles all the data for texture variables that is shared between block and item models.
 * @author DarkLink316 (FallenShadow)
 * @version 1.0
 * @since 2026.11.30
 */
public abstract class TextureVariable {

    /** The resource location of the texture. */
    private String texture;

    /**
     * Creates a new texture variable.
     */
    public TextureVariable() {

    }

    /**
     * Creates a new texture variable with the specified texture.
     * @param texture The resource location of the texture.
     */
    public TextureVariable(String texture) {
        setResourceLocation(texture);
    }

    /**
     * Gets the resource location of the texture.
     * @return The resource location of the texture.
     * @see TextureVariable#texture
     */
    public String getResourceLocation() {
        return this.texture;
    }

    /**
     * Sets the resource location of the texture.
     * @param texture The resource location of the texture.
     * @see TextureVariable#texture
     */
    public void setResourceLocation(String texture) {
        this.texture = texture;
    }
}
