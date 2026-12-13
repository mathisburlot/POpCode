package fr.burlot.mathis.popcode.file.format.clazz.attributes;

import fr.burlot.mathis.popcode.file.format.Structure;
import fr.burlot.mathis.popcode.file.format.StructureBuilder;
import fr.burlot.mathis.popcode.file.format.clazz.attributes.verification.ClassicVerificationStructure;
import fr.burlot.mathis.popcode.file.format.clazz.attributes.verification.ObjectVerification;
import fr.burlot.mathis.popcode.file.format.clazz.attributes.verification.UninitializedVerification;
import fr.burlot.mathis.popcode.file.format.items.StructureItem;
import fr.burlot.mathis.popcode.file.format.items.type.FixeSizeItemType;
import fr.burlot.mathis.popcode.file.format.items.type.StructArrayItemType;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;
import java.util.function.Supplier;

/**
 * StackMapTable_attribute {
 *     u2 attribute_name_index;
 *     u4 attribute_length;
 *     u2 number_of_entries;
 *     stack_map_frame entries[number_of_entries];
 * }
 */
public class AttributeStackMapTable extends AbstractAttributeStructure {

    private static final StructureItem FRAME_TYPE = new StructureItem("frame_type", FixeSizeItemType.U1);
    private static final Supplier<StructureBuilder> BASE_BUILDER = () -> StructureBuilder.create().withItem(FRAME_TYPE);

    private static final Structure TOP_VARIABLE = new ClassicVerificationStructure();
    private static final Structure INTEGER_VARIABLE = new ClassicVerificationStructure();
    private static final Structure FLOAT_VARIABLE = new ClassicVerificationStructure();
    private static final Structure LONG_VARIABLE = new ClassicVerificationStructure();
    private static final Structure DOUBLE_VARIABLE = new ClassicVerificationStructure();
    private static final Structure NULL_VARIABLE = new ClassicVerificationStructure();
    private static final Structure UNINITIALIZED_THIS_VARIABLE = new ClassicVerificationStructure();
    private static final Structure OBJECT_VARIABLE = new ObjectVerification();
    private static final Structure UNINITIALIZED_VARIABLE = new UninitializedVerification();

    public AttributeStackMapTable() {
        super(4);
    }

    @Override
    protected void build() {
        this.items[2] = new StructureItem("number_of_entries", FixeSizeItemType.U2);
        this.items[3] = new StructureItem("entries",
                new StructArrayItemType("number_of_entries",
                        i -> i,
                        AttributeStackMapTable::stackMapFrames,
                        AttributeStackMapTable::dispatchFrame));
    }

    private static Structure @NotNull [] stackMapFrames() {
        Structure[] frames = new Structure[7];
        frames[0] = BASE_BUILDER.get().build(); // SAME
        frames[1] = BASE_BUILDER.get()
                .withArray("stack",
                        "frame_type" /*ignored during parsing*/,
                        _ -> 1,
                        AttributeStackMapTable::verificationTypes,
                        AttributeStackMapTable::tagToVerification)
                .build(); // SAME_LOCALS_1_STACK_ITEM
        frames[2] = BASE_BUILDER.get()
                .withItem("offset_delta", FixeSizeItemType.U2)
                .withArray("stack",
                        "frame_type" /*ignored during parsing*/,
                        _ -> 1,
                        AttributeStackMapTable::verificationTypes,
                        AttributeStackMapTable::tagToVerification)
                .build(); // SAME_LOCALS_1_STACK_ITEM_EXTENDED
        frames[3] = BASE_BUILDER.get()
                .withItem("offset_delta", FixeSizeItemType.U2)
                .build(); // CHOP
        frames[4] = BASE_BUILDER.get()
                .withItem("offset_delta", FixeSizeItemType.U2)
                .build(); // SAME_FRAME_EXTENDED
        frames[5] = BASE_BUILDER.get()
                .withItem("offset_delta", FixeSizeItemType.U2)
                .withArray("locals",
                        "frame_type" /* Not ignored during parsing */,
                        i -> i - 251,
                        AttributeStackMapTable::verificationTypes,
                        AttributeStackMapTable::tagToVerification)
                .build(); // APPEND
        frames[6] = BASE_BUILDER.get()
                .withItem("offset_delta", FixeSizeItemType.U2)
                .withItem("number_of_locals", FixeSizeItemType.U2)
                .withArray("locals",
                        "number_of_locals" /* Not ignored during parsing */,
                        i -> i,
                        AttributeStackMapTable::verificationTypes,
                        AttributeStackMapTable::tagToVerification)
                .withItem("number_of_stack_items", FixeSizeItemType.U2)
                .withArray("stack",
                        "number_of_stack_items" /* Not ignored during parsing */,
                        i -> i,
                        AttributeStackMapTable::verificationTypes,
                        AttributeStackMapTable::tagToVerification)
                .build(); // FULL_FRAME
        return frames;
    }

    private static Structure[] verificationTypes() {
        Structure[] verificationTypes = new Structure[9];
        verificationTypes[0] = TOP_VARIABLE;
        verificationTypes[1] = INTEGER_VARIABLE;
        verificationTypes[2] = FLOAT_VARIABLE;
        verificationTypes[3] = LONG_VARIABLE;
        verificationTypes[4] = DOUBLE_VARIABLE;
        verificationTypes[5] = NULL_VARIABLE;
        verificationTypes[6] = UNINITIALIZED_THIS_VARIABLE;
        verificationTypes[7] = OBJECT_VARIABLE;
        verificationTypes[8] = UNINITIALIZED_VARIABLE;
        return verificationTypes;
    }

    private static Structure dispatchFrame(Object o, Structure[] structures) {
        if (Objects.isNull(o))
            throw new IllegalArgumentException();

        if (!(o instanceof Integer))
            throw new IllegalArgumentException();

        int i = (int) o;

        if (i >= 0 && i < 64)
            return structures[0];

        if (i >= 64 && i < 128)
            return structures[1];

        if (i == 247)
            return structures[2];

        if (i >= 248 && i < 251)
            return structures[3];

        if (i == 251)
            return structures[4];

        if (i >= 252 && i < 255)
            return structures[5];

        if (i == 255)
            return structures[6];

        throw new IllegalArgumentException();
    }

    private static Structure tagToVerification(Object o, Structure[] structures) {
        if (Objects.isNull(o))
            throw new IllegalArgumentException();

        if (!(o instanceof Integer))
            throw new IllegalArgumentException();

        int i = (int) o;
        Objects.checkIndex(i, structures.length);
        return structures[i];
    }
}
