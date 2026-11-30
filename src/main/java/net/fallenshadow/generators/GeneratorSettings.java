package net.fallenshadow.generators;

/**
 * Stores global program settings needed for models and model generation.
 * @author DarkLink316 (FallenShadow)
 * @version 1.0
 * @since 2026.11.30
 */
public final class GeneratorSettings {

    /** The namespace location of textures, parent models, and override models without the colon. */
    public static String NAMESPACE = "minecraft";

    /** The output path relative to the location in which the program is being run. */
    public static String OUTPUT = "assets/minecraft/models";

    /**
     * The version(s) that are being targeted. Used for determining if overrides are still necessary.
     * The value "1.21.4+" will prevent overrides from being added. Any other value will allow overrides.
     */
    public static String VERSION = "1.21.4+";

    /**
     * Gets the namespace with the colon appended.
     * @return The namespace with the colon appended.
     */
    public static String getNAMESPACE() {
        return NAMESPACE + ":";
    }
}
