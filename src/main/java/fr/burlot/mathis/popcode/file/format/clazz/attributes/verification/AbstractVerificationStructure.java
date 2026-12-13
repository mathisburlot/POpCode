package fr.burlot.mathis.popcode.file.format.clazz.attributes.verification;

import fr.burlot.mathis.popcode.file.format.Structure;
import fr.burlot.mathis.popcode.file.format.items.StructureItem;
import fr.burlot.mathis.popcode.file.format.items.type.FixeSizeItemType;

public abstract class AbstractVerificationStructure extends Structure {
    public AbstractVerificationStructure(int itemCount) {
        super(itemCount);
        this.items[0] = new StructureItem("tag", FixeSizeItemType.U1);
    }
}
