package fr.burlot.mathis.popcode.file.format.clazz.constantpool;

import fr.burlot.mathis.popcode.file.format.Structure;
import fr.burlot.mathis.popcode.file.format.items.StructureItem;
import fr.burlot.mathis.popcode.file.format.items.type.FixeSizeItemType;

/**
 * Base for constant-pool entry layouts.
 *
 * <p>Each entry starts with a one-byte tag; subclasses append fields specific
 * to the corresponding constant-pool tag.</p>
 *
 * <pre>{@code
 * cp_info {
 *     u1 tag;
 *     // tag-specific fields follow
 * }
 * }</pre>
 *
 * @see <a href="https://docs.oracle.com/javase/specs/jvms/se27/html/jvms-4.html#jvms-4.4">JVMS SE 27, §4.4: The Constant Pool</a>
 */
public abstract class ConstantStructure extends Structure {

    /** One-byte tag identifying the constant-pool entry kind. */
    protected static final StructureItem TAG = new StructureItem("tag", new FixeSizeItemType(1));

    /**
     * Creates a constant-pool entry layout and populates its fields.
     *
     * @param itemCount number of fields in this entry
     */
    protected ConstantStructure(int itemCount) {
        super(itemCount);
        build();
    }

    /**
     * Populates the fields specific to this constant-pool entry.
     */
    protected abstract void build();
}
