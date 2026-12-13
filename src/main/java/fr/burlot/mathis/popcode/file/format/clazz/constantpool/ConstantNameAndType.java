package fr.burlot.mathis.popcode.file.format.clazz.constantpool;

import fr.burlot.mathis.popcode.file.format.items.StructureItem;
import fr.burlot.mathis.popcode.file.format.items.type.FixeSizeItemType;

public class ConstantNameAndType extends ConstantStructure {

    public ConstantNameAndType() {
        super(3);
    }

    @Override
    protected void build() {
        this.items[0] = TAG;
        this.items[1] = new StructureItem("name_index", new FixeSizeItemType(2));
        this.items[2] = new StructureItem("descriptor_index", new FixeSizeItemType(2));
    }
}
