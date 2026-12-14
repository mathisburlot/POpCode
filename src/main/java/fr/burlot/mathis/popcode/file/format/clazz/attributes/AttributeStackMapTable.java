package fr.burlot.mathis.popcode.file.format.clazz.attributes;

import fr.burlot.mathis.popcode.error.InvalidFormatException;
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
 * Describes stack-map frames used by the verifier to track local-variable and
 * operand-stack types at bytecode offsets.
 *
 * <pre>{@code
 * StackMapTable_attribute {
 *     u2 attribute_name_index;
 *     u4 attribute_length;
 *     u2 number_of_entries;
 *     stack_map_frame entries[number_of_entries];
 * }
 * }</pre>
 *
 * @see <a href="https://docs.oracle.com/javase/specs/jvms/se27/html/jvms-4.html#jvms-4.7.4">JVMS SE 27, §4.7.4: The StackMapTable Attribute</a>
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

    /** Creates the layout for stack-map frame entries. */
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
        // frame_type 0-63 encodes SAME directly and carries no extra fields.
        frames[0] = BASE_BUILDER.get().build(); // SAME
        // frame_type 64-127 encodes SAME_LOCALS_1_STACK_ITEM and its one stack item.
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
        // CHOP, SAME_FRAME_EXTENDED, and APPEND all carry offset_delta.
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
                        // APPEND frame types 252-254 encode one to three added locals.
                        i -> i - 251,
                        AttributeStackMapTable::verificationTypes,
                        AttributeStackMapTable::tagToVerification)
                .build(); // APPEND
        // FULL_FRAME explicitly stores counts and entries for both locals and stack.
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
            throw new InvalidFormatException("stack_map_frame.frame_type", null,
                    "must be an integer");

        if (!(o instanceof Integer))
            throw new InvalidFormatException("stack_map_frame.frame_type", o,
                    "must be an integer");

        int i = (int) o;

        // Compact SAME and SAME_LOCALS_1_STACK_ITEM frames encode their form in the tag range.
        if (i >= 0 && i < 64)
            return structures[0];

        if (i >= 64 && i < 128)
            return structures[1];

        // 247 is the extended form of SAME_LOCALS_1_STACK_ITEM.
        if (i == 247)
            return structures[2];

        // 248-250 are CHOP; 251 is SAME_FRAME_EXTENDED.
        if (i >= 248 && i < 251)
            return structures[3];

        if (i == 251)
            return structures[4];

        // 252-254 are APPEND; 255 is FULL_FRAME.
        if (i >= 252 && i < 255)
            return structures[5];

        if (i == 255)
            return structures[6];

        throw new InvalidFormatException("stack_map_frame.frame_type", i,
                "must be a supported frame_type");
    }

    private static Structure tagToVerification(Object o, Structure[] structures) {
        if (Objects.isNull(o))
            throw new InvalidFormatException("verification_type.tag", null,
                    "must be an integer");

        if (!(o instanceof Integer))
            throw new InvalidFormatException("verification_type.tag", o,
                    "must be an integer");

        int i = (int) o;
        // The JVM verification_type_info tags are contiguous and index this table directly:
        // 0=Top, 1=Integer, 2=Float, 3=Double, 4=Long, 5=Null,
        // 6=UninitializedThis, 7=Object, 8=Uninitialized.
        try {
            Objects.checkIndex(i, structures.length);
        } catch (IndexOutOfBoundsException e) {
            throw new InvalidFormatException("verification_type.tag", i,
                    "must identify a supported verification type");
        }
        return structures[i];
    }
}
