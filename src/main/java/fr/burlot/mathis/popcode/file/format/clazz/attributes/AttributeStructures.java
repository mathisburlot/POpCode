package fr.burlot.mathis.popcode.file.format.clazz.attributes;

import fr.burlot.mathis.popcode.file.format.Structure;
import fr.burlot.mathis.popcode.file.format.StructureBuilder;
import fr.burlot.mathis.popcode.file.format.clazz.attributes.annotation.AnnotationElementValueStructures;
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
            .withArray("exception_index_table", "number_of_exceptions", FixeSizeItemType.U2)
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
    public static final Structure LINE_NUMBER_TABLE = new AttributeLineNumberTable();
    public static final Structure LOCAL_VARIABLE_TABLE = new AttributeLocalVariableTable();
    public static final Structure LOCAL_VARIABLE_TYPE_TABLE = new AttributeLocalVariableTypeTable();
    public static final Structure DEPRECATED = BASE_BUILDER.get().build();
    public static final Structure RUNTIME_VISIBLE_ANNOTATIONS = new AttributeAnnotations();
    public static final Structure RUNTIME_INVISIBLE_ANNOTATIONS = new AttributeAnnotations();
    public static final Structure RUNTIME_VISIBLE_PARAMETER_ANNOTATIONS = new AttributeRuntimeParameterAnnotations();
    public static final Structure RUNTIME_INVISIBLE_PARAMETER_ANNOTATIONS = new AttributeRuntimeParameterAnnotations();
    public static final Structure RUNTIME_VISIBLE_TYPE_ANNOTATIONS = new AttributeTypeAnnotations();
    public static final Structure RUNTIME_INVISIBLE_TYPE_ANNOTATIONS = new AttributeTypeAnnotations();
    public static final Structure ANNOTATION_DEFAULT = BASE_BUILDER.get()
            .withArray("default_value",
                    "attribute_length" /*ignore*/,
                    _ -> 1,
                    AnnotationElementValueStructures::elementValues,
                    AnnotationElementValueStructures::dispatcher)
            .build();
    public static final Structure BOOTSTRAP_METHOD = new AttributeBootstrapMethod();
    public static final Structure METHOD_PARAMETERS = BASE_BUILDER.get()
            .withItem("parameters_count", FixeSizeItemType.U1)
            .withArray("parameters", "parameters_count", StructureBuilder.create()
                    .withItem("name_index", FixeSizeItemType.U2)
                    .withItem("access_flag", FixeSizeItemType.U2)
                    .build()
            ).build();
    public static final Structure MODULE = new AttributeModule();
    public static final Structure MODULE_PACKAGE = BASE_BUILDER.get()
            .withItem("package_count", FixeSizeItemType.U2)
            .withArray("package_index", "package_count", FixeSizeItemType.U2)
            .build();
    public static final Structure MODULE_MAIN_CLASS = BASE_BUILDER.get()
            .withItem("main_class_index", FixeSizeItemType.U2)
            .build();
    public static final Structure NEST_HOST = BASE_BUILDER.get()
            .withItem("host_class_index", FixeSizeItemType.U2)
            .build();
    public static final Structure NEST_MEMBER = BASE_BUILDER.get()
            .withItem("number_of_classes", FixeSizeItemType.U2)
            .withArray("classes", "number_of_classes", FixeSizeItemType.U2)
            .build();
    public static final Structure RECORD = new AttributeRecord();
    public static final Structure PERMITTED_SUBCLASSES = BASE_BUILDER.get()
            .withItem("number_of_classes", FixeSizeItemType.U2)
            .withArray("classes", "number_of_classes", FixeSizeItemType.U2)
            .build();
    public static final Structure CUSTOM = BASE_BUILDER.get()
            .withArray("info", "attribute_length", FixeSizeItemType.U1)
            .build();


    public static Structure[] attributes() {
        Structure[] attributes = new Structure[31];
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
        attributes[10] = AttributeStructures.LINE_NUMBER_TABLE;
        attributes[11] = AttributeStructures.LOCAL_VARIABLE_TABLE;
        attributes[12] = AttributeStructures.LOCAL_VARIABLE_TYPE_TABLE;
        attributes[13] = AttributeStructures.DEPRECATED;
        attributes[14] = AttributeStructures.RUNTIME_VISIBLE_ANNOTATIONS;
        attributes[15] = AttributeStructures.RUNTIME_INVISIBLE_ANNOTATIONS;
        attributes[16] = AttributeStructures.RUNTIME_VISIBLE_PARAMETER_ANNOTATIONS;
        attributes[17] = AttributeStructures.RUNTIME_INVISIBLE_PARAMETER_ANNOTATIONS;
        attributes[19] = AttributeStructures.RUNTIME_INVISIBLE_TYPE_ANNOTATIONS;
        attributes[18] = AttributeStructures.RUNTIME_VISIBLE_TYPE_ANNOTATIONS;
        attributes[20] = AttributeStructures.ANNOTATION_DEFAULT;
        attributes[21] = AttributeStructures.BOOTSTRAP_METHOD;
        attributes[22] = AttributeStructures.METHOD_PARAMETERS;
        attributes[23] = AttributeStructures.MODULE;
        attributes[24] = AttributeStructures.MODULE_PACKAGE;
        attributes[25] = AttributeStructures.MODULE_MAIN_CLASS;
        attributes[26] = AttributeStructures.NEST_HOST;
        attributes[27] = AttributeStructures.NEST_MEMBER;
        attributes[28] = AttributeStructures.RECORD;
        attributes[29] = AttributeStructures.PERMITTED_SUBCLASSES;
        attributes[30] = AttributeStructures.CUSTOM;
        return attributes;
    }

    public static Structure attributeDispatcher(Object o, Structure[] structures) {
        if (!(o instanceof String name))
            throw new IllegalArgumentException("Attribute name must be a String");

        int index = switch (name) {
            case "ConstantValue" -> 0;
            case "Code" -> 1;
            case "StackMapTable" -> 2;
            case "Exceptions" -> 3;
            case "InnerClasses" -> 4;
            case "EnclosingMethod" -> 5;
            case "Synthetic" -> 6;
            case "Signature" -> 7;
            case "SourceFile" -> 8;
            case "SourceDebugExtension" -> 9;
            case "LineNumberTable" -> 10;
            case "LocalVariableTable" -> 11;
            case "LocalVariableTypeTable" -> 12;
            case "Deprecated" -> 13;
            case "RuntimeVisibleAnnotations" -> 14;
            case "RuntimeInvisibleAnnotations" -> 15;
            case "RuntimeVisibleParameterAnnotations" -> 16;
            case "RuntimeInvisibleParameterAnnotations" -> 17;
            case "RuntimeVisibleTypeAnnotations" -> 18;
            case "RuntimeInvisibleTypeAnnotations" -> 19;
            case "AnnotationDefault" -> 20;
            case "BootstrapMethods" -> 21;
            case "MethodParameters" -> 22;
            case "Module" -> 23;
            case "ModulePackages" -> 24;
            case "ModuleMainClass" -> 25;
            case "NestHost" -> 26;
            case "NestMembers" -> 27;
            case "Record" -> 28;
            case "PermittedSubclasses" -> 29;
            default -> 30;
        };

        if (index >= structures.length || structures[index] == null)
            throw new IllegalArgumentException("No structure registered for attribute: " + name);
        return structures[index];
    }

}
