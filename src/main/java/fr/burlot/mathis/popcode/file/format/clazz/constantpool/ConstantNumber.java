package fr.burlot.mathis.popcode.file.format.clazz.constantpool;

import fr.burlot.mathis.popcode.file.format.items.StructureItem;
import fr.burlot.mathis.popcode.file.format.items.type.FixeSizeItemType;

/**
 * CONSTANT_Float and CONSTANT_Integer
 */
public class ConstantNumber extends ConstantStructure {

    public ConstantNumber() {
        super(2);
        build();
    }

    @Override
    protected void build() {
        this.items[0] = TAG;
        this.items[1] = new StructureItem("bytes", new FixeSizeItemType(4));
    }
}
