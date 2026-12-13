package fr.burlot.mathis.popcode.file.format.clazz.field;

import fr.burlot.mathis.popcode.file.format.Structure;
import fr.burlot.mathis.popcode.file.format.clazz.attributes.*;
import fr.burlot.mathis.popcode.file.format.items.StructureItem;
import fr.burlot.mathis.popcode.file.format.items.type.FixeSizeItemType;
import fr.burlot.mathis.popcode.file.format.items.type.StructArrayItemType;

/**
 * field_info {
 *     u2             access_flags;
 *     u2             name_index;
 *     u2             descriptor_index;
 *     u2             attributes_count;
 *     attribute_info attributes[attributes_count];
 * }
 */
public class FieldStructure extends Structure {

    public FieldStructure() {
        super(5);
        build();
    }

    private void build() {
        this.items[0] = new StructureItem("access_flags", FixeSizeItemType.U2);
        this.items[1] = new StructureItem("name_index", FixeSizeItemType.U2);
        this.items[2] = new StructureItem("descriptor_index", FixeSizeItemType.U2);
        this.items[3] = new StructureItem("attributes_count", FixeSizeItemType.U2);
        this.items[4] = new StructureItem("attributes",
                new StructArrayItemType("attributes_count",
                        i -> i,
                        AttributeStructures.attributes(),
                        AttributeStructures::attributeDispatcher));
    }
}
