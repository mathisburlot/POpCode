package fr.burlot.mathis.popcode.file.format.clazz.attributes;

import fr.burlot.mathis.popcode.file.format.Structure;
import fr.burlot.mathis.popcode.file.format.clazz.attributes.annotation.AnnotationStructure;
import fr.burlot.mathis.popcode.file.format.items.StructureItem;
import fr.burlot.mathis.popcode.file.format.items.type.FixeSizeItemType;
import fr.burlot.mathis.popcode.file.format.items.type.StructArrayItemType;

/**
 * Describes a list of annotations attached to a class, field, or method.
 * This layout is shared by the runtime-visible and runtime-invisible variants.
 *
 * <pre>{@code
 * RuntimeVisibleAnnotations_attribute {
 *     u2         attribute_name_index;
 *     u4         attribute_length;
 *     u2         num_annotations;
 *     annotation annotations[num_annotations];
 * }
 * }</pre>
 *
 * @see <a href="https://docs.oracle.com/javase/specs/jvms/se27/html/jvms-4.html#jvms-4.7.16">JVMS SE 27, §4.7.16: The RuntimeVisibleAnnotations Attribute</a>
 * @see <a href="https://docs.oracle.com/javase/specs/jvms/se27/html/jvms-4.html#jvms-4.7.17">JVMS SE 27, §4.7.17: The RuntimeInvisibleAnnotations Attribute</a>
 */
public class AttributeAnnotations extends AbstractAttributeStructure {

    /** Creates the layout for a list of annotations. */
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
