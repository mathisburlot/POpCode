package fr.burlot.mathis.popcode.file.format.clazz.constantpool;

import fr.burlot.mathis.popcode.file.format.items.StructureItem;
import fr.burlot.mathis.popcode.file.format.items.type.FixeSizeItemType;

public class ConstantRef extends ConstantStructure {

    public ConstantRef() {
        super(3);
    }

    @Override
    protected void build() {
        this.items[0] = TAG;
        this.items[1] = new StructureItem("class_index", new FixeSizeItemType(2));
        this.items[2] = new StructureItem("name_and_type_index", new FixeSizeItemType(2));
    }
}
