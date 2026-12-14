package fr.burlot.mathis.popcode.file.format.clazz.constantpool;

import fr.burlot.mathis.popcode.file.format.items.StructureItem;
import fr.burlot.mathis.popcode.file.format.items.type.FixeSizeItemType;

/**
 * Describes a {@code CONSTANT_Class_info} entry, which points to a UTF-8 class
 * or interface name in the constant pool.
 *
 * <pre>{@code
 * CONSTANT_Class_info {
 *     u1 tag;
 *     u2 name_index;
 * }
 * }</pre>
 *
 * @see <a href="https://docs.oracle.com/javase/specs/jvms/se27/html/jvms-4.html#jvms-4.4.1">JVMS SE 27, §4.4.1: CONSTANT_Class_info</a>
 */
public class ConstantClass extends ConstantStructure {

    /** Creates the {@code CONSTANT_Class_info} layout. */
    public ConstantClass() {
        super(2);
    }

    @Override
    protected void build() {
       this.items[0] = TAG;
       this.items[1] = new StructureItem("name_index", new FixeSizeItemType(2));
    }
}
