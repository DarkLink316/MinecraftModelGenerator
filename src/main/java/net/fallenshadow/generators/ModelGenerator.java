package net.fallenshadow.generators;

import net.fallenshadow.providers.ModelProvider;
import net.fallenshadow.util.enums.DisplayType;
import net.fallenshadow.util.enums.TransformationType;
import net.fallenshadow.util.file.BufferedJSONWriter;

import java.io.IOException;
import java.util.List;

/**
 * Generates the portions of the JSON file for a given model that are the same between block and item models.
 * @author DarkLink316 (FallenShadow)
 * @version 1.0
 * @since 2026.11.30
 */
public class ModelGenerator {

    /**
     * Generates the credit portion of the model.
     * @param buffer The file writer.
     * @param provider The model to be generated.
     * @throws IOException Thrown if any file writing fails.
     */
    protected static void generateCredit(BufferedJSONWriter buffer, ModelProvider provider) throws IOException {
        buffer.writeKeyValueAsString("credit", provider.getCredit());
    }

    /**
     * Generates the parent portion of the model.
     * @param buffer The file writer.
     * @param provider The model to be generated.
     * @throws IOException Thrown if any file writing fails.
     */
    protected static void generateParent(BufferedJSONWriter buffer, ModelProvider provider) throws IOException {
        buffer.writeKeyValueAsString("parent", provider.getParent());
    }

    /**
     * Generates the display portion of the model.
     * @param buffer The file writer.
     * @param provider The model to be generated.
     * @throws IOException Thrown if any file writing fails.
     */
    protected static void generateDisplay(BufferedJSONWriter buffer, ModelProvider provider) throws IOException {
        buffer.writeKey("display");
        buffer.openContainer('{');

        List<DisplayType> displays = provider.getDisplay().keySet().stream().toList();

        for (int i = 0; i < displays.size(); i++) {
            buffer.writeKey(displays.get(i).toString());
            buffer.openContainer('{');

            List<TransformationType> transformations =
                    provider.getDisplayComponent(displays.get(i)).keySet().stream().toList();

            for (int j = 0; j < transformations.size(); j++) {
                buffer.writeKeyValue(transformations.get(j).toString(),
                        provider.getDisplaySubComponent(displays.get(i), transformations.get(j)));

                if (transformations.size() - 1 != j) {
                    buffer.newLineWithComma();
                }
            }

            buffer.closeContainer();

            if (displays.size() - 1 != i) {
                buffer.newLineWithComma();
            }
        }

        buffer.closeContainer();
    }
}
