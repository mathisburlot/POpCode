package fr.burlot.mathis.popcode.file.format.clazz.attributes.annotation;

import fr.burlot.mathis.popcode.file.format.Structure;
import fr.burlot.mathis.popcode.file.format.StructureBuilder;
import fr.burlot.mathis.popcode.file.format.items.StructureItem;
import fr.burlot.mathis.popcode.file.format.items.type.FixeSizeItemType;

import java.util.Objects;
import java.util.function.Supplier;

public class AnnotationElementValueStructures {

    private static final StructureItem TAG = new StructureItem("tag", FixeSizeItemType.U1);
    private static final Supplier<StructureBuilder> BASE_BUILDER = () -> StructureBuilder.create()
            .withItem(TAG);

    public static final Structure CONSTANT_VALUE = BASE_BUILDER.get()
            .withItem("constant_value_index", FixeSizeItemType.U2)
            .build();
    public static final Structure ENUM_CONSTANT_VALUE = BASE_BUILDER.get()
            .withItem("type_name_index", FixeSizeItemType.U2)
            .withItem("const_name_index", FixeSizeItemType.U2)
            .build();
    public static final Structure CLASS_VALUE = BASE_BUILDER.get()
            .withItem("class_info_index", FixeSizeItemType.U2)
            .build();
    public static final Structure ANNOTATION_VALUE = new AnnotationStructure();
    public static final Structure ARRAY_VALUE = BASE_BUILDER.get()
            .withItem("num_values", FixeSizeItemType.U2)
            .withArray("values", "num_values", AnnotationElementValueStructures::elementValues, AnnotationElementValueStructures::dispatcher)
            .build();

    public static Structure[] elementValues() {
        return new Structure[] {
                CONSTANT_VALUE, ENUM_CONSTANT_VALUE, CLASS_VALUE, ANNOTATION_VALUE, ARRAY_VALUE
        };
    }

    public static Structure dispatcher(Object o, Structure[] structures) {
        if (Objects.isNull(o))
            throw new IllegalArgumentException("tag is null");

        if (!(o instanceof Character tag))
            throw new IllegalArgumentException("tag is not a string");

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
            default -> throw new IllegalStateException("Unexpected value: " + tag);
        }
    }


}
