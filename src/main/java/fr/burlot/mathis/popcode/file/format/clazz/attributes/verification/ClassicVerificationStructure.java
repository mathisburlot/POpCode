package fr.burlot.mathis.popcode.file.format.clazz.attributes.verification;

/**
 * Layout for verification types represented by a tag alone: top, primitive
 * values, null, and uninitialized-this.
 *
 * <pre>{@code
 * ITEM_Top / ITEM_Integer / ITEM_Float / ITEM_Long / ITEM_Double
 * / ITEM_Null / ITEM_UninitializedThis {
 *     u1 tag;
 * }
 * }</pre>
 *
 * @see <a href="https://docs.oracle.com/javase/specs/jvms/se27/html/jvms-4.html#jvms-4.7.4">JVMS SE 27, §4.7.4: The StackMapTable Attribute</a>
 */
public class ClassicVerificationStructure extends AbstractVerificationStructure {

    /** Creates the layout for a tag-only verification type. */
    public ClassicVerificationStructure() {
        super(1);
    }
}
