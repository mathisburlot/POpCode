package fr.burlot.mathis.popcode.file.format.clazz.constantpool;

import fr.burlot.mathis.popcode.error.InvalidFormatException;
import fr.burlot.mathis.popcode.file.format.Structure;

import java.util.Objects;

/**
 * Provides Java class-file constant-pool structure definitions.
 *
 * <p>Constant-pool entries are distinguished by their JVM tag value. Each tag
 * maps to the structure that describes the bytes following that tag.</p>
 *
 * <pre>{@code
 * u2 constant_pool_count;
 * cp_info constant_pool[constant_pool_count - 1];
 * }</pre>
 *
 * @see <a href="https://docs.oracle.com/javase/specs/jvms/se27/html/jvms-4.html#jvms-4.4">JVMS SE 27, §4.4: The Constant Pool</a>
 */
public class ConstantPool {

    /** Creates the helper used to build and dispatch constant-pool layouts. */
    public ConstantPool() {}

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

    /**
     * Builds the tag-to-structure map used for constant-pool entries.
     *
     * @return array indexed by a JVM constant-pool tag
     */
    public static Structure[] constantPoolStructures() {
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

    /**
     * Selects the structure for a constant-pool tag.
     *
     * @param o parsed tag value
     * @param structures structures indexed by JVM constant-pool tag
     * @return structure matching {@code o}
     * @throws fr.burlot.mathis.popcode.error.InvalidFormatException
     *         if the tag is missing or unsupported
     */
    public static Structure dispatch(Object o, Structure[] structures) {
        if (Objects.isNull(o))
            throw new InvalidFormatException("constant_pool.tag", null, "must be an integer");

        if (!(o instanceof Integer tag))
            throw new InvalidFormatException("constant_pool.tag", o, "must be an integer");

        if (tag < 0 || tag >= structures.length || structures[tag] == null)
            throw new InvalidFormatException("constant_pool.tag", tag,
                    "must identify a supported constant pool entry");
        return structures[tag];
    }

}
