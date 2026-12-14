package fr.burlot.mathis.popcode.file.format.clazz.attributes;

import fr.burlot.mathis.popcode.file.format.Structure;
import fr.burlot.mathis.popcode.file.format.items.StructureItem;
import fr.burlot.mathis.popcode.file.format.items.type.FixeSizeItemType;

/**
 * Base layout for a class-file attribute.
 *
 * <p>All attributes begin with {@code attribute_name_index} and
 * {@code attribute_length}; subclasses describe the attribute-specific data
 * that follows.</p>
 *
 * <pre>{@code
 * u2 attribute_name_index;
 * u4 attribute_length;
 * u1 info[attribute_length];
 * }</pre>
 *
 * @see <a href="https://docs.oracle.com/javase/specs/jvms/se27/html/jvms-4.html#jvms-4.7">JVMS SE 27, §4.7: Attributes</a>
 */
public abstract class AbstractAttributeStructure extends Structure {

    /** Constant-pool index naming this attribute. */
    protected static final StructureItem ATTRIBUTE_NAME_INDEX = new StructureItem("attribute_name_index", FixeSizeItemType.U2);
    /** Number of bytes in the attribute-specific data. */
    protected static final StructureItem ATTRIBUTE_LENGTH = new StructureItem("attribute_length", FixeSizeItemType.U4);

    /**
     * Initializes the common attribute header and delegates the remaining
     * layout to {@link #build()}.
     *
     * @param itemCount total number of items, including the two header items
     */
    public AbstractAttributeStructure(int itemCount) {
        super(itemCount);
        this.items[0] = ATTRIBUTE_NAME_INDEX;
        this.items[1] = ATTRIBUTE_LENGTH;
        build();
    }

    /**
     * Populates the attribute-specific items after the common two-item header.
     */
    protected abstract void build();
}
