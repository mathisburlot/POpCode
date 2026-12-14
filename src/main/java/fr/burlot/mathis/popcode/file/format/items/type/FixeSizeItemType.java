package fr.burlot.mathis.popcode.file.format.items.type;

import fr.burlot.mathis.popcode.error.InvalidArgumentException;

/**
 * Describes a primitive item with a fixed, byte-aligned width.
 *
 * <p>The predefined {@link #U1}, {@link #U2} and {@link #U4} constants match
 * the unsigned 1-, 2- and 4-byte values used in JVM class files.</p>
 *
 * @param size item width in bytes
 */
public record FixeSizeItemType(int size) implements ItemType {

    /** One-byte unsigned item type. */
    public static final FixeSizeItemType U1 = new FixeSizeItemType(1);
    /** Two-byte unsigned item type. */
    public static final FixeSizeItemType U2 = new FixeSizeItemType(2);
    /** Four-byte unsigned item type. */
    public static final FixeSizeItemType U4 = new FixeSizeItemType(4);

    /**
     * Rejects widths that cannot describe a non-empty item.
     *
     * @throws InvalidArgumentException if {@code size} is zero or negative
     */
    public FixeSizeItemType {
        if (size <= 0)
            throw new InvalidArgumentException("size", size, "must be greater than 0");
    }
}
