package fr.burlot.mathis.popcode.file.format.items;

import org.jetbrains.annotations.NotNull;

public class Item<T> {

    private final String name;
    private final T value;

    public Item(@NotNull String name, T value) {
        this.name = name;
        this.value = value;
    }

    public String getName() {
        return this.name;
    }

    public T getValue() {
        return this.value;
    }
}
