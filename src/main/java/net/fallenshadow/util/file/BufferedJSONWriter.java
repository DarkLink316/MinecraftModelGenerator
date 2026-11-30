package net.fallenshadow.util.file;

import java.io.BufferedWriter;
import java.io.IOException;
import java.io.Writer;
import java.util.Stack;

/**
 * Custom file writer to handle writing in JSON format.
 * @author DarkLink316 (FallenShadow)
 * @version 1.0
 * @since 2026.11.30
 */
public class BufferedJSONWriter extends BufferedWriter {

    /** Stores the closers for all currently opened objects. */
    Stack<Character> containers = new Stack<>();

    /**
     * Creates a buffered character-output stream that uses a default-sized output buffer.
     * @param out A writer.
     */
    public BufferedJSONWriter(Writer out) {
        super(out);
    }

    /**
     * Creates a new buffered character-output stream that uses an output buffer of the given size.
     * @param out A writer.
     * @param sz Output-buffer size, a positive integer.
     */
    public BufferedJSONWriter(Writer out, int sz) {
        super(out, sz);
    }

    /**
     * Closes the most recently opened container and starts a new line.
     * @throws IOException Thrown if any file writing fails.
     * @see BufferedJSONWriter#containers
     */
    public void closeContainer() throws IOException {
        if (!containers.empty()) {
            super.newLine();
            this.indentCloseContainer();
            this.write(this.containers.pop());
        }
        else {
            System.out.println(this + " has no containers to close.");
        }
    }

    /**
     * Indents once for every opened container.
     * @throws IOException Thrown if any file writing fails.
     */
    public void indent() throws IOException {
        for (int i = 0; i < containers.size(); i++) {
            this.write("\t");
        }
    }

    /**
     * Indents once for every opened container minus 1.
     * @throws IOException Thrown if any file writing fails.
     */
    private void indentCloseContainer() throws IOException {
        for (int i = 1; i < containers.size(); i++) {
            this.write("\t");
        }
    }

    /**
     * Starts a new line with a comma at the end of the previous line.
     * @throws IOException Thrown if any file writing fails.
     */
    public void newLineWithComma() throws IOException {
        this.writeComma();
        this.newLine();
    }

    /**
     * Starts a new line with a comma at the end if the given value is greater than 0.
     * @param components The number to compare.
     * @throws IOException Thrown if any file writing fails.
     */
    public void newLineWithCommaIfComponents(int components) throws IOException {
        if (components > 0) {
            this.newLineWithComma();
        }
    }

    /**
     * Starts a new line and indents the new line.
     * @throws IOException Thrown if any file writing fails.
     */
    @Override
    public void newLine() throws IOException {
        super.newLine();
        this.indent();
    }

    /**
     * Opens the specified type of container.
     * @param container The type of container to open.
     * @throws IOException Thrown if any file writing fails.
     * @see BufferedJSONWriter#containers
     */
    public void openContainer(char container) throws IOException {
        this.write(container);
        this.containers.push((char) (container + 2));
        this.newLine();
    }

    /**
     * Writes a comma.
     * @throws IOException Thrown if any file writing fails.
     */
    public void writeComma() throws IOException {
        this.write(",");
    }

    /**
     * Writes a string value in double quotes.
     * @param value The value in quotes.
     * @throws IOException Thrown if any file writing fails.
     */
    public void writeDoubleQuote(String value) throws IOException {
        this.write("\"" + value + "\"");
    }

    /**
     * Writes a key and the comma following it.
     * @param key The key.
     * @throws IOException Thrown if any file writing fails.
     */
    public void writeKey(String key) throws IOException {
        this.writeDoubleQuote(key);
        this.write(": ");
    }

    /**
     * Writes a key and the following value.
     * @param key The key.
     * @param value The value.
     * @param <T> The object type.
     * @throws IOException Thrown if any file writing fails.
     */
    public <T> void writeKeyValue(String key, T value) throws IOException {
        this.writeDoubleQuote(key);
        this.write(": ");
        this.write(value.toString());
    }

    /**
     * Writes a key and a value with the value in double quotes.
     * @param key The key.
     * @param value They value.
     * @param <T> THe object type.
     * @throws IOException Thrown if any file writing fails.
     */
    public <T> void writeKeyValueAsString(String key, T value) throws IOException {
        this.writeDoubleQuote(key);
        this.write(": ");
        this.writeDoubleQuote(value.toString());
    }
}
