package fr.burlot.mathis.popcode.file.format.clazz.attributes.annotation;

import fr.burlot.mathis.popcode.file.format.Structure;
import fr.burlot.mathis.popcode.file.format.items.StructureItem;
import fr.burlot.mathis.popcode.file.format.items.type.FixeSizeItemType;
import fr.burlot.mathis.popcode.file.format.items.type.StructArrayItemType;

/**
 * annotation {
 *     u2 type_index;
 *     u2 num_element_value_pairs;
 *     {
 *         u2 element_name_index;
 *         element_value value;
 *     } element_value_pairs[num_element_value_pairs];
 * }
 */
public class AnnotationStructure extends Structure {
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
