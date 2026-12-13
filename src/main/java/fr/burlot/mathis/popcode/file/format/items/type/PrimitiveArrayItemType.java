package fr.burlot.mathis.popcode.file.format.items.type;

import java.util.function.Function;

public class PrimitiveArrayItemType extends ArrayItemType {

    private final FixeSizeItemType itemType;

    public PrimitiveArrayItemType(String countRef, Function<Integer, Integer> countModifier, FixeSizeItemType itemType) {
        super(countRef, countModifier);
        this.itemType = itemType;
    }

    @Override
    public String toString() {
        return "PrimitiveArrayItemType{" +
                "itemType=" + itemType +
                ", countRef='" + countRef + '\'' +
                '}';
    }
}
