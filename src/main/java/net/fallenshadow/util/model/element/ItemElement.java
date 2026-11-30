package net.fallenshadow.util.model.element;

import net.fallenshadow.util.model.Float3;
import net.fallenshadow.util.model.element.rotation.ItemRotation;

/**
 * Handles element data for item elements.
 * @author DarkLink316 (FallenShadow)
 * @version 1.0
 * @since 2026.11.30
 */
public final class ItemElement extends Element<ItemRotation> {

    /**
     * Creates a new item element.
     * @param from The negative corner of the element.
     * @param to The positive corner of the element.
     * @see Element
     */
    public ItemElement(Float3 from, Float3 to) {
        super(from, to);
        this.defineRotation(new ItemRotation());
    }
}
