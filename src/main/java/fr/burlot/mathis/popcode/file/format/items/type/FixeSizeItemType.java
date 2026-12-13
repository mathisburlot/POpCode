package fr.burlot.mathis.popcode.file.format.items.type;

public record FixeSizeItemType(int size) implements ItemType {

    public static final FixeSizeItemType U1 = new FixeSizeItemType(1);
    public static final FixeSizeItemType U2 = new FixeSizeItemType(2);
    public static final FixeSizeItemType U4 = new FixeSizeItemType(4);

}
