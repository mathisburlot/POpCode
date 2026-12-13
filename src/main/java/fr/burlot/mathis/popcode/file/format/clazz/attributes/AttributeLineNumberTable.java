package fr.burlot.mathis.popcode.file.format.clazz.attributes;

import fr.burlot.mathis.popcode.file.format.Structure;
import fr.burlot.mathis.popcode.file.format.StructureBuilder;
import fr.burlot.mathis.popcode.file.format.items.StructureItem;
import fr.burlot.mathis.popcode.file.format.items.type.FixeSizeItemType;
import fr.burlot.mathis.popcode.file.format.items.type.StructArrayItemType;

/**
 * LineNumberTable_attribute {
 *     u2 attribute_name_index;
 *     u4 attribute_length;
 *     u2 line_number_table_length;
 *     {   u2 start_pc;
 *         u2 line_number;
 *     } line_number_table[line_number_table_length];
 * }
 */
public class AttributeLineNumberTable extends AbstractAttributeStructure {

    public AttributeLineNumberTable() {
        super(4);
    }

    @Override
    protected void build() {
        this.items[2] = new StructureItem("line_number_table_length", FixeSizeItemType.U2);
        this.items[3] = new StructureItem("line_number_table",
                new StructArrayItemType("line_number_table_length", i -> i,
                        () -> new Structure[]{StructureBuilder.create()
                                .withItem("start_pc", FixeSizeItemType.U2)
                                .withItem("line_number", FixeSizeItemType.U2)
                                .build()},
                        (_, structures) -> structures[0]));
    }
}
