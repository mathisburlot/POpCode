package fr.burlot.mathis.popcode.file.format.clazz.constantpool;

import fr.burlot.mathis.popcode.file.format.items.StructureItem;
import fr.burlot.mathis.popcode.file.format.items.type.FixeSizeItemType;

/**
 * Describes a {@code CONSTANT_Module_info} entry that references the module
 * name in the constant pool.
 *
 * <pre>{@code
 * CONSTANT_Module_info {
 *     u1 tag;
 *     u2 name_index;
 * }
 * }</pre>
 *
 * @see <a href="https://docs.oracle.com/javase/specs/jvms/se27/html/jvms-4.html#jvms-4.4.11">JVMS SE 27, §4.4.11: The CONSTANT_Module_info Structure</a>
 */
public class ConstantModule extends ConstantStructure {

    /** Creates the module entry layout. */
    public ConstantModule() {
        super(2);
    }

    @Override
    protected void build() {
        this.items[0] = TAG;
        this.items[1] = new StructureItem("name_index", new FixeSizeItemType(2));
    }
}
