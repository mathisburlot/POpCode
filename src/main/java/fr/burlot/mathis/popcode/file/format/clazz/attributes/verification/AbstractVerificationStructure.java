package fr.burlot.mathis.popcode.file.format.clazz.attributes.verification;

import fr.burlot.mathis.popcode.file.format.Structure;
import fr.burlot.mathis.popcode.file.format.items.StructureItem;
import fr.burlot.mathis.popcode.file.format.items.type.FixeSizeItemType;

/**
 * Base layout for a {@code verification_type_info} value in a stack-map frame.
 *
 * <p>Every verification type begins with a one-byte tag; specialized forms
 * may append a constant-pool index or bytecode offset.</p>
 *
 * <pre>{@code
 * verification_type_info {
 *     u1 tag;
 *     // tag-dependent fields follow
 * }
 * }</pre>
 *
 * @see <a href="https://docs.oracle.com/javase/specs/jvms/se27/html/jvms-4.html#jvms-4.7.4">JVMS SE 27, §4.7.4: The StackMapTable Attribute</a>
 */
public abstract class AbstractVerificationStructure extends Structure {

    /**
     * Creates a verification-type layout with the specified number of fields.
     *
     * @param itemCount number of fields, including the tag
     */
    public AbstractVerificationStructure(int itemCount) {
        super(itemCount);
        this.items[0] = new StructureItem("tag", FixeSizeItemType.U1);
    }
}
