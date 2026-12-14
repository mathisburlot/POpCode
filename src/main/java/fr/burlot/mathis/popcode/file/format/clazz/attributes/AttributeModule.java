package fr.burlot.mathis.popcode.file.format.clazz.attributes;

import fr.burlot.mathis.popcode.file.format.Structure;
import fr.burlot.mathis.popcode.file.format.StructureBuilder;
import fr.burlot.mathis.popcode.file.format.items.StructureItem;
import fr.burlot.mathis.popcode.file.format.items.type.FixeSizeItemType;
import fr.burlot.mathis.popcode.file.format.items.type.PrimitiveArrayItemType;
import fr.burlot.mathis.popcode.file.format.items.type.StructArrayItemType;

/**
 * Describes a module's dependencies, exported and opened packages, used
 * services, and provided implementations.
 *
 * <pre>{@code
 * Module_attribute {
 *     u2 attribute_name_index;
 *     u4 attribute_length;
 *
 *     u2 module_name_index;
 *     u2 module_flags;
 *     u2 module_version_index;
 *
 *     u2 requires_count;
 *     {
 *         u2 requires_index;
 *         u2 requires_flags;
 *         u2 requires_version_index;
 *     } requires[requires_count];
 *
 *     u2 exports_count;
 *     {
 *         u2 exports_index;
 *         u2 exports_flags;
 *         u2 exports_to_count;
 *         u2 exports_to_index[exports_to_count];
 *     } exports[exports_count];
 *
 *     u2 opens_count;
 *     {
 *         u2 opens_index;
 *         u2 opens_flags;
 *         u2 opens_to_count;
 *         u2 opens_to_index[opens_to_count];
 *     } opens[opens_count];
 *
 *     u2 uses_count;
 *     u2 uses_index[uses_count];
 *
 *     u2 provides_count;
 *     {
 *         u2 provides_index;
 *         u2 provides_with_count;
 *         u2 provides_with_index[provides_with_count];
 *     } provides[provides_count];
 * }
 * }</pre>
 *
 * @see <a href="https://docs.oracle.com/javase/specs/jvms/se27/html/jvms-4.html#jvms-4.7.25">JVMS SE 27, §4.7.25: The Module Attribute</a>
 */
public class AttributeModule extends AbstractAttributeStructure {

    /** Creates the layout for a module declaration. */
    public AttributeModule() {
        super(15);
    }

    /**
     * Adds module flags and version, then the requires, exports, opens, uses
     * and provides tables after the common attribute header.
     */
    @Override
    protected void build() {
        this.items[2] = new StructureItem("module_name_index", FixeSizeItemType.U2);
        this.items[3] = new StructureItem("module_flags", FixeSizeItemType.U2);
        this.items[4] = new StructureItem("module_version_index", FixeSizeItemType.U2);
        this.items[5] = new StructureItem("requires_count", FixeSizeItemType.U2);
        this.items[6] = new StructureItem("requires",
                new StructArrayItemType("requires_count", i -> i,
                        () -> new Structure[] {StructureBuilder.create()
                                .withItem("requires_index", FixeSizeItemType.U2)
                                .withItem("requires_flags", FixeSizeItemType.U2)
                                .withItem("requires_version_index", FixeSizeItemType.U2)
                                .build()},
                        (_, structures) -> structures[0]));
        this.items[7] = new StructureItem("exports_count", FixeSizeItemType.U2);
        this.items[8] = new StructureItem("exports",
                new StructArrayItemType("exports_count", i -> i,
                        () -> new Structure[] {StructureBuilder.create()
                                .withItem("exports_index", FixeSizeItemType.U2)
                                .withItem("exports_flags", FixeSizeItemType.U2)
                                .withItem("exports_to_count", FixeSizeItemType.U2)
                                .withArray("exports_to_index", "exports_to_count", FixeSizeItemType.U2)
                                .build()},
                        (_, structures) -> structures[0]));
        this.items[9] = new StructureItem("opens_count", FixeSizeItemType.U2);
        this.items[10] = new StructureItem("opens",
                new StructArrayItemType("opens_count", i -> i,
                        () -> new Structure[] {StructureBuilder.create()
                                .withItem("opens_index", FixeSizeItemType.U2)
                                .withItem("opens_flags", FixeSizeItemType.U2)
                                .withItem("opens_to_count", FixeSizeItemType.U2)
                                .withArray("opens_to_index", "opens_to_count", FixeSizeItemType.U2)
                                .build()},
                        (_, structures) -> structures[0]));
        this.items[11] = new StructureItem("uses_count", FixeSizeItemType.U2);
        this.items[12] = new StructureItem("uses_index",
                new PrimitiveArrayItemType("uses_count", i -> i, FixeSizeItemType.U2));
        this.items[13] = new StructureItem("provides_count", FixeSizeItemType.U2);
        this.items[14] = new StructureItem("provides",
                new StructArrayItemType("provides_count", i -> i,
                        () -> new Structure[] {StructureBuilder.create()
                                .withItem("provides_index", FixeSizeItemType.U2)
                                .withItem("provides_with_count", FixeSizeItemType.U2)
                                .withArray("provides_with_index", "provides_with_count", FixeSizeItemType.U2)
                                .build()},
                        (_, structures) -> structures[0]));
    }
}
