package fr.burlot.mathis.popcode.file.format;

import fr.burlot.mathis.popcode.file.format.items.StructureItem;

public class Structure {

    protected final int itemCount;
    protected final StructureItem[] items;

    protected Structure(int itemCount) {
        this.itemCount = itemCount;
        this.items = new StructureItem[itemCount];
    }

}
