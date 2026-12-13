package fr.burlot.mathis.popcode.file.format.clazz.constantpool;

import fr.burlot.mathis.popcode.file.format.items.StructureItem;
import fr.burlot.mathis.popcode.file.format.items.type.FixeSizeItemType;
import fr.burlot.mathis.popcode.file.format.items.type.PrimitiveArrayItemType;

public class ConstantUtf8 extends ConstantStructure {

    public ConstantUtf8() {
        super(3);
    }

    @Override
    protected void build() {
        this.items[0] = TAG;
        this.items[1] = new StructureItem("length", FixeSizeItemType.U2);
        this.items[2] = new StructureItem("tag", new PrimitiveArrayItemType("length", i -> i, FixeSizeItemType.U1));
    }
}
