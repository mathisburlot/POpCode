package fr.burlot.mathis.popcode.file.format.clazz.attributes;

import fr.burlot.mathis.popcode.file.format.Structure;
import fr.burlot.mathis.popcode.file.format.StructureBuilder;
import fr.burlot.mathis.popcode.file.format.items.StructureItem;
import fr.burlot.mathis.popcode.file.format.items.type.FixeSizeItemType;
import fr.burlot.mathis.popcode.file.format.items.type.StructArrayItemType;

/**
 * Describes bootstrap method handles and their static arguments, referenced
 * by dynamic and invokedynamic constant-pool entries.
 *
 * <pre>{@code
 * BootstrapMethods_attribute {
 *     u2 attribute_name_index;
 *     u4 attribute_length;
 *     u2 num_bootstrap_methods;
 *     {
 *         u2 bootstrap_method_ref;
 *         u2 num_bootstrap_arguments;
 *         u2 bootstrap_arguments[num_bootstrap_arguments];
 *     } bootstrap_methods[num_bootstrap_methods];
 * }
 * }</pre>
 *
 * @see <a href="https://docs.oracle.com/javase/specs/jvms/se27/html/jvms-4.html#jvms-4.7.23">JVMS SE 27, §4.7.23: The BootstrapMethods Attribute</a>
 */
public class AttributeBootstrapMethod extends AbstractAttributeStructure {

    /** Creates the layout for bootstrap methods and their arguments. */
    public AttributeBootstrapMethod() {
        super(4);
    }

    /**
     * Adds bootstrap method references and their argument-index arrays.
     */
    @Override
    protected void build() {
        this.items[2] = new StructureItem("num_bootstrap_methods", FixeSizeItemType.U2);
        this.items[3] = new StructureItem("bootstrap_methods",
                new StructArrayItemType("num_bootstrap_methods",
                        i -> i,
                        () -> new Structure[]{
                                StructureBuilder.create()
                                        .withItem("bootstrap_method_ref", FixeSizeItemType.U2)
                                        .withItem("num_bootstrap_arguments", FixeSizeItemType.U2)
                                        .withArray("bootstrap_arguments", "num_bootstrap_arguments", FixeSizeItemType.U2)
                                        .build()
                        },
                        (_, structures) -> structures[0]));
    }
}
