package fr.burlot.mathis.popcode.file.format.clazz.attributes.verification;

import fr.burlot.mathis.popcode.file.format.items.StructureItem;
import fr.burlot.mathis.popcode.file.format.items.type.FixeSizeItemType;

/**
 * Layout for an uninitialized verification type, whose tag is followed by the
 * bytecode offset of the {@code new} instruction that created the value.
 *
 * <pre>{@code
 * ITEM_Uninitialized {
 *     u1 tag;
 *     u2 offset;
 * }
 * }</pre>
 *
 * @see <a href="https://docs.oracle.com/javase/specs/jvms/se27/html/jvms-4.html#jvms-4.7.4">JVMS SE 27, §4.7.4: The StackMapTable Attribute</a>
 */
public class UninitializedVerification extends AbstractVerificationStructure {

    /** Creates the uninitialized verification-type layout. */
    public UninitializedVerification() {
        super(2);
        this.items[1] = new StructureItem("offset", FixeSizeItemType.U2);
    }
}
