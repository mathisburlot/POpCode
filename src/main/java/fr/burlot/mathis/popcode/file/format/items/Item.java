package fr.burlot.mathis.popcode.file.format.items;

import org.jetbrains.annotations.NotNull;

/**
 * A named value associated with a parsed binary structure item.
 *
 * @param <T> value type
 */
public class Item<T> {

    private final String name;
    private final T value;

    /**
     * Creates an item with a name and value.
     *
     * @param name item name
     * @param value parsed value
     */
    public Item(@NotNull String name, T value) {
        this.name = name;
        this.value = value;
    }

    /**
     * Gets the item name.
     *
     * @return item name
     */
    public String getName() {
        return this.name;
    }

    /**
     * Gets the parsed value.
     *
     * @return item value
     */
    public T getValue() {
        return this.value;
    }
}
