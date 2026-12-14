package fr.burlot.mathis.popcode.file.format.clazz.constantpool;

import fr.burlot.mathis.popcode.file.format.items.StructureItem;
import fr.burlot.mathis.popcode.file.format.items.type.FixeSizeItemType;

/**
 * Describes a {@code CONSTANT_NameAndType_info} entry, pairing a name index
 * with a field or method descriptor index.
 *
 * <pre>{@code
 * CONSTANT_NameAndType_info {
 *     u1 tag;
 *     u2 name_index;
 *     u2 descriptor_index;
 * }
 * }</pre>
 *
 * @see <a href="https://docs.oracle.com/javase/specs/jvms/se27/html/jvms-4.html#jvms-4.4.6">JVMS SE 27, §4.4.6: The CONSTANT_NameAndType_info Structure</a>
 */
public class ConstantNameAndType extends ConstantStructure {

    /** Creates the name-and-type entry layout. */
    public ConstantNameAndType() {
        super(3);
    }

    @Override
    protected void build() {
        this.items[0] = TAG;
        this.items[1] = new StructureItem("name_index", new FixeSizeItemType(2));
        this.items[2] = new StructureItem("descriptor_index", new FixeSizeItemType(2));
    }
}
