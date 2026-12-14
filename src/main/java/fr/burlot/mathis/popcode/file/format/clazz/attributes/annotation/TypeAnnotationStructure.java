package fr.burlot.mathis.popcode.file.format.clazz.attributes.annotation;

import fr.burlot.mathis.popcode.error.InvalidFormatException;
import fr.burlot.mathis.popcode.file.format.Structure;
import fr.burlot.mathis.popcode.file.format.StructureBuilder;
import fr.burlot.mathis.popcode.file.format.items.StructureItem;
import fr.burlot.mathis.popcode.file.format.items.type.FixeSizeItemType;
import fr.burlot.mathis.popcode.file.format.items.type.ItemType;
import fr.burlot.mathis.popcode.file.format.items.type.StructArrayItemType;

import java.util.Objects;

/**
 * Describes a type annotation, including the target location, path within the
 * annotated type, annotation type, and element-value pairs.
 *
 * <pre>{@code
 * type_annotation {
 *     u1 target_type;
 *     union {
 *         type_parameter_target;
 *         supertype_target;
 *         type_parameter_bound_target;
 *         empty_target;
 *         formal_parameter_target;
 *         throws_target;
 *         localvar_target;
 *         catch_target;
 *         offset_target;
 *         type_argument_target;
 *     } target_info;
 *     type_path target_path;
 *     u2        type_index;
 *     u2        num_element_value_pairs;
 *     {
 *          u2            element_name_index;
 *          element_value value;
 *     } element_value_pairs[num_element_value_pairs];
 * }
 * }</pre>
 *
 * @see <a href="https://docs.oracle.com/javase/specs/jvms/se27/html/jvms-4.html#jvms-4.7.20.1">JVMS SE 27, §4.7.20.1: The target_info Union</a>
 * @see <a href="https://docs.oracle.com/javase/specs/jvms/se27/html/jvms-4.html#jvms-4.7.20.2">JVMS SE 27, §4.7.20.2: The type_path Structure</a>
 */
public class TypeAnnotationStructure extends Structure {

    private static final Structure TYPE_PARAMETER_TARGET = StructureBuilder.create()
            .withItem("type_parameter_index", FixeSizeItemType.U1)
            .build();
    private static final Structure SUPERTYPE_TARGET = StructureBuilder.create()
            .withItem("supertype_index", FixeSizeItemType.U2)
            .build();
    private static final Structure TYPE_PARAMETER_BOUND_TARGET = StructureBuilder.create()
            .withItem("type_parameter_index", FixeSizeItemType.U1)
            .withItem("bound_index", FixeSizeItemType.U1)
            .build();
    private static final Structure EMPTY_TARGET = StructureBuilder.create().build();
    private static final Structure FORMAL_PARAMETER_TARGET = StructureBuilder.create()
            .withItem("formal_parameter_index", FixeSizeItemType.U1)
            .build();
    private static final Structure THROW_TARGET = StructureBuilder.create()
            .withItem("throws_type_index", FixeSizeItemType.U2)
            .build();
    private static final Structure LOCAL_VAR_TARGET = StructureBuilder.create()
            .withItem("table_length", FixeSizeItemType.U2)
            .withArray("table", "table_length", StructureBuilder.create()
                    .withItem("start_pc", FixeSizeItemType.U2)
                    .withItem("length", FixeSizeItemType.U2)
                    .withItem("index", FixeSizeItemType.U2)
                    .build()
            ).build();
    private static final Structure CATCH_TARGET = StructureBuilder.create()
            .withItem("exception_table_index", FixeSizeItemType.U2)
            .build();
    private static final Structure OFFSET_TARGET = StructureBuilder.create()
            .withItem("offset", FixeSizeItemType.U2)
            .build();
    private static final Structure TYPE_ARGUMENT_TARGET = StructureBuilder.create()
            .withItem("offset", FixeSizeItemType.U2)
            .withItem("type_argument_index", FixeSizeItemType.U1)
            .build();

    /** Creates a layout for the target, path and values of a type annotation. */
    public TypeAnnotationStructure() {
        super(6);
        this.items[0] = new StructureItem("target_type", FixeSizeItemType.U1);
        this.items[1] = new StructureItem("target_info",
                new StructArrayItemType("target_type", /*ignore*/
                        _ -> 1,
                        TypeAnnotationStructure::typeAnnotation,
                        TypeAnnotationStructure::dispatch));
        this.items[2] = new StructureItem("target_path", singleItemStruct(StructureBuilder.create()
                .withItem("path_length", FixeSizeItemType.U1)
                .withArray("path", "path_length", StructureBuilder.create()
                        .withItem("type_path_kind", FixeSizeItemType.U1)
                        .withItem("type_argument_index", FixeSizeItemType.U1)
                        .build()
                ).build()));
        this.items[3] = new StructureItem("type_index", FixeSizeItemType.U2);
        this.items[4] = new StructureItem("num_element_value_pairs", FixeSizeItemType.U2);
        this.items[5] = new StructureItem("element_value_pairs",
                new StructArrayItemType("num_element_value_pairs",
                        i -> i,
                        () -> new Structure[]{new AnnotationElementValuePairStructure()},
                        (_, structures) -> structures[0]));
    }

    private static ItemType singleItemStruct(Structure structure) {
        return new StructArrayItemType("target_type" /*ignore*/,
                _ -> 1,
                () -> new Structure[]{structure},
                (_, structures) -> structures[0]);
    }

    private static Structure[] typeAnnotation() {
        return new Structure[] {
                TYPE_PARAMETER_TARGET, SUPERTYPE_TARGET, TYPE_PARAMETER_BOUND_TARGET, EMPTY_TARGET,
                FORMAL_PARAMETER_TARGET, THROW_TARGET, LOCAL_VAR_TARGET, CATCH_TARGET,
                OFFSET_TARGET, TYPE_ARGUMENT_TARGET
        };
    }

    private static Structure dispatch(Object o, Structure[] structures) {
        if (Objects.isNull(o))
            throw new InvalidFormatException("type_annotation.target_type", null,
                    "must be an integer");

        if (!(o instanceof Integer targetType))
            throw new InvalidFormatException("type_annotation.target_type", o,
                    "must be an integer");

        int structureIndex = switch (targetType) {
            // Type-parameter and bound targets have the same payload shapes.
            case 0x00, 0x01 -> 0;
            case 0x10 -> 1;
            case 0x11, 0x12 -> 2;
            // Field, return, and receiver targets have an empty target_info.
            case 0x13, 0x14, 0x15 -> 3;
            case 0x16 -> 4;
            case 0x17 -> 5;
            // Local/resource variables carry a table; exception handlers carry an index.
            case 0x40, 0x41 -> 6;
            case 0x42 -> 7;
            // Instruction offsets and type-argument offsets have distinct payloads.
            case 0x43, 0x44, 0x45, 0x46 -> 8;
            case 0x47, 0x48, 0x49, 0x4a, 0x4b -> 9;
            default -> throw new InvalidFormatException("type_annotation.target_type", targetType,
                    "must be a supported JVMS target_type");
        };
        return structures[structureIndex];
    }
}
