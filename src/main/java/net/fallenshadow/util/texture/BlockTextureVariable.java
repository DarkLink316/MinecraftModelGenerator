package net.fallenshadow.util.texture;

/**
 * Handles the texture variables for block models.
 * @author DarkLink316 (FallenShadow)
 * @version 1.0
 * @since 2026.11.30
 */
public final class BlockTextureVariable extends TextureVariable {

    /**
     * Determines whether the texture should be considered
     * translucent even when it is not. If set, the texture
     * will be written as an object rather than a single
     * texture variable.
     */
    private Boolean forceTranslucent;

    /**
     * Creates a new block texture variable.
     * @see TextureVariable
     */
    public BlockTextureVariable() {
        super();
        setForceTranslucent(false);
    }

    /**
     * Creates a new block texture variable with the specified texture.
     * @param texture The resource location of the texture.
     * @see TextureVariable
     */
    public BlockTextureVariable(String texture) {
        super(texture);
        setForceTranslucent(false);
    }

    /**
     * Gets whether force translucent is set.
     * @return Whether force translucent is set.
     * @see BlockTextureVariable#forceTranslucent
     */
    public Boolean isForceTranslucent() {
        return this.forceTranslucent;
    }

    /**
     * Sets whether force translucent is set.
     * @param v Whether force translucent is set.
     * @see BlockTextureVariable#forceTranslucent
     */
    public void setForceTranslucent(Boolean v) {
        this.forceTranslucent = v;
    }
}
