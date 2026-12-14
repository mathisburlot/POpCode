package fr.burlot.mathis.popcode.file.format.clazz.attributes;

import fr.burlot.mathis.popcode.file.format.Structure;
import fr.burlot.mathis.popcode.file.format.StructureBuilder;
import fr.burlot.mathis.popcode.file.format.items.StructureItem;
import fr.burlot.mathis.popcode.file.format.items.type.FixeSizeItemType;
import fr.burlot.mathis.popcode.file.format.items.type.StructArrayItemType;

/**
 * Describes generic signatures and live bytecode ranges for a method's local
 * variables, complementing {@link AttributeLocalVariableTable}.
 *
 * <pre>{@code
 * LocalVariableTypeTable_attribute {
 *     u2 attribute_name_index;
 *     u4 attribute_length;
 *     u2 local_variable_type_table_length;
 *     {
 *         u2 start_pc;
 *         u2 length;
 *         u2 name_index;
 *         u2 signature_index;
 *         u2 index;
 *     } local_variable_type_table[local_variable_type_table_length];
 * }
 * }</pre>
 *
 * @see <a href="https://docs.oracle.com/javase/specs/jvms/se27/html/jvms-4.html#jvms-4.7.14">JVMS SE 27, §4.7.14: The LocalVariableTypeTable Attribute</a>
 */
public class AttributeLocalVariableTypeTable extends AbstractAttributeStructure {
    /** Creates the layout for local-variable generic signatures and scopes. */
    public AttributeLocalVariableTypeTable() {
        super(4);
    }

    /**
     * Adds the table of local-variable generic signatures and bytecode scopes.
     */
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
