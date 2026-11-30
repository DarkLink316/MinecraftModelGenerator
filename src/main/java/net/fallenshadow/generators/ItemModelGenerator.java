package net.fallenshadow.generators;

import net.fallenshadow.providers.ItemModelProvider;
import net.fallenshadow.util.enums.Direction;
import net.fallenshadow.util.file.BufferedJSONWriter;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

/**
 * Generates the JSON file for a given item model.
 * @author DarkLink316 (FallenShadow)
 * @version 1.0
 * @since 2026.11.30
 */
public final class ItemModelGenerator extends ModelGenerator {

    /**
     * Generates the JSON file for a given item model.
     * @param provider The item model to generate.
     */
    public static void generateItemModel(ItemModelProvider provider) {
        Path path = Paths.get("").toAbsolutePath().resolve(GeneratorSettings.OUTPUT);

        try (BufferedJSONWriter buffer = new BufferedJSONWriter(new FileWriter(path + "/" + provider.getName() + ".json"))) {
            buffer.openContainer('{');

            int components = 0;

            // Credit
            if (provider.getCredit() != null) {
                generateCredit(buffer, provider);
                components++;
            }

            // Parent
            if (provider.getParent() != null) {
                buffer.newLineWithCommaIfComponents(components);
                generateParent(buffer, provider);
                components++;
            }

            // Textures
            if (!provider.getTextures().isEmpty()) {
                buffer.newLineWithCommaIfComponents(components);
                generateTextures(buffer, provider);
                components++;
            }

            // GUI Light
            if (provider.getGuiLight() != null) {
                buffer.newLineWithCommaIfComponents(components);
                buffer.writeKeyValueAsString("gui_light", provider.getGuiLight().toString());
                components++;
            }

            // Elements
            if (!provider.getElements().isEmpty()) {
                buffer.newLineWithCommaIfComponents(components);
                generateElements(buffer, provider);
                components++;
            }

            // Display
            if (!provider.getDisplay().isEmpty()) {
                buffer.newLineWithCommaIfComponents(components);
                generateDisplay(buffer, provider);
                components++;
            }

            if (!provider.getOverrides().isEmpty()) {
                buffer.newLineWithCommaIfComponents(components);
                generateOverrides(buffer, provider);
            }

            buffer.closeContainer();

            buffer.flush();

            System.out.println(provider.getName() + ".json was saved to " + path);
        }
        catch (IOException e) {
            System.out.println(e.getMessage());
            System.out.println(provider.getName() + ".json could not be saved to " + path);
        }
    }

    /**
     * Generates the textures portion of the JSON file.
     * @param buffer The file writer.
     * @param provider The item model to be generated.
     * @throws IOException Thrown if any file writing fails.
     */
    private static void generateTextures(BufferedJSONWriter buffer, ItemModelProvider provider) throws IOException {
        buffer.writeKey("textures");
        buffer.openContainer('{');

        List<String> textures = provider.getTextures().keySet().stream().toList();

        for (int i = 0; i < textures.size(); i++) {
            buffer.writeKeyValueAsString(textures.get(i), provider.getTexture(textures.get(i)).getResourceLocation());

            if (textures.size() - 1 != i) {
                buffer.newLineWithComma();
            }
        }

        buffer.closeContainer();
    }

