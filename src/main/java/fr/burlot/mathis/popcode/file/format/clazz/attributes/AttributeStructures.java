package fr.burlot.mathis.popcode.file.format.clazz.attributes;

import fr.burlot.mathis.popcode.error.InvalidFormatException;
import fr.burlot.mathis.popcode.file.format.Structure;
import fr.burlot.mathis.popcode.file.format.StructureBuilder;
import fr.burlot.mathis.popcode.file.format.clazz.attributes.annotation.AnnotationElementValueStructures;
import fr.burlot.mathis.popcode.file.format.items.type.FixeSizeItemType;

import java.util.function.Supplier;

/**
 * Registry of layouts for Java class-file attribute entries.
 *
 * <p>The constants describe attribute bodies by attribute name, and the
 * dispatch method selects the body layout from the resolved attribute name.
 * Each registered layout includes the common attribute header.</p>
 */
public class AttributeStructures {

    /** Creates the attribute-layout registry. */
    public AttributeStructures() {}

    private static final Supplier<StructureBuilder> BASE_BUILDER = () -> StructureBuilder.create()
            .withItems(AbstractAttributeStructure.ATTRIBUTE_NAME_INDEX, AbstractAttributeStructure.ATTRIBUTE_LENGTH);

    /**
     * {@code ConstantValue} payload: {@code u2 constantvalue_index}.
     *
     * @see <a href="https://docs.oracle.com/javase/specs/jvms/se27/html/jvms-4.html#jvms-4.7.2">JVMS SE 27, §4.7.2</a>
     */
    public static final Structure CONSTANT_VALUE = BASE_BUILDER.get()
            .withItem("constantvalue_index", FixeSizeItemType.U2)
            .build();
    /**
     * Layout of the {@code Code} attribute, including bytecode and handlers.
     *
     * @see AttributeCode
     * @see <a href="https://docs.oracle.com/javase/specs/jvms/se27/html/jvms-4.html#jvms-4.7.3">JVMS SE 27, §4.7.3</a>
     */
    public static final Structure CODE = new AttributeCode();
    /**
     * Layout of the {@code StackMapTable} verifier frames.
     *
     * @see AttributeStackMapTable
     * @see <a href="https://docs.oracle.com/javase/specs/jvms/se27/html/jvms-4.html#jvms-4.7.4">JVMS SE 27, §4.7.4</a>
     */
    public static final Structure STACK_MAP_TABLE = new AttributeStackMapTable();
    /**
     * {@code Exceptions} payload: {@code u2 number_of_exceptions} followed by
     * that many {@code u2 exception_index} entries.
     *
     * @see <a href="https://docs.oracle.com/javase/specs/jvms/se27/html/jvms-4.html#jvms-4.7.5">JVMS SE 27, §4.7.5</a>
     */
    public static final Structure EXCEPTION = BASE_BUILDER.get()
            .withItem("number_of_exceptions", FixeSizeItemType.U2)
            .withArray("exception_index_table", "number_of_exceptions", FixeSizeItemType.U2)
            .build();
    /**
     * Layout of the {@code InnerClasses} class metadata.
     *
     * @see AttributeInnerClass
     * @see <a href="https://docs.oracle.com/javase/specs/jvms/se27/html/jvms-4.html#jvms-4.7.6">JVMS SE 27, §4.7.6</a>
     */
    public static final Structure INNER_CLASSES = new AttributeInnerClass();
    /**
     * {@code EnclosingMethod} payload: {@code u2 class_index} and
     * {@code u2 method_index}.
     *
     * @see <a href="https://docs.oracle.com/javase/specs/jvms/se27/html/jvms-4.html#jvms-4.7.7">JVMS SE 27, §4.7.7</a>
     */
    public static final Structure ENCLOSING_METHOD = BASE_BUILDER.get()
            .withItem("class_index", FixeSizeItemType.U2)
            .withItem("method_index", FixeSizeItemType.U2)
            .build();
    /**
     * Header-only layout of the marker {@code Synthetic} attribute
     * ({@code attribute_length} is zero).
     *
     * @see <a href="https://docs.oracle.com/javase/specs/jvms/se27/html/jvms-4.html#jvms-4.7.8">JVMS SE 27, §4.7.8</a>
     */
    public static final Structure SYNTHETIC = BASE_BUILDER.get().build();
    /**
     * {@code Signature} payload: {@code u2 signature_index}.
     *
     * @see <a href="https://docs.oracle.com/javase/specs/jvms/se27/html/jvms-4.html#jvms-4.7.9">JVMS SE 27, §4.7.9</a>
     */
    public static final Structure SIGNATURE_INDEX = BASE_BUILDER.get()
            .withItem("signature_index", FixeSizeItemType.U2).build();
    /**
     * {@code SourceFile} payload: {@code u2 sourcefile_index}.
     *
     * @see <a href="https://docs.oracle.com/javase/specs/jvms/se27/html/jvms-4.html#jvms-4.7.10">JVMS SE 27, §4.7.10</a>
     */
    public static final Structure SOURCE_FILE_INDEX = BASE_BUILDER.get()
            .withItem("sourcefile_index", FixeSizeItemType.U2).build();
    /**
     * {@code SourceDebugExtension} payload: {@code attribute_length} bytes of
     * debugging-extension data.
     *
     * @see <a href="https://docs.oracle.com/javase/specs/jvms/se27/html/jvms-4.html#jvms-4.7.11">JVMS SE 27, §4.7.11</a>
     */
    public static final Structure SOURCE_DEBUG_EXTENTION = BASE_BUILDER.get()
            .withArray("debug_extension", "attribute_length", FixeSizeItemType.U1).build();
    /**
     * Layout mapping method bytecode offsets to source lines.
     *
     * @see AttributeLineNumberTable
     * @see <a href="https://docs.oracle.com/javase/specs/jvms/se27/html/jvms-4.html#jvms-4.7.12">JVMS SE 27, §4.7.12</a>
     */
    public static final Structure LINE_NUMBER_TABLE = new AttributeLineNumberTable();
    /**
     * Layout of local-variable names, descriptors and scopes.
     *
     * @see AttributeLocalVariableTable
     * @see <a href="https://docs.oracle.com/javase/specs/jvms/se27/html/jvms-4.html#jvms-4.7.13">JVMS SE 27, §4.7.13</a>
     */
    public static final Structure LOCAL_VARIABLE_TABLE = new AttributeLocalVariableTable();
    /**
     * Layout of generic local-variable signatures and scopes.
     *
     * @see AttributeLocalVariableTypeTable
     * @see <a href="https://docs.oracle.com/javase/specs/jvms/se27/html/jvms-4.html#jvms-4.7.14">JVMS SE 27, §4.7.14</a>
     */
    public static final Structure LOCAL_VARIABLE_TYPE_TABLE = new AttributeLocalVariableTypeTable();
    /**
     * Header-only layout of the marker {@code Deprecated} attribute
     * ({@code attribute_length} is zero).
     *
     * @see <a href="https://docs.oracle.com/javase/specs/jvms/se27/html/jvms-4.html#jvms-4.7.15">JVMS SE 27, §4.7.15</a>
     */
    public static final Structure DEPRECATED = BASE_BUILDER.get().build();
    /**
     * Layout of runtime-visible annotations.
     *
     * @see AttributeAnnotations
     * @see <a href="https://docs.oracle.com/javase/specs/jvms/se27/html/jvms-4.html#jvms-4.7.16">JVMS SE 27, §4.7.16</a>
     */
    public static final Structure RUNTIME_VISIBLE_ANNOTATIONS = new AttributeAnnotations();
    /**
     * Layout of runtime-invisible annotations.
     *
     * @see AttributeAnnotations
     * @see <a href="https://docs.oracle.com/javase/specs/jvms/se27/html/jvms-4.html#jvms-4.7.17">JVMS SE 27, §4.7.17</a>
     */
    public static final Structure RUNTIME_INVISIBLE_ANNOTATIONS = new AttributeAnnotations();
    /**
     * Layout of runtime-visible parameter annotations.
     *
     * @see AttributeRuntimeParameterAnnotations
     * @see <a href="https://docs.oracle.com/javase/specs/jvms/se27/html/jvms-4.html#jvms-4.7.18">JVMS SE 27, §4.7.18</a>
     */
    public static final Structure RUNTIME_VISIBLE_PARAMETER_ANNOTATIONS = new AttributeRuntimeParameterAnnotations();
    /**
     * Layout of runtime-invisible parameter annotations.
     *
     * @see AttributeRuntimeParameterAnnotations
     * @see <a href="https://docs.oracle.com/javase/specs/jvms/se27/html/jvms-4.html#jvms-4.7.19">JVMS SE 27, §4.7.19</a>
     */
    public static final Structure RUNTIME_INVISIBLE_PARAMETER_ANNOTATIONS = new AttributeRuntimeParameterAnnotations();
    /**
     * Layout of runtime-visible type annotations.
     *
     * @see AttributeTypeAnnotations
     * @see <a href="https://docs.oracle.com/javase/specs/jvms/se27/html/jvms-4.html#jvms-4.7.20">JVMS SE 27, §4.7.20</a>
     */
    public static final Structure RUNTIME_VISIBLE_TYPE_ANNOTATIONS = new AttributeTypeAnnotations();
    /**
     * Layout of runtime-invisible type annotations.
     *
     * @see AttributeTypeAnnotations
     * @see <a href="https://docs.oracle.com/javase/specs/jvms/se27/html/jvms-4.html#jvms-4.7.21">JVMS SE 27, §4.7.21</a>
     */
    public static final Structure RUNTIME_INVISIBLE_TYPE_ANNOTATIONS = new AttributeTypeAnnotations();
    /**
     * {@code AnnotationDefault} payload: one {@code element_value} structure.
     *
     * @see AnnotationElementValueStructures
     * @see <a href="https://docs.oracle.com/javase/specs/jvms/se27/html/jvms-4.html#jvms-4.7.22">JVMS SE 27, §4.7.22</a>
     */
    public static final Structure ANNOTATION_DEFAULT = BASE_BUILDER.get()
            .withArray("default_value",
                    "attribute_length" /*ignore*/,
                    _ -> 1,
                    AnnotationElementValueStructures::elementValues,
                    AnnotationElementValueStructures::dispatcher)
            .build();
    /**
     * Layout of bootstrap method handles and their arguments.
     *
     * @see AttributeBootstrapMethod
     * @see <a href="https://docs.oracle.com/javase/specs/jvms/se27/html/jvms-4.html#jvms-4.7.23">JVMS SE 27, §4.7.23</a>
     */
    public static final Structure BOOTSTRAP_METHOD = new AttributeBootstrapMethod();
    /**
     * {@code MethodParameters} payload: a {@code u1 parameters_count} followed
     * by that many {@code {u2 name_index; u2 access_flags;}} entries.
     *
     * @see <a href="https://docs.oracle.com/javase/specs/jvms/se27/html/jvms-4.html#jvms-4.7.24">JVMS SE 27, §4.7.24</a>
     */
    public static final Structure METHOD_PARAMETERS = BASE_BUILDER.get()
            .withItem("parameters_count", FixeSizeItemType.U1)
            .withArray("parameters", "parameters_count", StructureBuilder.create()
                    .withItem("name_index", FixeSizeItemType.U2)
                    .withItem("access_flag", FixeSizeItemType.U2)
                    .build()
            ).build();
    /**
     * Layout of module name, flags, version and requires/exports/opens/uses/
     * provides tables.
     *
     * @see AttributeModule
     * @see <a href="https://docs.oracle.com/javase/specs/jvms/se27/html/jvms-4.html#jvms-4.7.25">JVMS SE 27, §4.7.25</a>
     */
    public static final Structure MODULE = new AttributeModule();
    /**
     * {@code ModulePackages} payload: {@code u2 package_count} followed by
     * that many {@code u2 package_index} entries.
     *
     * @see <a href="https://docs.oracle.com/javase/specs/jvms/se27/html/jvms-4.html#jvms-4.7.26">JVMS SE 27, §4.7.26</a>
     */
    public static final Structure MODULE_PACKAGE = BASE_BUILDER.get()
            .withItem("package_count", FixeSizeItemType.U2)
            .withArray("package_index", "package_count", FixeSizeItemType.U2)
            .build();
    /**
     * {@code ModuleMainClass} payload: {@code u2 main_class_index}.
     *
     * @see <a href="https://docs.oracle.com/javase/specs/jvms/se27/html/jvms-4.html#jvms-4.7.27">JVMS SE 27, §4.7.27</a>
     */
    public static final Structure MODULE_MAIN_CLASS = BASE_BUILDER.get()
            .withItem("main_class_index", FixeSizeItemType.U2)
            .build();
    /**
     * {@code NestHost} payload: {@code u2 host_class_index}.
     *
     * @see <a href="https://docs.oracle.com/javase/specs/jvms/se27/html/jvms-4.html#jvms-4.7.28">JVMS SE 27, §4.7.28</a>
     */
    public static final Structure NEST_HOST = BASE_BUILDER.get()
            .withItem("host_class_index", FixeSizeItemType.U2)
            .build();
    /**
     * {@code NestMembers} payload: {@code u2 number_of_classes} followed by
     * that many {@code u2 classes} indices.
     *
     * @see <a href="https://docs.oracle.com/javase/specs/jvms/se27/html/jvms-4.html#jvms-4.7.29">JVMS SE 27, §4.7.29</a>
     */
    public static final Structure NEST_MEMBER = BASE_BUILDER.get()
            .withItem("number_of_classes", FixeSizeItemType.U2)
            .withArray("classes", "number_of_classes", FixeSizeItemType.U2)
            .build();
    /**
     * Layout of record components and their nested attributes.
     *
     * @see AttributeRecord
     * @see <a href="https://docs.oracle.com/javase/specs/jvms/se27/html/jvms-4.html#jvms-4.7.30">JVMS SE 27, §4.7.30</a>
     */
    public static final Structure RECORD = new AttributeRecord();
    /**
     * {@code PermittedSubclasses} payload: {@code u2 number_of_classes}
     * followed by that many {@code u2 classes} indices.
     *
     * @see <a href="https://docs.oracle.com/javase/specs/jvms/se27/html/jvms-4.html#jvms-4.7.31">JVMS SE 27, §4.7.31</a>
     */
    public static final Structure PERMITTED_SUBCLASSES = BASE_BUILDER.get()
            .withItem("number_of_classes", FixeSizeItemType.U2)
            .withArray("classes", "number_of_classes", FixeSizeItemType.U2)
            .build();
    /**
     * Layout for an unrecognized attribute, retaining {@code attribute_length}
     * raw payload bytes.
     *
     * @see <a href="https://docs.oracle.com/javase/specs/jvms/se27/html/jvms-4.html#jvms-4.7.1">JVMS SE 27, §4.7.1: Defining and Naming New Attributes</a>
     */
    public static final Structure CUSTOM = BASE_BUILDER.get()
            .withArray("info", "attribute_length", FixeSizeItemType.U1)
            .build();

    /**
     * Returns the attribute layouts indexed by the registry's dispatch values.
     *
     * @return layouts for the supported standard attributes and custom data
     */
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

    /**
     * Chooses the layout for an attribute using its resolved name.
     *
     * @param o resolved attribute name from {@code attribute_name_index}
     * @param structures layouts returned by {@link #attributes()}
     * @return matching standard layout, or the custom-attribute layout for an
     *         unrecognized name
     * @throws InvalidFormatException if {@code o} is not a string or the
     *         selected layout is unavailable
     */
    public static Structure attributeDispatcher(Object o, Structure[] structures) {
        if (!(o instanceof String name))
            throw new InvalidFormatException("attribute_name", o, "must be a string");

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
            // JVMS §4.7.1 permits user-defined attributes; preserve unknown payloads as raw bytes.
            default -> 30;
        };

        if (index >= structures.length || structures[index] == null)
            throw new InvalidFormatException("attribute_name", name,
                    "must identify a registered attribute structure");
        return structures[index];
    }

}
