package net.fallenshadow.util.model.element;

import net.fallenshadow.util.model.Float3;
import net.fallenshadow.util.model.element.rotation.BlockRotation;

/**
 * Handles the element data for block elements.
 * @author DarkLink316 (FallenShadow)
 * @version 1.0
 * @since 2026.11.30
 */
public final class BlockElement extends Element<BlockRotation> {

    /**
     * Creates a new block element.
     * @param from The negative corner of the element.
     * @param to The positive corner of the element.
     * @see Element
     */
    public BlockElement(Float3 from, Float3 to) {
        super(from, to);
        this.defineRotation(new BlockRotation());
    }
}
