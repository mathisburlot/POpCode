package fr.burlot.mathis.popcode.file.format.clazz;

import fr.burlot.mathis.popcode.file.format.FileFormat;
import fr.burlot.mathis.popcode.file.format.Structure;
import fr.burlot.mathis.popcode.file.format.StructureBuilder;
import fr.burlot.mathis.popcode.file.format.clazz.attributes.AttributeStructures;
import fr.burlot.mathis.popcode.file.format.clazz.constantpool.*;
import fr.burlot.mathis.popcode.file.format.clazz.field.FieldStructure;
import fr.burlot.mathis.popcode.file.format.items.type.FixeSizeItemType;

/**
 * ClassFile {
 *     u4             magic;
 *     u2             minor_version;
 *     u2             major_version;
 *     u2             constant_pool_count;
 *     cp_info        constant_pool[constant_pool_count-1];
 *     u2             access_flags;
 *     u2             this_class;
 *     u2             super_class;
 *     u2             interfaces_count;
 *     u2             interfaces[interfaces_count];
 *     u2             fields_count;
 *     field_info     fields[fields_count];
 *     u2             methods_count;
 *     method_info    methods[methods_count];
 *     u2             attributes_count;
 *     attribute_info attributes[attributes_count];
 * }
 */
public class ClassFileFormat extends FileFormat {

    private static final ConstantStructure CONSTANT_UTF8 = new ConstantUtf8();
    private static final ConstantStructure CONSTANT_INTEGER = new ConstantNumber();
    private static final ConstantStructure CONSTANT_FLOAT = new ConstantNumber();
    private static final ConstantStructure CONSTANT_LONG = new ConstantLargeNumber();
    private static final ConstantStructure CONSTANT_DOUBLE = new ConstantLargeNumber();
    private static final ConstantStructure CONSTANT_CLASS = new ConstantClass();
    private static final ConstantStructure CONSTANT_STRING = new ConstantString();
    private static final ConstantStructure CONSTANT_FIELDREF = new ConstantRef();
    private static final ConstantStructure CONSTANT_METHODREF = new ConstantRef();
    private static final ConstantStructure CONSTANT_INTERFACE_METHODREF = new ConstantRef();
    private static final ConstantStructure CONSTANT_NAME_AND_TYPE = new ConstantNameAndType();
    private static final ConstantStructure CONSTANT_METHOD_HANDLE = new ConstantMethodHandle();
    private static final ConstantStructure CONSTANT_METHOD_TYPE = new ConstantMethodType();
    private static final ConstantStructure CONSTANT_DYNAMIC = new ConstantDynamic();
    private static final ConstantStructure CONSTANT_INVOKE_DYNAMIC = new ConstantDynamic();
    private static final ConstantStructure CONSTANT_MODULE = new ConstantModule();
    private static final ConstantStructure CONSTANT_PACKAGE = new ConstantPackage();

    private ClassFileFormat(Structure structure) {
        super(structure);
    }

    public static ClassFileFormat create() {
        Structure structure = StructureBuilder.create()
                .withItem("magic", 4)
                .withItem("minor_version", 2)
                .withItem("major_version", 2)
                .withItem("constant_pool_count", 2)
                .withArray("constant_pool",
                        "constant_pool_count",
                        i -> i - 1,
                        ClassFileFormat::constantPoolStructures,
                        (tag, structures) -> {
                            int tagValue = (int) tag;
                            if (tagValue < 0 || tagValue >= structures.length || structures[tagValue] == null)
                                throw new IllegalArgumentException("Unsupported constant pool tag: " + tagValue);
                            return structures[tagValue];
                        })
                .withItem("access_flags", 2)
                .withItem("this_class", 2)
                .withItem("super_class", 2)
                .withItem("interfaces_count", 2)
                .withArray("interfaces", "interfaces_count", new FixeSizeItemType(2))
                .withItem("fields_count", 2)
                .withArray("fields", "fields_count", new FieldStructure())
                .withItem("methods_count", 2)
                .withArray("methods", "methods_count", StructureBuilder.create()
                        .withItem("access_flags", FixeSizeItemType.U2)
                        .withItem("name_index", FixeSizeItemType.U2)
                        .withItem("descriptor_index", FixeSizeItemType.U2)
                        .withItem("attributes_count", FixeSizeItemType.U2)
                        .withArray("attributes",
                                "attributes_count",
                                AttributeStructures::attributes,
                                AttributeStructures::attributeDispatcher)
                        .build()
                ).withItem("attributes_count", 2)
                .withArray("attributes",
                        "attributes_count",
                        AttributeStructures::attributes,
                        AttributeStructures::attributeDispatcher)
                .build();
        return new ClassFileFormat(structure);
    }

    private static Structure[] constantPoolStructures() {
        Structure[] structures = new Structure[21];
        structures[1] = CONSTANT_UTF8;
        structures[3] = CONSTANT_INTEGER;
        structures[4] = CONSTANT_FLOAT;
        structures[5] = CONSTANT_LONG;
        structures[6] = CONSTANT_DOUBLE;
        structures[7] = CONSTANT_CLASS;
        structures[8] = CONSTANT_STRING;
        structures[9] = CONSTANT_FIELDREF;
        structures[10] = CONSTANT_METHODREF;
        structures[11] = CONSTANT_INTERFACE_METHODREF;
        structures[12] = CONSTANT_NAME_AND_TYPE;
        structures[15] = CONSTANT_METHOD_HANDLE;
        structures[16] = CONSTANT_METHOD_TYPE;
        structures[17] = CONSTANT_DYNAMIC;
        structures[18] = CONSTANT_INVOKE_DYNAMIC;
        structures[19] = CONSTANT_MODULE;
        structures[20] = CONSTANT_PACKAGE;
        return structures;
    }

    @Override
    public String toString() {
        return "ClassFileFormat{" +
                "structure=" + structure +
                '}';
    }
}
