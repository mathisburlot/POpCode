package fr.burlot.mathis.popcode.file.format.clazz.attributes;

import fr.burlot.mathis.popcode.file.format.Structure;
import fr.burlot.mathis.popcode.file.format.clazz.attributes.annotation.AnnotationStructure;
import fr.burlot.mathis.popcode.file.format.items.StructureItem;
import fr.burlot.mathis.popcode.file.format.items.type.FixeSizeItemType;
import fr.burlot.mathis.popcode.file.format.items.type.StructArrayItemType;

/**
 * RuntimeVisibleAnnotations_attribute {
 *     u2         attribute_name_index;
 *     u4         attribute_length;
 *     u2         num_annotations;
 *     annotation annotations[num_annotations];
 * }
 */
public class AttributeAnnotations extends AbstractAttributeStructure {
    public AttributeAnnotations() {
        super(4);
    }

    @Override
    protected void build() {
        this.items[2] = new StructureItem("num_annotations", FixeSizeItemType.U2);
        this.items[3] = new StructureItem("annotations",
                new StructArrayItemType("num_annotations",
                        i -> i,
                        () -> new Structure[]{new AnnotationStructure()},
                        (_, structures) -> structures[0]));
    }
}
