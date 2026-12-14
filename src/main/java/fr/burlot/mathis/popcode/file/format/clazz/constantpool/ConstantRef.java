package fr.burlot.mathis.popcode.file.format.clazz.constantpool;

import fr.burlot.mathis.popcode.file.format.items.StructureItem;
import fr.burlot.mathis.popcode.file.format.items.type.FixeSizeItemType;

/**
 * Describes a field, method, or interface-method reference entry in the
 * constant pool.
 *
 * <pre>{@code
 * CONSTANT_Fieldref_info / CONSTANT_Methodref_info
 * / CONSTANT_InterfaceMethodref_info {
 *     u1 tag;
 *     u2 class_index;
 *     u2 name_and_type_index;
 * }
 * }</pre>
 *
 * @see <a href="https://docs.oracle.com/javase/specs/jvms/se27/html/jvms-4.html#jvms-4.4.2">JVMS SE 27, §4.4.2: Member Reference Entries</a>
 */
public class ConstantRef extends ConstantStructure {

    /** Creates a member-reference entry layout. */
    public ConstantRef() {
        super(3);
    }

    @Override
    protected void build() {
        this.items[0] = TAG;
        this.items[1] = new StructureItem("class_index", new FixeSizeItemType(2));
        this.items[2] = new StructureItem("name_and_type_index", new FixeSizeItemType(2));
    }
}
