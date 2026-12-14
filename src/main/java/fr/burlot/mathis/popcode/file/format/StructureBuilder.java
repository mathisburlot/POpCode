package fr.burlot.mathis.popcode.file.format;

import fr.burlot.mathis.popcode.file.format.items.StructureItem;
import fr.burlot.mathis.popcode.file.format.items.type.FixeSizeItemType;
import fr.burlot.mathis.popcode.file.format.items.type.ItemType;
import fr.burlot.mathis.popcode.file.format.items.type.PrimitiveArrayItemType;
import fr.burlot.mathis.popcode.file.format.items.type.StructArrayItemType;
import org.jetbrains.annotations.NotNull;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;

/**
 * Builds a {@link Structure} by adding fixed-size fields and arrays.
 *
 * <p>The builder is stateful and reusable: every {@code with...} method adds
 * declarations to this builder and returns it for method chaining.</p>
 */
public class StructureBuilder {

    private final List<StructureItem> items;

    private StructureBuilder() {
        this(new LinkedList<>());
    }

    private StructureBuilder(List<StructureItem> items) {
        this.items = items;
    }

    /**
     * Creates an empty structure builder.
     *
     * @return a new builder
     */
    @NotNull
    public static StructureBuilder create() {
        return new StructureBuilder();
    }

    /**
     * Adds a fixed-size item whose size is expressed in bytes.
     *
     * @param name item name
     * @param size item size in bytes
     * @return this builder
     */
    @NotNull
    public StructureBuilder withItem(@NotNull String name, int size) {
        return withItem(new StructureItem(name, new FixeSizeItemType(size)));
    }

    /**
     * Adds a named item with a specific item type.
     *
     * @param name item name
     * @param itemType encoding and size description
     * @return this builder
     */
    @NotNull
    public StructureBuilder withItem(@NotNull String name, @NotNull ItemType itemType) {
        return withItem(new StructureItem(name, itemType));
    }

    /**
     * Adds an existing structure item.
     *
     * @param item item to add
     * @return this builder
     */
    @NotNull
    public StructureBuilder withItem(@NotNull StructureItem item) {
        this.items.add(item);
        return this;
    }

    /**
     * Adds several structure items.
     *
     * @param items items to add
     * @return this builder
     */
    @NotNull
    public StructureBuilder withItems(@NotNull StructureItem... items) {
        return withItems(Arrays.asList(items));
    }

    /**
     * Adds several structure items.
     *
     * @param items items to add
     * @return this builder
     */
    @NotNull
    public StructureBuilder withItems(@NotNull List<StructureItem> items) {
        this.items.addAll(items);
        return this;
    }

    /**
     * Adds an array containing the same nested structure for every element.
     *
     * @param name array name
     * @param countRef name of the item containing the element count
     * @param structure structure used for each array element
     * @return this builder
     */
    @NotNull
    public StructureBuilder withArray(@NotNull String name, @NotNull String countRef, @NotNull Structure structure) {
        return withArray(name, countRef, () -> new Structure[] {structure}, (_, structures) -> structures[0]);
    }

    /**
     * Adds an array of fixed-size values, using the referenced count unchanged.
     *
     * @param name array item name
     * @param countRef name of the item that stores the number of elements
     * @param itemType size and primitive type of each element
     * @return this builder
     */
    @NotNull
    public StructureBuilder withArray(@NotNull String name, @NotNull String countRef, @NotNull FixeSizeItemType itemType) {
        return withArray(name, countRef, i -> i, itemType);
    }

    /**
     * Adds an array of fixed-size values with a transformed element count.
     *
     * @param name array item name
     * @param countRef name of the item that stores the count
     * @param modifier converts the stored count to the number of elements
     * @param itemType size and primitive type of each element
     * @return this builder
     */
    @NotNull
    public StructureBuilder withArray(@NotNull String name,
                                      @NotNull String countRef, @NotNull Function<Integer, Integer> modifier,
                                      @NotNull FixeSizeItemType itemType) {
        return withItem(name, new PrimitiveArrayItemType(countRef, modifier, itemType));
    }

    /**
     * Adds an array whose element structure is selected from its parsed value.
     *
     * @param name array item name
     * @param countRef name of the item that stores the number of elements
     * @param acceptedStructures supplies the candidate element layouts
     * @param dispatcher selects a layout for each element
     * @return this builder
     */
    @NotNull
    public StructureBuilder withArray(@NotNull String name, @NotNull String countRef,
                                      @NotNull Supplier<Structure[]> acceptedStructures, @NotNull StructArrayItemType.StructureDispatcher dispatcher) {
        return withArray(name, countRef, i -> i, acceptedStructures, dispatcher);
    }

    /**
     * Adds an array of structures with a transformed element count.
     *
     * @param name array item name
     * @param countRef name of the item that stores the count
     * @param modifier converts the stored count to the number of elements
     * @param acceptedStructures supplies the candidate element layouts
     * @param dispatcher selects a layout for each element
     * @return this builder
     */
    @NotNull
    public StructureBuilder withArray(@NotNull String name,
                                      @NotNull String countRef, Function<Integer, Integer> modifier,
                                      @NotNull Supplier<Structure[]> acceptedStructures, StructArrayItemType.StructureDispatcher dispatcher) {
        return withItem(name, new StructArrayItemType(countRef, modifier, acceptedStructures, dispatcher));
    }

    /**
     * Creates the structure containing all currently declared items.
     *
     * @return the built structure
     */
    @NotNull
    public Structure build() {
        Structure structure = new Structure(this.items.size());
        this.items.toArray(structure.items);
        return structure;
    }
}
