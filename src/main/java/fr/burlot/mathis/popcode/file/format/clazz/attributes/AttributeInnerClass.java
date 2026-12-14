package fr.burlot.mathis.popcode.file.format.clazz.attributes;

import fr.burlot.mathis.popcode.file.format.Structure;
import fr.burlot.mathis.popcode.file.format.StructureBuilder;
import fr.burlot.mathis.popcode.file.format.items.StructureItem;
import fr.burlot.mathis.popcode.file.format.items.type.FixeSizeItemType;
import fr.burlot.mathis.popcode.file.format.items.type.StructArrayItemType;

/**
 * Describes the inner classes associated with a class, including the class
 * and enclosing-class indices, inner name, and access flags.
 *
 * <pre>{@code
 * InnerClasses_attribute {
 *     u2 attribute_name_index;
 *     u4 attribute_length;
 *     u2 number_of_classes;
 *     {
 *         u2 inner_class_info_index;
 *         u2 outer_class_info_index;
 *         u2 inner_name_index;
 *         u2 inner_class_access_flags;
 *     } classes[number_of_classes];
 * }
 * }</pre>
 *
 * @see <a href="https://docs.oracle.com/javase/specs/jvms/se27/html/jvms-4.html#jvms-4.7.6">JVMS SE 27, §4.7.6: The InnerClasses Attribute</a>
 */
public class AttributeInnerClass extends AbstractAttributeStructure {

    /** Creates the layout for the class's inner-class list. */
    public AttributeInnerClass() {
        super(4);
    }

    /**
     * Adds the list of inner-class entries and their class indices and flags.
     */
    @Override
    protected void build() {
        this.items[2] = new StructureItem("number_of_classes", FixeSizeItemType.U2);
        this.items[3] = new StructureItem("classes",
                new StructArrayItemType("number_of_classes", i -> i,
                        () -> new Structure[] {
                                StructureBuilder.create()
                                        .withItem("inner_class_info_index", FixeSizeItemType.U2)
                                        .withItem("outer_class_info_index", FixeSizeItemType.U2)
                                        .withItem("inner_name_index", FixeSizeItemType.U2)
                                        .withItem("inner_class_access_flags", FixeSizeItemType.U2)
                                        .build()
                        },
                        (_, structures) -> structures[0]));
    }
}
