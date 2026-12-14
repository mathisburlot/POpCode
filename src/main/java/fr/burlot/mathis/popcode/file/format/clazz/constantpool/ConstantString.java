package fr.burlot.mathis.popcode.file.format.clazz.constantpool;

import fr.burlot.mathis.popcode.file.format.items.StructureItem;
import fr.burlot.mathis.popcode.file.format.items.type.FixeSizeItemType;

/**
 * Describes a {@code CONSTANT_String_info} entry that references a UTF-8
 * string constant.
 *
 * <pre>{@code
 * CONSTANT_String_info {
 *     u1 tag;
 *     u2 string_index;
 * }
 * }</pre>
 *
 * @see <a href="https://docs.oracle.com/javase/specs/jvms/se27/html/jvms-4.html#jvms-4.4.3">JVMS SE 27, §4.4.3: The CONSTANT_String_info Structure</a>
 */
public class ConstantString extends ConstantStructure{

    /** Creates the string entry layout. */
    public ConstantString() {
        super(2);
    }

    @Override
    protected void build() {
        this.items[0] = TAG;
        this.items[1] = new StructureItem("string_index", new FixeSizeItemType(2));
    }
}
