package fr.burlot.mathis.popcode.file.format.clazz.constantpool;

import fr.burlot.mathis.popcode.file.format.items.StructureItem;
import fr.burlot.mathis.popcode.file.format.items.type.FixeSizeItemType;

/**
 * Describes {@code CONSTANT_Long_info} and {@code CONSTANT_Double_info}
 * entries, whose 64-bit payload is stored as high and low 32-bit words.
 *
 * <pre>{@code
 * CONSTANT_Long_info / CONSTANT_Double_info {
 *     u1 tag;
 *     u4 high_bytes;
 *     u4 low_bytes;
 * }
 * }</pre>
 *
 * @see <a href="https://docs.oracle.com/javase/specs/jvms/se27/html/jvms-4.html#jvms-4.4.5">JVMS SE 27, §4.4.5: Long and Double Entries</a>
 */
public class ConstantLargeNumber extends ConstantStructure {

    /** Creates the long/double entry layout. */
    public ConstantLargeNumber() {
        super(3);
    }

    @Override
    protected void build() {
        this.items[0] = TAG;
        this.items[1] = new StructureItem("high_bytes", new FixeSizeItemType(4));
        this.items[2] = new StructureItem("low_bytes", new FixeSizeItemType(4));
    }
}
