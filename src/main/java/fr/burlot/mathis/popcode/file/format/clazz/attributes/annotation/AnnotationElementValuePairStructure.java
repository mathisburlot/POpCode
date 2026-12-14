package fr.burlot.mathis.popcode.file.format.clazz.attributes.annotation;

import fr.burlot.mathis.popcode.file.format.Structure;
import fr.burlot.mathis.popcode.file.format.items.StructureItem;
import fr.burlot.mathis.popcode.file.format.items.type.FixeSizeItemType;
import fr.burlot.mathis.popcode.file.format.items.type.StructArrayItemType;

/**
 * Describes one named annotation element and its tag-selected value.
 *
 * <pre>{@code
 * {
 *     u2 element_name_index;
 *     element_value value;
 * }
 * }</pre>
 *
 * @see <a href="https://docs.oracle.com/javase/specs/jvms/se27/html/jvms-4.html#jvms-4.7.16.1">JVMS SE 27, §4.7.16.1: The element_value Structure</a>
 */
public class AnnotationElementValuePairStructure extends Structure {

    /** Creates the layout for one annotation element name and value. */
    public AnnotationElementValuePairStructure() {
        super(2);
        this.items[0] = new StructureItem("element_name_index", FixeSizeItemType.U2);
        this.items[1] = new StructureItem("value",
                new StructArrayItemType("tag",
                        ignored -> 1,
                        AnnotationElementValueStructures::elementValues,
                        AnnotationElementValueStructures::dispatcher));
    }
}
