package fr.burlot.mathis.popcode.file.format.clazz.attributes.verification;

import fr.burlot.mathis.popcode.file.format.items.StructureItem;
import fr.burlot.mathis.popcode.file.format.items.type.FixeSizeItemType;

public class ObjectVerification extends AbstractVerificationStructure {

    public ObjectVerification() {
        super(2);
        this.items[1] = new StructureItem("cpool_index", FixeSizeItemType.U2);
    }

}
