package net.fallenshadow.util.enums;

/**
 * Represents the predicate types for item overrides.
 * <p>
 * Item predicates are used to determine the predicate types for the item overrides.
 * @author DarkLink316 (FallenShadow)
 * @version 1.0
 * @since 2026.11.30
 */
public enum ItemPredicate {

    /** Used on compasses to determine the current angle. */
    ANGLE,

    /** Used on shields to determine if currently blocking. */
    BLOCKING,

    /** Used any item to determine if its remaining durability is one. */
    BROKEN,

    /** Used on fishing rods to determine if the fishing rod has been cast. */
    CAST,

    /**
     * Used on ender pearls and chorus fruit to determine the remaining cooldown.
     * This can also affect other items, if a custom server applies such a cooldown to other items using plugins.
     */
    COOLDOWN,

    /** Used on items with durability to determine the amount of damage. */
    DAMAGE,

    /** Used on items with durability to determine if it is damaged. */
    DAMAGED,

    /**
     * Determines the model used by left-handed players.
     * It affects the item they see in inventories, along with the item players see them holding or wearing.
     */
    LEFTHANDED,

    /** Determines the amount a bow or crossbow has been pulled. */
    PULL,

    /** Used on bows and crossbows to determine if the bow is being pulled. */
    PULLING,

    /** Used on crossbows to determine if they are charged with any projectile. */
    CHARGED,

    /** Used on crossbows. */
    FIREWORK,

    /** Used on tridents to determine if the trident is ready to be thrown by the player. */
    THROWING,

    /** Used on clocks to determine the current time. */
    TIME,

    /** Used on any item and is compared to the minecraft:custom_model_data item stack component. */
    CUSTOM_MODEL_DATA,

    /** Used on light blocks to determine the light level as contained in BlockStateTag. */
    LEVEL,

    /** Used on bundles to determine the ratio of the bundle's current contents to its total capacity */
    FILLED,

    /** Used on goat horns to determine whether the player is tooting them. */
    TOOTING,

    /** Used on armor to determine which material the applied trim is made of. */
    TRIM_TYPE,

    /** Used on brushes to determine the brushing animation progress. */
    BRUSHING,

    /** Used on bee nests and beehives to determine how much honey are contained in them. */
    HONEY_LEVEL;

    /**
     * Returns the value of the item predicate as a lowercase string.
     * @return The item predicate as a lowercase string,
     */
    @Override
    public String toString() {
        return super.toString().toLowerCase();
    }
}
