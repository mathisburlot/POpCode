package fr.burlot.mathis.popcode.file.format.clazz.attributes;

import fr.burlot.mathis.popcode.file.format.Structure;
import fr.burlot.mathis.popcode.file.format.StructureBuilder;
import fr.burlot.mathis.popcode.file.format.items.StructureItem;
import fr.burlot.mathis.popcode.file.format.items.type.FixeSizeItemType;
import fr.burlot.mathis.popcode.file.format.items.type.StructArrayItemType;

/**
 * Describes the component names, descriptors and nested attributes of a
 * record class.
 *
 * <pre>{@code
 * Record_attribute {
 *     u2                    attribute_name_index;
 *     u4                    attribute_length;
 *     u2                    components_count;
 *     record_component_info components[components_count];
 * }
 *
 * record_component_info {
 *     u2             name_index;
 *     u2             descriptor_index;
 *     u2             attributes_count;
 *     attribute_info attributes[attributes_count];
 * }
 * }</pre>
 *
 * @see <a href="https://docs.oracle.com/javase/specs/jvms/se27/html/jvms-4.html#jvms-4.7.30">JVMS SE 27, §4.7.30: The Record Attribute</a>
 */
public class AttributeRecord extends AbstractAttributeStructure {

    /** Creates the layout for a record's components. */
    public AttributeRecord() {
        super(4);
    }

    /**
     * Adds the record-component count and each component's name, descriptor
     * and attributes after the common header.
     */
    @Override
    protected void build() {
        this.items[2] = new StructureItem("components_length", FixeSizeItemType.U2);
        this.items[3] = new StructureItem("components",
                new StructArrayItemType("components_length",
                        i -> i,
                        () -> new Structure[]{StructureBuilder.create()
                                .withItem("name_index", FixeSizeItemType.U2)
                                .withItem("descriptor_index", FixeSizeItemType.U2)
                                .withItem("attributes_count", FixeSizeItemType.U2)
                                .withArray("attributes",
                                        "attributes_count",
                                        AttributeStructures::attributes,
                                        AttributeStructures::attributeDispatcher)
                                .build()},
                        (_, structures) -> structures[0]));
    }
}
