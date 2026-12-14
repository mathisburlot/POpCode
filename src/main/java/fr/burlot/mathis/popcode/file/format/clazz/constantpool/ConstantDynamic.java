package fr.burlot.mathis.popcode.file.format.clazz.constantpool;

import fr.burlot.mathis.popcode.file.format.items.StructureItem;
import fr.burlot.mathis.popcode.file.format.items.type.FixeSizeItemType;

/**
 * Describes a {@code CONSTANT_Dynamic_info} or
 * {@code CONSTANT_InvokeDynamic_info} entry.
 *
 * <p>Both entries contain a bootstrap-method table index and a
 * name-and-type constant-pool index.</p>
 *
 * <pre>{@code
 * CONSTANT_Dynamic_info {
 *     u1 tag;
 *     u2 bootstrap_method_attr_index;
 *     u2 name_and_type_index;
 * }
 * }</pre>
 *
 * @see <a href="https://docs.oracle.com/javase/specs/jvms/se27/html/jvms-4.html#jvms-4.4.10">JVMS SE 27, §4.4.10: Dynamic and InvokeDynamic Entries</a>
 */
public class ConstantDynamic extends ConstantStructure {

    /** Creates the dynamic-constant entry layout. */
    public ConstantDynamic() {
        super(3);
    }

    @Override
    protected void build() {
        this.items[0] = TAG;
        this.items[1] = new StructureItem("bootstrap_method_attr_index", new FixeSizeItemType(2));
        this.items[2] = new StructureItem("name_and_type_index", new FixeSizeItemType(2));
    }
}
