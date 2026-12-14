package fr.burlot.mathis.popcode.file.format.clazz.attributes;

import fr.burlot.mathis.popcode.file.format.Structure;
import fr.burlot.mathis.popcode.file.format.clazz.attributes.annotation.TypeAnnotationStructure;
import fr.burlot.mathis.popcode.file.format.items.StructureItem;
import fr.burlot.mathis.popcode.file.format.items.type.FixeSizeItemType;
import fr.burlot.mathis.popcode.file.format.items.type.StructArrayItemType;

/**
 * Describes annotations whose targets are types, including their target
 * location and type path.
 *
 * <pre>{@code
 * RuntimeVisibleTypeAnnotations_attribute {
 *     u2 attribute_name_index;
 *     u4 attribute_length;
 *     u2 num_annotations;
 *     type_annotation annotations[num_annotations];
 * }
 * }</pre>
 *
 * @see <a href="https://docs.oracle.com/javase/specs/jvms/se27/html/jvms-4.html#jvms-4.7.20">JVMS SE 27, §4.7.20: The RuntimeVisibleTypeAnnotations Attribute</a>
 * @see <a href="https://docs.oracle.com/javase/specs/jvms/se27/html/jvms-4.html#jvms-4.7.21">JVMS SE 27, §4.7.21: The RuntimeInvisibleTypeAnnotations Attribute</a>
 */
public class AttributeTypeAnnotations extends AbstractAttributeStructure {

    /** Creates the layout for a list of type annotations. */
    public AttributeTypeAnnotations() {
        super(4);
    }

    @Override
    protected void build() {
        this.items[2] = new StructureItem("num_annotations", FixeSizeItemType.U2);
        this.items[3] = new StructureItem("annotations",
                new StructArrayItemType("num_annotations", i -> i,
                        () -> new Structure[] {new TypeAnnotationStructure()},
                        (_, structures) -> structures[0]));
    }
}
