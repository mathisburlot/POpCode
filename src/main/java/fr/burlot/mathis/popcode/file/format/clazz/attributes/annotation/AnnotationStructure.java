package fr.burlot.mathis.popcode.file.format.clazz.attributes.annotation;

import fr.burlot.mathis.popcode.file.format.Structure;
import fr.burlot.mathis.popcode.file.format.items.StructureItem;
import fr.burlot.mathis.popcode.file.format.items.type.FixeSizeItemType;
import fr.burlot.mathis.popcode.file.format.items.type.StructArrayItemType;

/**
 * Describes an annotation by its type constant-pool index and named element
 * values.
 *
 * <pre>{@code
 * annotation {
 *     u2 type_index;
 *     u2 num_element_value_pairs;
 *     {
 *         u2 element_name_index;
 *         element_value value;
 *     } element_value_pairs[num_element_value_pairs];
 * }
 * }</pre>
 *
 * @see <a href="https://docs.oracle.com/javase/specs/jvms/se27/html/jvms-4.html#jvms-4.7.16.1">JVMS SE 27, §4.7.16.1: The element_value Structure</a>
 */
public class AnnotationStructure extends Structure {
    /** Creates the layout for an annotation and its element-value pairs. */
    public AnnotationStructure() {
        super(3);
        this.items[0] = new StructureItem("type_index", FixeSizeItemType.U2);
        this.items[1] = new StructureItem("num_element_value_pairs", FixeSizeItemType.U2);
        this.items[2] = new StructureItem("element_value_pairs",
                new StructArrayItemType("num_element_value_pairs",
                        i -> i,
                        () -> new Structure[]{new AnnotationElementValuePairStructure()},
                        (_, structures) -> structures[0]));
    }
}
