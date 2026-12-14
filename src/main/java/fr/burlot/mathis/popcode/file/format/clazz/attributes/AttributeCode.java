package fr.burlot.mathis.popcode.file.format.clazz.attributes;

import fr.burlot.mathis.popcode.file.format.Structure;
import fr.burlot.mathis.popcode.file.format.items.StructureItem;
import fr.burlot.mathis.popcode.file.format.items.type.FixeSizeItemType;
import fr.burlot.mathis.popcode.file.format.items.type.PrimitiveArrayItemType;
import fr.burlot.mathis.popcode.file.format.items.type.StructArrayItemType;

/**
 * Describes a method's bytecode, stack/local limits, exception handlers and
 * nested code attributes.
 *
 * <p>The {@code code} array contains the method's JVM instruction bytes.</p>
 *
 * <pre>{@code
 * Code_attribute {
 *     u2 attribute_name_index;
 *     u4 attribute_length;
 *     u2 max_stack;
 *     u2 max_locals;
 *     u4 code_length;
 *     u1 code[code_length];
 *     u2 exception_table_length;
 *     {
 *         u2 start_pc;
 *         u2 end_pc;
 *         u2 handler_pc;
 *         u2 catch_type;
 *     } exception_table[exception_table_length];
 *     u2 attributes_count;
 *     attribute_info attributes[attributes_count];
 * }
 * }</pre>
 *
 * @see <a href="https://docs.oracle.com/javase/specs/jvms/se27/html/jvms-4.html#jvms-4.7.3">JVMS SE 27, §4.7.3: The Code Attribute</a>
 */
public class AttributeCode extends AbstractAttributeStructure {

    /** Creates the layout for a method's bytecode and exception table. */
    public AttributeCode() {
        super(10);
    }

    /**
     * Adds the bytecode body, exception table and nested attributes after the
     * common attribute header.
     */
    @Override
    protected void build() {
        this.items[2] = new StructureItem("max_stack", FixeSizeItemType.U2);
        this.items[3] = new StructureItem("max_locals", FixeSizeItemType.U2);
        this.items[4] = new StructureItem("code_length", FixeSizeItemType.U4);
        this.items[5] = new StructureItem("code", new PrimitiveArrayItemType("code_length",
                i -> i,
                FixeSizeItemType.U1));
        this.items[6] = new StructureItem("exception_table_length", FixeSizeItemType.U2);
        this.items[7] = new StructureItem("exception_table",
                new StructArrayItemType("exception_table_length",
                        i -> i,
                        () -> new Structure[]{new ExceptionStructure()},
                        (_, structures) -> structures[0]));
        this.items[8] = new StructureItem("attributes_count", FixeSizeItemType.U2);
        this.items[9] = new StructureItem("attributes",
                new StructArrayItemType("attributes_count",
                        i -> i,
                        AttributeStructures::attributes,
                        AttributeStructures::attributeDispatcher));
    }

    private static class ExceptionStructure extends Structure {
        protected ExceptionStructure() {
            super(4);
            this.items[0] = new StructureItem("start_pc", FixeSizeItemType.U2);
            this.items[1] = new StructureItem("end_pc", FixeSizeItemType.U2);
            this.items[2] = new StructureItem("handler_pc", FixeSizeItemType.U2);
            this.items[3] = new StructureItem("catch_type", FixeSizeItemType.U2);
        }
    }
}
