package net.fallenshadow.util.texture;

/**
 * Handles the texture variables for item models.
 * @author DarkLink316 (FallenShadow)
 * @version 1.0
 * @since 2026.11.30
 */
public final class ItemTextureVariable extends TextureVariable {

    /**
     * Creates a new item texture variable.
     * @see TextureVariable
     */
    public ItemTextureVariable() {
        super();
    }

    /**
     * Creates a new item texture variable with the specified texture.
     * @param texture The resource location of the texture.
     * @see TextureVariable
     */
    public ItemTextureVariable(String texture) {
        super(texture);
    }
}
