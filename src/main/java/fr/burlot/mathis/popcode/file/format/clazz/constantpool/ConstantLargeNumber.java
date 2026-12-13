package fr.burlot.mathis.popcode.file.format.clazz.constantpool;

import fr.burlot.mathis.popcode.file.format.items.StructureItem;
import fr.burlot.mathis.popcode.file.format.items.type.FixeSizeItemType;

/**
 * CONSTANT_Long and CONSTANT_Double
 */
public class ConstantLargeNumber extends ConstantStructure {

    public ConstantLargeNumber() {
        super(3);
    }

    @Override
    protected void build() {
        this.items[0] = TAG;
        this.items[1] = new StructureItem("high_bytes", new FixeSizeItemType(4));
        this.items[2] = new StructureItem("low_bytes", new FixeSizeItemType(4));
    }
}
