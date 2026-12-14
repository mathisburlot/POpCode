package fr.burlot.mathis.popcode.file.format.items.type;

import fr.burlot.mathis.popcode.error.InvalidArgumentException;
import java.util.function.Function;

/**
 * Describes an array of fixed-size primitive values.
 *
 * <p>The count is obtained from a named item in the enclosing structure and
 * adjusted by the supplied modifier.</p>
 */
public class PrimitiveArrayItemType extends ArrayItemType {

    private final FixeSizeItemType itemType;

    /**
     * Creates an array type for values that all use the same fixed-width type.
     *
     * @param countRef name of the item containing the array count
     * @param countModifier transforms the stored count into the element count
     * @param itemType type and width of each element
     * @throws InvalidArgumentException if {@code itemType} is {@code null}
     */
    public PrimitiveArrayItemType(String countRef, Function<Integer, Integer> countModifier, FixeSizeItemType itemType) {
        super(countRef, countModifier);
        this.itemType = itemType;
        if (this.itemType == null)
            throw new InvalidArgumentException("itemType", null, "must not be null");
    }

    @Override
    public String toString() {
        return "PrimitiveArrayItemType{" +
                "itemType=" + itemType +
                ", countRef='" + countRef + '\'' +
                '}';
    }
}