    /**
     * Generates the elements portion of the JSON file.
     * @param buffer The file writer.
     * @param provider The item model to be generated.
     * @throws IOException Thrown if any file writing fails.
     */
    private static void generateElements(BufferedJSONWriter buffer, ItemModelProvider provider) throws IOException {
        buffer.writeKey("elements");
        buffer.openContainer('[');

        for (int i = 0; i < provider.getElements().size(); i++) {
            buffer.openContainer('{');
            buffer.writeKeyValue("from", provider.getElement(i).getFrom());
            buffer.newLineWithComma();
            buffer.writeKeyValue("to", provider.getElement(i).getTo());

            // Rotation
            if (!provider.getElement(i).getRotation().isNull()) {
                buffer.newLineWithComma();
                buffer.writeKey("rotation");
                buffer.openContainer('{');

                if (provider.getElement(i).getRotation().getOrigin() != null) {
                    buffer.writeKeyValue("origin", provider.getElement(i).getRotation().getOrigin());
                }

                if (provider.getElement(i).getRotation().getAxis() != null) {
                    buffer.newLineWithComma();
                    buffer.writeKeyValueAsString("axis", provider.getElement(i).getRotation().getAxis().toString());
                }

                if (provider.getElement(i).getRotation().getAngle() != null) {
                    buffer.newLineWithComma();
                    buffer.writeKeyValue("angle", provider.getElement(i).getRotation().getAngle());
                }

                if (provider.getElement(i).getRotation().isRescale() != null) {
                    buffer.newLineWithComma();
                    buffer.writeKeyValue("rescale", provider.getElement(i).getRotation().isRescale());
                }

                buffer.closeContainer();
            }

            if (provider.getElement(i).getShade() != null) {
                buffer.newLineWithComma();
                buffer.writeKeyValue("shade", provider.getElement(i).getShade());
            }

            if (provider.getElement(i).getShadeDirectionOverride() != null) {
                buffer.newLineWithComma();
                buffer.writeKeyValueAsString("shade_direction_override", provider.getElement(i)
                                             .getShadeDirectionOverride().toString());
            }

            if (provider.getElement(i).getLightEmission() != 0) {
                buffer.newLineWithComma();
                buffer.writeKeyValue("light_emission", provider.getElement(i).getLightEmission());
            }

            // Faces
            if (!provider.getElement(i).getFaces().isEmpty()) {
                buffer.newLineWithComma();
                buffer.writeKey("faces");
                buffer.openContainer('{');

                List<Direction> directions = provider.getElement(i).getFaces().keySet().stream().toList();

                for (int j = 0; j < directions.size(); j++) {
                    buffer.writeKey(directions.get(j).toString());
                    buffer.openContainer('{');

                    int components = 0;

                    if (provider.getElement(i).getFace(directions.get(j)).getUV() != null) {
                        buffer.writeKeyValue("uv", provider.getElement(i).getFace(
                                directions.get(j)).getUV());
                        components++;
                    }

                    if (provider.getElement(i).getFace(directions.get(j)).getTexture() != null) {
                        buffer.newLineWithCommaIfComponents(components);
                        buffer.writeKeyValueAsString("texture", provider.getElement(i)
                                .getFace(directions.get(j)).getTexture());
                        components++;
                    }

                    if (provider.getElement(i).getFace(directions.get(j)).getCullface() != null) {
                        buffer.newLineWithCommaIfComponents(components);
                        buffer.writeKeyValueAsString("cullface", directions.get(j).toString());
                        components++;
                    }

                    if (provider.getElement(i).getFace(directions.get(j)).getRotation() != 0) {
                        buffer.newLineWithCommaIfComponents(components);
                        buffer.writeKeyValue("rotation", provider.getElement(i).getFace(
                                directions.get(j)).getRotation());
                        components++;
                    }

                    if (provider.getElement(i).getFace(directions.get(j)).getTintIndex() != -1) {
                        buffer.newLineWithCommaIfComponents(components);
                        buffer.writeKeyValue("tintindex", provider.getElement(i).getFace(
                                directions.get(j)).getTintIndex());
                    }

                    buffer.closeContainer();

                    if (directions.size() - 1 != j) {
                        buffer.newLineWithComma();
                    }
                }

                buffer.closeContainer();
            }

            buffer.closeContainer();

            if (provider.getElements().size() - 1 != i) {
                buffer.newLineWithComma();
            }
        }

        buffer.closeContainer();
    }

    /**
     * Generates the overrides portion of the JSON file.
     * @param buffer The file writer.
     * @param provider The item model to be generated.
     * @throws IOException Thrown if any file writing fails.
     */
    private static void generateOverrides(BufferedJSONWriter buffer, ItemModelProvider provider) throws IOException {
        buffer.writeKey("overrides");
        buffer.openContainer('[');

        for (int i = 0; i < provider.getOverrides().size(); i++) {
            buffer.openContainer('{');
            buffer.writeKey("predicate");
            buffer.openContainer('{');
            buffer.writeKeyValue(provider.getOverride(i).getPredicate().toString(), provider.getOverride(i).getValue());
            buffer.closeContainer();
            buffer.newLineWithComma();
            buffer.writeKeyValueAsString("model", provider.getOverride(i).getModel());
            buffer.closeContainer();

            if (provider.getOverrides().size() - 1 != i) {
                buffer.newLineWithComma();
            }
        }

        buffer.closeContainer();
    }
}
