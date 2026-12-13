package fr.burlot.mathis.popcode.file.format.clazz.attributes;

import fr.burlot.mathis.popcode.file.format.Structure;
import fr.burlot.mathis.popcode.file.format.StructureBuilder;
import fr.burlot.mathis.popcode.file.format.items.type.FixeSizeItemType;

import java.util.function.Supplier;

public class AttributeStructures {

    private static final Supplier<StructureBuilder> BASE_BUILDER = () -> StructureBuilder.create()
            .withItems(AbstractAttributeStructure.ATTRIBUTE_NAME_INDEX, AbstractAttributeStructure.ATTRIBUTE_LENGTH);
    public static final Structure CONSTANT_VALUE = BASE_BUILDER.get()
            .withItem("constantvalue_index", FixeSizeItemType.U2)
            .build();
    public static final Structure CODE = new AttributeCode();
    public static final Structure STACK_MAP_TABLE = new AttributeStackMapTable();
    public static final Structure EXCEPTION = BASE_BUILDER.get()
            .withItem("number_of_exceptions", FixeSizeItemType.U2)
            .withArray("exception_index_table", "number_of_excpetions", FixeSizeItemType.U2)
            .build();
    public static final Structure INNER_CLASSES = new AttributeInnerClass();
    public static final Structure ENCLOSING_METHOD = BASE_BUILDER.get()
            .withItem("class_index", FixeSizeItemType.U2)
            .withItem("method_index", FixeSizeItemType.U2)
            .build();
    public static final Structure SYNTHETIC = BASE_BUILDER.get().build();
    public static final Structure SIGNATURE_INDEX = BASE_BUILDER.get()
            .withItem("signature_index", FixeSizeItemType.U2).build();
    public static final Structure SOURCE_FILE_INDEX = BASE_BUILDER.get()
            .withItem("sourcefile_index", FixeSizeItemType.U2).build();
    public static final Structure SOURCE_DEBUG_EXTENTION = BASE_BUILDER.get()
            .withArray("debug_extension", "attribute_length", FixeSizeItemType.U1).build();

    public static Structure[] attributes() {
        Structure[] attributes = new Structure[30];
        attributes[0] = AttributeStructures.CONSTANT_VALUE;
        attributes[1] = AttributeStructures.CODE;
        attributes[2] = AttributeStructures.STACK_MAP_TABLE;
        attributes[3] = AttributeStructures.EXCEPTION;
        attributes[4] = AttributeStructures.INNER_CLASSES;
        attributes[5] = AttributeStructures.ENCLOSING_METHOD;
        attributes[6] = AttributeStructures.SYNTHETIC;
        attributes[7] = AttributeStructures.SIGNATURE_INDEX;
        attributes[8] = AttributeStructures.SOURCE_FILE_INDEX;
        attributes[9] = AttributeStructures.SOURCE_DEBUG_EXTENTION;
        // todo
        return attributes;
    }

    public static Structure attributeDispatcher(Object o, Structure[] structures) {
        // todo
        return null;
    }

}
