package fr.burlot.mathis.popcode.file.format.items.type;

import fr.burlot.mathis.popcode.error.InvalidArgumentException;
import java.util.function.Function;

/**
 * Base type for items that represent arrays.
 *
 * <p>The array length is read from another named structure item and may be
 * transformed before use by a count modifier.</p>
 */
public abstract class ArrayItemType implements ItemType {

    /**
     * The count ref.
     */
    protected final String countRef;
    /**
     * The count modifier.
     */
    protected final Function<Integer, Integer> countModifier;

    /**
     * Creates an array item type.
     *
     * @param countRef name of the item that provides the array count
     * @param countModifier transforms the referenced count, or throws if invalid
     * @throws InvalidArgumentException if either argument is {@code null}
     */
    protected ArrayItemType(String countRef, Function<Integer, Integer> countModifier) {
        this.countRef = countRef;
        this.countModifier = countModifier;
        if (this.countModifier == null)
            throw new InvalidArgumentException("countModifier", null, "must not be null");
        if (this.countRef == null)
            throw new InvalidArgumentException("countRef", null, "must not be null");
    }
}
