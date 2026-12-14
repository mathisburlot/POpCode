package fr.burlot.mathis.popcode.file.format.clazz.constantpool;

import fr.burlot.mathis.popcode.file.format.items.StructureItem;
import fr.burlot.mathis.popcode.file.format.items.type.FixeSizeItemType;

/**
 * Describes {@code CONSTANT_Integer_info} and {@code CONSTANT_Float_info}
 * entries, each of which stores a four-byte value.
 *
 * <pre>{@code
 * CONSTANT_Integer_info / CONSTANT_Float_info {
 *     u1 tag;
 *     u4 bytes;
 * }
 * }</pre>
 *
 * @see <a href="https://docs.oracle.com/javase/specs/jvms/se27/html/jvms-4.html#jvms-4.4.4">JVMS SE 27, §4.4.4: Integer and Float Entries</a>
 */
public class ConstantNumber extends ConstantStructure {

    /** Creates the integer/float entry layout. */
    public ConstantNumber() {
        super(2);
        build();
    }

    @Override
    protected void build() {
        this.items[0] = TAG;
        this.items[1] = new StructureItem("bytes", new FixeSizeItemType(4));
    }
}
