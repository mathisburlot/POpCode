package fr.burlot.mathis.popcode.file.format.clazz.attributes.verification;

import fr.burlot.mathis.popcode.file.format.items.StructureItem;
import fr.burlot.mathis.popcode.file.format.items.type.FixeSizeItemType;

public class UninitializedVerification extends AbstractVerificationStructure {

    public UninitializedVerification() {
        super(2);
        this.items[1] = new StructureItem("offset", FixeSizeItemType.U2);
    }

}
