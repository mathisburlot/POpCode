package fr.burlot.mathis.popcode.file.format.clazz.attributes;

import fr.burlot.mathis.popcode.file.format.Structure;
import fr.burlot.mathis.popcode.file.format.StructureBuilder;
import fr.burlot.mathis.popcode.file.format.clazz.attributes.annotation.AnnotationStructure;
import fr.burlot.mathis.popcode.file.format.items.StructureItem;
import fr.burlot.mathis.popcode.file.format.items.type.FixeSizeItemType;
import fr.burlot.mathis.popcode.file.format.items.type.StructArrayItemType;

/**
 * RuntimeVisibleParameterAnnotations_attribute {
 *     u2 attribute_name_index;
 *     u4 attribute_length;
 *     u1 num_parameters;
 *     {   u2         num_annotations;
 *         annotation annotations[num_annotations];
 *     } parameter_annotations[num_parameters];
 * }
 */
public class AttributeRuntimeParameterAnnotations extends AbstractAttributeStructure {

    public AttributeRuntimeParameterAnnotations() {
        super(4);
    }

    @Override
    protected void build() {
        this.items[2] = new StructureItem("num_parameters", FixeSizeItemType.U1);
        this.items[3] = new StructureItem("parameter_annotations",
                new StructArrayItemType("num_parameters",
                        i -> i,
                        () -> new Structure[]{StructureBuilder.create()
                                .withItem("num_annotations", FixeSizeItemType.U2)
                                .withArray("annotations", "num_annotations", new AnnotationStructure())
                                .build()},
                        (_, structures) -> structures[0]));
    }
}
