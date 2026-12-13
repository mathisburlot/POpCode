package fr.burlot.mathis.popcode.file.format.clazz.constantpool;

import fr.burlot.mathis.popcode.file.format.items.StructureItem;
import fr.burlot.mathis.popcode.file.format.items.type.FixeSizeItemType;

public class ConstantClass extends ConstantStructure {

    public ConstantClass() {
        super(2);
    }

    @Override
    protected void build() {
       this.items[0] = TAG;
       this.items[1] = new StructureItem("name_index", new FixeSizeItemType(2));
    }
}
