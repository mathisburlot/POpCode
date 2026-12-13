package fr.burlot.mathis.popcode.file.format;

import fr.burlot.mathis.popcode.file.format.items.StructureItem;
import fr.burlot.mathis.popcode.file.format.items.type.PrimitiveArrayItemType;
import fr.burlot.mathis.popcode.file.format.items.type.StructArrayItemType;
import fr.burlot.mathis.popcode.file.format.items.type.FixeSizeItemType;
import fr.burlot.mathis.popcode.file.format.items.type.ItemType;
import org.jetbrains.annotations.NotNull;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;

public class StructureBuilder {

    private final List<StructureItem> items;

    private StructureBuilder() {
        this(new LinkedList<>());
    }

    private StructureBuilder(List<StructureItem> items) {
        this.items = items;
    }

    @NotNull
    public static StructureBuilder create() {
        return new StructureBuilder();
    }

    @NotNull
    public StructureBuilder withItem(@NotNull String name, int size) {
        this.items.add(new StructureItem(name, new FixeSizeItemType(size)));
        return this;
    }

    @NotNull
    public StructureBuilder withArray(@NotNull String name, @NotNull String countRef, @NotNull Structure structure) {
        return withArray(name, countRef, () -> new Structure[] {structure}, (_, structures) -> structures[0]);
    }

    @NotNull
    public StructureBuilder withArray(@NotNull String name, @NotNull String countRef, @NotNull FixeSizeItemType itemType) {
        return withArray(name, countRef, i -> i, itemType);
    }

    @NotNull
    public StructureBuilder withArray(@NotNull String name,
                                      @NotNull String countRef, @NotNull Function<Integer, Integer> modifier,
                                      @NotNull FixeSizeItemType itemType) {
        return withItem(name, new PrimitiveArrayItemType(countRef, modifier, itemType));
    }

    @NotNull
    public StructureBuilder withArray(@NotNull String name, @NotNull String countRef,
                                      @NotNull Supplier<Structure[]> acceptedStructures, @NotNull StructArrayItemType.StructureDispatcher dispatcher) {
        return withArray(name, countRef, i -> i, acceptedStructures, dispatcher);
    }

    @NotNull
    public StructureBuilder withArray(@NotNull String name,
                                      @NotNull String countRef, Function<Integer, Integer> modifier,
                                      @NotNull Supplier<Structure[]> acceptedStructures, StructArrayItemType.StructureDispatcher dispatcher) {
        return withItem(name, new StructArrayItemType(countRef, modifier, acceptedStructures, dispatcher));
    }

    @NotNull
    public StructureBuilder withItem(@NotNull String name, @NotNull ItemType itemType) {
        return withItem(new StructureItem(name, itemType));
    }

    @NotNull
    public StructureBuilder withItem(@NotNull StructureItem item) {
        this.items.add(item);
        return this;
    }

    @NotNull
    public StructureBuilder withItems(@NotNull List<StructureItem> items) {
        this.items.addAll(items);
        return this;
    }

    @NotNull
    public StructureBuilder withItems(@NotNull StructureItem... items) {
        this.items.addAll(Arrays.asList(items));
        return this;
    }


    @NotNull
    public Structure build() {
        Structure structure = new Structure(this.items.size());
        this.items.toArray(structure.items);
        return structure;
    }

}
