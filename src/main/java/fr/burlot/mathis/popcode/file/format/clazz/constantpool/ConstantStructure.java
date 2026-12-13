package fr.burlot.mathis.popcode.file.format.clazz.constantpool;

import fr.burlot.mathis.popcode.file.format.Structure;
import fr.burlot.mathis.popcode.file.format.items.StructureItem;
import fr.burlot.mathis.popcode.file.format.items.type.FixeSizeItemType;

public abstract class ConstantStructure extends Structure {

    protected static final StructureItem TAG = new StructureItem("tag", new FixeSizeItemType(1));

    protected ConstantStructure(int itemCount) {
        super(itemCount);
        build();
    }

    protected abstract void build();
}
