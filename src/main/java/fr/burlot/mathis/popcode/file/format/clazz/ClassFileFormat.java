package fr.burlot.mathis.popcode.file.format.clazz;

import fr.burlot.mathis.popcode.file.format.FileFormat;
import fr.burlot.mathis.popcode.file.format.Structure;
import fr.burlot.mathis.popcode.file.format.StructureBuilder;
import fr.burlot.mathis.popcode.file.format.clazz.attributes.AttributeStructures;
import fr.burlot.mathis.popcode.file.format.clazz.constantpool.*;
import fr.burlot.mathis.popcode.file.format.clazz.field.FieldStructure;
import fr.burlot.mathis.popcode.file.format.items.type.FixeSizeItemType;

/**
 * Describes the binary layout of a JVM class-file.
 *
 * <pre>{@code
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
 * }</pre>
 *
 * @see <a href="https://docs.oracle.com/javase/specs/jvms/se27/html/jvms-4.html#jvms-4.1">JVMS SE 27, §4.1: The ClassFile Structure</a>
 */
public class ClassFileFormat extends FileFormat {

    private ClassFileFormat(Structure structure) {
        super(structure);
    }

    /**
     * Creates the structure describing a Java {@code .class} file.
     *
     * <p>The layout follows the JVM class-file header, constant pool, fields,
     * methods and class attributes.</p>
     *
     * @return a class-file format with its complete structure layout
     */
    public static ClassFileFormat create() {
        Structure structure = StructureBuilder.create()
                .withItem("magic", FixeSizeItemType.U4)
                .withItem("minor_version", FixeSizeItemType.U2)
                .withItem("major_version", FixeSizeItemType.U2)
                .withItem("constant_pool_count", FixeSizeItemType.U2)
                .withArray("constant_pool",
                        "constant_pool_count",
                        i -> i - 1,
                        ConstantPool::constantPoolStructures,
                        ConstantPool::dispatch)
                .withItem("access_flags", FixeSizeItemType.U2)
                .withItem("this_class", FixeSizeItemType.U2)
                .withItem("super_class", FixeSizeItemType.U2)
                .withItem("interfaces_count", FixeSizeItemType.U2)
                .withArray("interfaces", "interfaces_count", new FixeSizeItemType(2))
                .withItem("fields_count", FixeSizeItemType.U2)
                .withArray("fields", "fields_count", new FieldStructure())
                .withItem("methods_count", FixeSizeItemType.U2)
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
                ).withItem("attributes_count", FixeSizeItemType.U2)
                .withArray("attributes",
                        "attributes_count",
                        AttributeStructures::attributes,
                        AttributeStructures::attributeDispatcher)
                .build();
        return new ClassFileFormat(structure);
    }

    @Override
    public String toString() {
        return "ClassFileFormat{" +
                "structure=" + structure +
                '}';
    }
}
