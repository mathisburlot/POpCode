package fr.burlot.mathis.popcode.file.format.clazz.attributes;

import fr.burlot.mathis.popcode.file.format.Structure;
import fr.burlot.mathis.popcode.file.format.StructureBuilder;
import fr.burlot.mathis.popcode.file.format.items.StructureItem;
import fr.burlot.mathis.popcode.file.format.items.type.FixeSizeItemType;
import fr.burlot.mathis.popcode.file.format.items.type.StructArrayItemType;

/**
 * LocalVariableTypeTable_attribute {
 *     u2 attribute_name_index;
 *     u4 attribute_length;
 *     u2 local_variable_type_table_length;
 *     {   u2 start_pc;
 *         u2 length;
 *         u2 name_index;
 *         u2 signature_index;
 *         u2 index;
 *     } local_variable_type_table[local_variable_type_table_length];
 * }
 */
public class AttributeLocalVariableTypeTable extends AbstractAttributeStructure {
    public AttributeLocalVariableTypeTable() {
        super(4);
    }

    @Override
    protected void build() {
        this.items[2] = new StructureItem("local_variable_type_table_length", FixeSizeItemType.U2);
        this.items[3] = new StructureItem("local_variable_type_table",
                new StructArrayItemType("local_variable_type_table_length", i -> i,
                        () -> new Structure[]{StructureBuilder.create()
                                .withItem("start_pc", FixeSizeItemType.U2)
                                .withItem("length", FixeSizeItemType.U2)
                                .withItem("name_index", FixeSizeItemType.U2)
                                .withItem("signature_index", FixeSizeItemType.U2)
                                .withItem("index", FixeSizeItemType.U2)
                                .build()},
                        (_, structures) -> structures[0]));
    }
}
