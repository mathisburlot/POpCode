package fr.burlot.mathis.popcode.file.format.clazz.constantpool;

import fr.burlot.mathis.popcode.file.format.items.StructureItem;
import fr.burlot.mathis.popcode.file.format.items.type.FixeSizeItemType;

/**
 * Describes a {@code CONSTANT_MethodHandle_info} entry, including the
 * reference kind and the constant-pool index of the referenced member.
 *
 * <pre>{@code
 * CONSTANT_MethodHandle_info {
 *     u1 tag;
 *     u1 reference_kind;
 *     u2 reference_index;
 * }
 * }</pre>
 *
 * @see <a href="https://docs.oracle.com/javase/specs/jvms/se27/html/jvms-4.html#jvms-4.4.8">JVMS SE 27, §4.4.8: The CONSTANT_MethodHandle_info Structure</a>
 */
public class ConstantMethodHandle extends ConstantStructure {

    /** Creates the method-handle entry layout. */
    public ConstantMethodHandle() {
        super(3);
    }

    @Override
    protected void build() {
        this.items[0] = TAG;
        this.items[1] = new StructureItem("reference_kind", new FixeSizeItemType(1));
        this.items[2] = new StructureItem("reference_index", new FixeSizeItemType(2));
    }
}
