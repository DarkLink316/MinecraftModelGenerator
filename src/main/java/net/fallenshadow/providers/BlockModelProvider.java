package net.fallenshadow.providers;

import net.fallenshadow.generators.GeneratorSettings;
import net.fallenshadow.util.model.Float3;
import net.fallenshadow.util.model.element.BlockElement;
import net.fallenshadow.util.model.element.rotation.BlockRotation;
import net.fallenshadow.util.texture.BlockTextureVariable;

/**
 * Handles all the data for block models.
 * @author DarkLink316 (FallenShadow)
 * @version 1.0
 * @since 2026.11.30
 */
public final class BlockModelProvider extends ModelProvider<BlockTextureVariable, BlockRotation> {

    /** Determines if ambient occlusion should be applied to the block. */
    private Boolean ambientOcclusion;

    /**
     * Creates a block model with the given name.
     * @param name The name of the block model.
     * @see ModelProvider
     */
    public BlockModelProvider(String name) {
        super(name);
        setAmbientOcclusion(true);
    }

    /**
     * Adds a new block element to the block model.
     * @param from The negative corner of the element.
     * @param to The positive corner of the element.
     */
    @Override
    public void addElement(Float3 from, Float3 to) {
        this.getElements().add(new BlockElement(from, to));
    }

    /**
     * Adds a new block texture to the block model.
     * @param name The key used to reference the texture.
     * @param texture The texture reference for the texture without the namespace.
     */
    @Override
    public void addTexture(String name, String texture) {
        getTextures().put(name, new BlockTextureVariable(GeneratorSettings.getNAMESPACE() + texture));
    }

    /**
     * Gets whether the block model uses ambient occlusion.
     * @return Whether the block model uses ambient occlusion.
     * @see BlockModelProvider#ambientOcclusion
     */
    public Boolean isAmbientOcclusion() {
        return this.ambientOcclusion;
    }

    /**
     * Sets whether the block model should use ambient occlusion.
     * @param v Whether the block model should use ambient occlusion.
     * @see BlockModelProvider#ambientOcclusion
     */
    public void setAmbientOcclusion(Boolean v) {
        this.ambientOcclusion = v;
    }
}
