package fr.burlot.mathis.popcode.file.format.items.type;

import java.util.function.Function;

public abstract class ArrayItemType implements ItemType {

    protected final String countRef;
    protected final Function<Integer, Integer> countModifier;

    protected ArrayItemType(String countRef, Function<Integer, Integer> countModifier) {
        this.countRef = countRef;
        this.countModifier = countModifier;
    }
}
