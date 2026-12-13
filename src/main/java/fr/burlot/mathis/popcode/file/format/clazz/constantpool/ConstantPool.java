package fr.burlot.mathis.popcode.file.format.clazz.constantpool;

import fr.burlot.mathis.popcode.file.format.Structure;

import java.util.Objects;

public class ConstantPool {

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

    public static Structure dispatch(Object o, Structure[] structures) {
        if (Objects.isNull(o))
            throw new IllegalArgumentException("tag is null");

        if (!(o instanceof Integer tag))
            throw new IllegalArgumentException("tag is not an integer");

        if (tag < 0 || tag >= structures.length || structures[tag] == null)
            throw new IllegalArgumentException("Unsupported constant pool tag: " + tag);
        return structures[tag];
    }

}
