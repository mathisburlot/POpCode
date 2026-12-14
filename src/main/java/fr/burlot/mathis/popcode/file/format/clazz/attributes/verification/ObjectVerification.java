package fr.burlot.mathis.popcode.file.format.clazz.attributes.verification;

import fr.burlot.mathis.popcode.file.format.items.StructureItem;
import fr.burlot.mathis.popcode.file.format.items.type.FixeSizeItemType;

/**
 * Layout for an object verification type, whose tag is followed by a
 * constant-pool class index.
 *
 * <pre>{@code
 * ITEM_Object {
 *     u1 tag;
 *     u2 cpool_index;
 * }
 * }</pre>
 *
 * @see <a href="https://docs.oracle.com/javase/specs/jvms/se27/html/jvms-4.html#jvms-4.7.4">JVMS SE 27, §4.7.4: The StackMapTable Attribute</a>
 */
public class ObjectVerification extends AbstractVerificationStructure {

    /** Creates the object verification-type layout. */
    public ObjectVerification() {
        super(2);
        this.items[1] = new StructureItem("cpool_index", FixeSizeItemType.U2);
    }
}
