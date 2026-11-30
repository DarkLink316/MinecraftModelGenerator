package net.fallenshadow.util.model;

import net.fallenshadow.generators.GeneratorSettings;
import net.fallenshadow.util.enums.ItemPredicate;

/**
 * Handles the predicates for item model overrides.
 * @author DarkLink316 (FallenShadow)
 * @version 1.0
 * @since 2026.11.30
 */
public final class Predicate {

    /** The type of condition for the item override. */
    private final ItemPredicate predicate;

    /** The condition of the predicate. */
    private Float value;

    /** The model for the override. */
    private String model;

    /**
     * Creates a new predicate.
     * @param predicate The predicate type.
     */
    public Predicate(ItemPredicate predicate) {
        this.predicate = predicate;
    }

    /**
     * Creates a new predicate with a condition.
     * @param predicate The predicate type.
     * @param value The condition of the predicate.
     */
    public Predicate(ItemPredicate predicate, Float value) {
        this.predicate = predicate;
        setValue(value);
    }

    /**
     * Creates a new predicate with a condition and model.
     * @param predicate The predicate type.
     * @param value The condition of the predicate.
     * @param model The model for the override.
     */
    public Predicate(ItemPredicate predicate, Float value, String model) {
        this.predicate = predicate;
        setValue(value);
        setModel(model);
    }

    /**
     * Gets the model for the override.
     * @return The model for the override.
     * @see Predicate#model
     */
    public String getModel() {
        return this.model;
    }

    /**
     * Gets the predicate type of the override.
     * @return The predicate type of the override.
     * @see Predicate#predicate
     */
    public ItemPredicate getPredicate() {
        return this.predicate;
    }

    /**
     * Gets the condition of the predicate.
     * @return The condition of the predicate.
     * @see Predicate#value
     */
    public Float getValue() {
        return this.value;
    }

    /**
     * Sets the model for the override.
     * @param model The model for the override.
     * @see Predicate#model
     */
    public void setModel(String model) {
        this.model = GeneratorSettings.getNAMESPACE() + model;
    }

    /**
     * Sets the condition of the override.
     * @param value The condition of the override.
     * @see Predicate#value
     */
    public void setValue(Float value) {
        this.value = value;
    }
}
