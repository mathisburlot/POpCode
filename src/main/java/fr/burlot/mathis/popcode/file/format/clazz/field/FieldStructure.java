package fr.burlot.mathis.popcode.file.format.clazz.field;

import fr.burlot.mathis.popcode.file.format.Structure;
import fr.burlot.mathis.popcode.file.format.clazz.attributes.*;
import fr.burlot.mathis.popcode.file.format.items.StructureItem;
import fr.burlot.mathis.popcode.file.format.items.type.FixeSizeItemType;
import fr.burlot.mathis.popcode.file.format.items.type.StructArrayItemType;

/**
 * Describes the {@code field_info} structure used for each field declared by
 * a class.
 *
 * <pre>{@code
 * field_info {
 *     u2             access_flags;
 *     u2             name_index;
 *     u2             descriptor_index;
 *     u2             attributes_count;
 *     attribute_info attributes[attributes_count];
 * }
 * }</pre>
 *
 * @see <a href="https://docs.oracle.com/javase/specs/jvms/se27/html/jvms-4.html#jvms-4.5">JVMS SE 27, §4.5: Fields</a>
 */
public class FieldStructure extends Structure {

    /** Creates the layout for a field declaration and its attributes. */
    public FieldStructure() {
        super(5);
        build();
    }

    private void build() {
        this.items[0] = new StructureItem("access_flags", FixeSizeItemType.U2);
        this.items[1] = new StructureItem("name_index", FixeSizeItemType.U2);
        this.items[2] = new StructureItem("descriptor_index", FixeSizeItemType.U2);
        this.items[3] = new StructureItem("attributes_count", FixeSizeItemType.U2);
        this.items[4] = new StructureItem("attributes",
                new StructArrayItemType("attributes_count",
                        i -> i,
                        AttributeStructures::attributes,
                        AttributeStructures::attributeDispatcher));
    }
}
