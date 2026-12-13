package fr.burlot.mathis.popcode.file.format.clazz.attributes;

import fr.burlot.mathis.popcode.file.format.Structure;
import fr.burlot.mathis.popcode.file.format.items.StructureItem;
import fr.burlot.mathis.popcode.file.format.items.type.FixeSizeItemType;

public abstract class AbstractAttributeStructure extends Structure {

    protected static final StructureItem ATTRIBUTE_NAME_INDEX = new StructureItem("attribute_name_index", FixeSizeItemType.U2);
    protected static final StructureItem ATTRIBUTE_LENGTH = new StructureItem("attribute_length", FixeSizeItemType.U4);

    public AbstractAttributeStructure(int itemCount) {
        super(itemCount);
        this.items[0] = ATTRIBUTE_NAME_INDEX;
        this.items[1] = ATTRIBUTE_LENGTH;
        build();
    }

    protected abstract void build();
}
