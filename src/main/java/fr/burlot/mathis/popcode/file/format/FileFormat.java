package fr.burlot.mathis.popcode.file.format;

/**
 * Associates a binary file format with the {@link Structure} that describes it.
 */
public class FileFormat {

    /**
     * Structure describing the layout of the file.
     */
    protected final Structure structure;

    /**
     * Creates a file format from a structure layout.
     *
     * @param structure layout used by this format
     */
    public FileFormat(Structure structure) {
        this.structure = structure;
    }
}
