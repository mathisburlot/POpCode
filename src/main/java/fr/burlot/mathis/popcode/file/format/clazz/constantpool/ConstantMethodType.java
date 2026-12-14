package fr.burlot.mathis.popcode.file.format.clazz.constantpool;

import fr.burlot.mathis.popcode.file.format.items.StructureItem;
import fr.burlot.mathis.popcode.file.format.items.type.FixeSizeItemType;

/**
 * Describes a {@code CONSTANT_MethodType_info} entry that points to a
 * method descriptor in the constant pool.
 *
 * <pre>{@code
 * CONSTANT_MethodType_info {
 *     u1 tag;
 *     u2 descriptor_index;
 * }
 * }</pre>
 *
 * @see <a href="https://docs.oracle.com/javase/specs/jvms/se27/html/jvms-4.html#jvms-4.4.9">JVMS SE 27, §4.4.9: The CONSTANT_MethodType_info Structure</a>
 */
public class ConstantMethodType extends ConstantStructure {

    /** Creates the method-type entry layout. */
    public ConstantMethodType() {
        super(2);
    }

    @Override
    protected void build() {
        this.items[0] = TAG;
        this.items[1] = new StructureItem("descriptor_index", new FixeSizeItemType(2));
    }
}
