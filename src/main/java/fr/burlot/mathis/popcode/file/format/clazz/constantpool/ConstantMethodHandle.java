package fr.burlot.mathis.popcode.file.format.clazz.constantpool;

import fr.burlot.mathis.popcode.file.format.items.StructureItem;
import fr.burlot.mathis.popcode.file.format.items.type.FixeSizeItemType;

public class ConstantMethodHandle extends ConstantStructure {

    public ConstantMethodHandle() {
        super(3);
    }

    @Override
    protected void build() {
        this.items[0] = TAG;
        this.items[1] = new StructureItem("reference_kind", new FixeSizeItemType(1));
        this.items[2] = new StructureItem("reference_index", new FixeSizeItemType(2));
    }
}
