package net.fallenshadow.providers;

import net.fallenshadow.generators.GeneratorSettings;
import net.fallenshadow.util.enums.GUILight;
import net.fallenshadow.util.enums.ItemPredicate;
import net.fallenshadow.util.model.Predicate;
import net.fallenshadow.util.model.Float3;
import net.fallenshadow.util.model.element.ItemElement;
import net.fallenshadow.util.model.element.rotation.ItemRotation;
import net.fallenshadow.util.texture.ItemTextureVariable;

import java.util.ArrayList;
import java.util.List;

/**
 * Handles all the data for item models.
 * @author DarkLink316 (FallenShadow)
 * @version 1.0
 * @since 2026.11.30
 */
public final class ItemModelProvider extends ModelProvider<ItemTextureVariable, ItemRotation> {

    /** Determines the shading that the item model should have in the GUI. */
    private GUILight guiLight;

    /** The overrides for the item model. */
    private final List<Predicate> overrides = new ArrayList<>();

    /**
     * Creates an item model with the given name.
     * @param name The name of the item model.
     * @see ModelProvider
     */
    public ItemModelProvider(String name) {
        super(name);
    }

    /**
     * Adds a new item element to the item model.
     * @param from The negative corner of the element.
     * @param to The positive corner of the element.
     */
    @Override
    public void addElement(Float3 from, Float3 to) {
        this.getElements().add(new ItemElement(from, to));
    }

    /**
     * Adds a new override to the item model.
     * @param predicate The type of condition for the override.
     * @param value The condition to be met for the override.
     * @param model The model to be applied if the condition is met.
     */
    public void addOverride(ItemPredicate predicate, Float value, String model) {
        if (!GeneratorSettings.VERSION.equals("1.21.4+")) {
            this.overrides.add(new Predicate(predicate, value, model));
        }
        else {
            System.out.println("Item overrides were removed starting in 1.21.4. If targeting 1.21.4+, use item " +
                    "modifiers instead. If targeting any prior version, change the version number.");
        }
    }

    /**
     * Adds a new item texture to the item model.
     * @param name The key used to reference the texture.
     * @param texture The texture reference for the texture without the namespace.
     */
    @Override
    public void addTexture(String name, String texture) {
        getTextures().put(name, new ItemTextureVariable(GeneratorSettings.getNAMESPACE() + texture));
    }

    /**
     * Gets the GUI shading for the item model.
     * @return The GUI shading for the item model.
     * @see ItemModelProvider#guiLight
     */
    public GUILight getGuiLight() {
        return this.guiLight;
    }

    /**
     * Gets an override for the item model.
     * @param index The index of the override to get.
     * @return The override at the given index.
     */
    public Predicate getOverride(int index) {
        return this.overrides.get(index);
    }

    /**
     * Removes an override from the item model.
     * @param index The index of the override to remove.
     */
    public void removeOverride(int index) {
        this.overrides.remove(index);
    }

    /**
     * Gets all the overrides for the item model.
     * @return All the overrides for the model.
     * @see ItemModelProvider#overrides
     */
    public List<Predicate> getOverrides() {
        return this.overrides;
    }

    /**
     * Sets the shading for the item model.
     * @param shading The shading the item model should use.
     * @see ItemModelProvider#guiLight
     */
    public void setGuiLight(GUILight shading) {
        this.guiLight = shading;
    }
}
