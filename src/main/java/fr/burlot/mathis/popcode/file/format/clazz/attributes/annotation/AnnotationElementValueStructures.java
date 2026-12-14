package fr.burlot.mathis.popcode.file.format.clazz.attributes.annotation;

import fr.burlot.mathis.popcode.error.InvalidFormatException;
import fr.burlot.mathis.popcode.file.format.Structure;
import fr.burlot.mathis.popcode.file.format.StructureBuilder;
import fr.burlot.mathis.popcode.file.format.items.StructureItem;
import fr.burlot.mathis.popcode.file.format.items.type.FixeSizeItemType;

import java.util.Objects;
import java.util.function.Supplier;

/**
 * Provides the layouts and tag-based selection for annotation element values.
 *
 * <p>Supported values are constants, enum constants, class literals, nested
 * annotations and arrays of values.</p>
 *
 * <pre>{@code
 * element_value {
 *     u1 tag;
 *     union {
 *         u2 const_value_index;
 *         {
 *              u2 type_name_index;
 *              u2 const_name_index;
 *         } enum_const_value;
 *         u2 class_info_index;
 *         annotation annotation_value;
 *         {
 *              u2 num_values;
 *              element_value values[num_values];
 *         } array_value;
 *     } value;
 * }
 * }</pre>
 *
 * @see <a href="https://docs.oracle.com/javase/specs/jvms/se27/html/jvms-4.html#jvms-4.7.16.1">JVMS SE 27, §4.7.16.1: The element_value Structure</a>
 */
public class AnnotationElementValueStructures {

    /** Creates the annotation element-value layout registry. */
    public AnnotationElementValueStructures() {}

    private static final StructureItem TAG = new StructureItem("tag", FixeSizeItemType.U1);
    private static final Supplier<StructureBuilder> BASE_BUILDER = () -> StructureBuilder.create()
            .withItem(TAG);
    /** Layout shared by primitive and string constant element values. */
    public static final Structure CONSTANT_VALUE = BASE_BUILDER.get()
            .withItem("constant_value_index", FixeSizeItemType.U2)
            .build();
    /** Layout for an enum value's type and constant-name indices. */
    public static final Structure ENUM_CONSTANT_VALUE = BASE_BUILDER.get()
            .withItem("type_name_index", FixeSizeItemType.U2)
            .withItem("const_name_index", FixeSizeItemType.U2)
            .build();
    /** Layout for a class-literal value's class-info index. */
    public static final Structure CLASS_VALUE = BASE_BUILDER.get()
            .withItem("class_info_index", FixeSizeItemType.U2)
            .build();
    /** Layout for a nested annotation value. */
    public static final Structure ANNOTATION_VALUE = new AnnotationStructure();
    /** Layout for an array of recursively tagged element values. */
    public static final Structure ARRAY_VALUE = BASE_BUILDER.get()
            .withItem("num_values", FixeSizeItemType.U2)
            .withArray("values", "num_values", AnnotationElementValueStructures::elementValues, AnnotationElementValueStructures::dispatcher)
            .build();
    /**
     * Returns candidate layouts in the order expected by {@link #dispatcher}.
     *
     * @return layouts for constant, enum, class, annotation and array values
     */
    public static Structure[] elementValues() {
        return new Structure[] {
                CONSTANT_VALUE, ENUM_CONSTANT_VALUE, CLASS_VALUE, ANNOTATION_VALUE, ARRAY_VALUE
        };
    }

    /**
     * Selects an element-value layout from its one-character class-file tag.
     *
     * @param o parsed element-value tag
     * @param structures layouts returned by {@link #elementValues()}
     * @return layout for the supplied tag
     * @throws InvalidFormatException if the tag is absent or unsupported
     */
    public static Structure dispatcher(Object o, Structure[] structures) {
        if (Objects.isNull(o))
            throw new InvalidFormatException("annotation.element_value.tag", null,
                    "must be a character");

        if (!(o instanceof Character tag))
            throw new InvalidFormatException("annotation.element_value.tag", o,
                    "must be a character");

        switch (tag) {
            case 'B', 'C', 'D', 'F', 'I', 'J', 'S', 'Z', 's' -> {
                return structures[0];
            }
            case 'e' -> {
                return structures[1];
            }
            case 'c' -> {
                return structures[2];
            }
            case '@' -> {
                return structures[3];
            }
            case '[' -> {
                return  structures[4];
            }
            default -> throw new InvalidFormatException("annotation.element_value.tag", tag,
                    "must be a supported element_value tag");
        }
    }
}
