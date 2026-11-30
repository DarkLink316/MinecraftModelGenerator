package net.fallenshadow.providers;

import net.fallenshadow.generators.GeneratorSettings;
import net.fallenshadow.util.enums.DisplayType;
import net.fallenshadow.util.model.element.Element;
import net.fallenshadow.util.model.Float3;
import net.fallenshadow.util.enums.TransformationType;
import net.fallenshadow.util.model.element.rotation.Rotation;
import net.fallenshadow.util.texture.TextureVariable;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * Handles all the data for models that is shared between block and item models.
 * @author DarkLink316 (FallenShadow)
 * @version 1.0
 * @since 2026.11.30
 */
public abstract class ModelProvider<T extends TextureVariable, R extends Rotation> {

    /** The name of the model. */
    private final String name;

    /** The credit for the model. */
    private String credit;

    /** The parent model. */
    private String parent;

    /** The textures used in the model. */
    private final HashMap<String, T> textures = new HashMap<>();

    /** The display settings. */
    private final HashMap<DisplayType, HashMap<TransformationType, Float3>> display;

    /** The elements that make up the model. */
    private final List<Element<R>> elements = new ArrayList<>();

    /**
     * Creates a model with the given name.
     * @param name The name of the model. The name cannot contain spaces or be empty.
     */
    public ModelProvider(String name) {
        if (name.lastIndexOf(' ') != -1 || name.isEmpty()) {
            throw new IllegalArgumentException("Model name cannot contain spaces and cannot be empty.");
        }

        this.name = name;
        this.display = new HashMap();
    }

    /**
     * Adds a display component to the model unless it already exists.
     * @param component The component to add to the model.
     */
    public void addDisplayComponent(DisplayType component) {
        if (!this.display.containsKey(component)) {
            this.display.put(component, new HashMap<>());
        }
        else {
            System.out.println("Component already exists. Use modifySubComponent() to edit a subcomponent of this " +
                    "component or use addDisplaySubComponent() to add a subcomponent.");
        }
    }

    /**
     * Adds a subcomponent to a display component.
     * @param component The display component.
     * @param subComponent The subcomponent of the display component.
     */
    public void addDisplaySubComponent(DisplayType component, TransformationType subComponent) {
        if (!this.display.containsKey(component)) {
            this.display.put(component, new HashMap<>());
        }

        this.display.get(component).put(subComponent, new Float3(0.0f, 0.0f, 0.0f));
    }

    /**
     * Adds a subcomponent to a display component.
     * @param component The display component.
     * @param subComponent The subcomponent of the display component.
     * @param transformation The values of the subcomponent.
     */
    public void addDisplaySubComponent(DisplayType component, TransformationType subComponent, Float3 transformation) {
        if (!this.display.containsKey(component)) {
            this.display.put(component, new HashMap<>());
        }

        this.display.get(component).put(subComponent, transformation);
    }

    /**
     * Adds a new element to the model.
     * @param from The negative corner of the element.
     * @param to The positive corner of the element.
     */
    public abstract void addElement(Float3 from, Float3 to);

    /**
     * Adds a new texture to the model.
     * @param name The key used to reference the texture.
     * @param texture The texture reference for the texture.
     */
    public abstract void addTexture(String name, String texture);

    /**
     * Gets the credit for the model.
     * @return The credit for the model.
     * @see ModelProvider#credit
     */
    public String getCredit() {
        return this.credit;
    }

    /**
     * Gets all the display settings for the model.
     * @return All the display settings for the model.
     * @see ModelProvider#parent
     */
    public HashMap<DisplayType, HashMap<TransformationType, Float3>> getDisplay() {
        return this.display;
    }

    /**
     * Gets the specified display component.
     * @param component The display component.
     * @return The specified display component.
     */
    public HashMap<TransformationType, Float3> getDisplayComponent(DisplayType component) {
        return this.display.get(component);
    }

    /**
     * Gets the specified subcomponent of the specified display component.
     * @param component The display component.
     * @param subComponent The subcomponent of the display component.
     * @return The specified subcomponent of the specified display component.
     */
    public Float3 getDisplaySubComponent(DisplayType component, TransformationType subComponent) {
        return this.display.get(component).get(subComponent);
    }

    /**
     * Gets the element at the specified index.
     * @param index The index of the element to get.
     * @return The element at the specified index.
     * @see ModelProvider#elements
     */
    public Element<R> getElement(int index) {
        try {
            return this.elements.get(index);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Element at index " + index + " does not exist. Use addElement() to add a new element.");
            return null;
        }
    }

    /**
     * Gets all the elements in the model.
     * @return All the elements in the model.
     * @see ModelProvider#elements
     */
    public List<Element<R>> getElements() {
        return this.elements;
    }

    /**
     * Gets the name of the model.
     * @return The name of the model.
     * @see ModelProvider#name
     */
    public String getName() {
        return this.name;
    }

    /**
     * Gets the parent of the model.
     * @return The parent of the model.
     * @see ModelProvider#parent
     */
    public String getParent() {
        return this.parent;
    }

    /**
     * Gets the specified texture reference.
     * @param name The key for the texture reference.
     * @return The specified texture.
     * @see ModelProvider#textures
     */
    public T getTexture(String name) {
        return this.textures.get(name);
    }

    /**
     * Gets all the textures for the model.
     * @return All the textures for the model.
     * @see ModelProvider#textures
     */
    public HashMap<String, T> getTextures() {
        return this.textures;
    }

    /**
     * Modifies the specified subcomponent of the specified display component.
     * @param component The display component.
     * @param subComponent The subcomponent of the display component.
     * @param transformation The value to set the subcomponent to.
     */
    public void modifySubComponent(DisplayType component, TransformationType subComponent, Float3 transformation) {
        if (this.display.containsKey(component)) {
            this.display.get(component).put(subComponent, transformation);
        }
        else {
            System.out.println(component.toString() + " component does not exist. Use addDisplayComponent() to add " +
                    "a component or addDisplaySubComponent() to add a subcomponent.");
        }
    }

    /**
     * Sets the credit for the model.
     * @param credit The credit for the model.
     * @see ModelProvider#credit
     */
    public void setCredit(String credit) {
        this.credit = credit;
    }

    /**
     * Sets the parent for the model.
     * @param parent The parent for the model without the namespace.
     * @see ModelProvider#parent
     */
    public void setParent(String parent) {
        this.parent = GeneratorSettings.getNAMESPACE() + parent;
    }
}
