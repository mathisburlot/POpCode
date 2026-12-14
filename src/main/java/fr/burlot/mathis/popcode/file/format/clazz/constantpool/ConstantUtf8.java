package fr.burlot.mathis.popcode.file.format.clazz.constantpool;

import fr.burlot.mathis.popcode.file.format.items.StructureItem;
import fr.burlot.mathis.popcode.file.format.items.type.FixeSizeItemType;
import fr.burlot.mathis.popcode.file.format.items.type.PrimitiveArrayItemType;

/**
 * Describes a {@code CONSTANT_Utf8_info} entry: a two-byte byte length
 * followed by that many encoded bytes.
 *
 * <pre>{@code
 * CONSTANT_Utf8_info {
 *     u1 tag;
 *     u2 length;
 *     u1 bytes[length];
 * }
 * }</pre>
 *
 * @see <a href="https://docs.oracle.com/javase/specs/jvms/se27/html/jvms-4.html#jvms-4.4.7">JVMS SE 27, §4.4.7: The CONSTANT_Utf8_info Structure</a>
 */
public class ConstantUtf8 extends ConstantStructure {

    /** Creates the UTF-8 entry layout. */
    public ConstantUtf8() {
        super(3);
    }

    @Override
    protected void build() {
        this.items[0] = TAG;
        this.items[1] = new StructureItem("length", FixeSizeItemType.U2);
        this.items[2] = new StructureItem("bytes", new PrimitiveArrayItemType("length", i -> i, FixeSizeItemType.U1));
    }
}
