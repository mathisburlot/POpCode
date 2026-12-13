package fr.burlot.mathis.popcode.file.format.clazz.attributes;

import fr.burlot.mathis.popcode.file.format.Structure;
import fr.burlot.mathis.popcode.file.format.StructureBuilder;
import fr.burlot.mathis.popcode.file.format.items.StructureItem;
import fr.burlot.mathis.popcode.file.format.items.type.FixeSizeItemType;
import fr.burlot.mathis.popcode.file.format.items.type.StructArrayItemType;

public class AttributeInnerClass extends AbstractAttributeStructure {
    public AttributeInnerClass() {
        super(4);
    }

    @Override
    protected void build() {
        this.items[2] = new StructureItem("number_of_classes", FixeSizeItemType.U2);
        this.items[3] = new StructureItem("classes",
                new StructArrayItemType("number_of_classes", i -> i,
                        () -> new Structure[] {
                                StructureBuilder.create()
                                        .withItem("inner_class_info_index", FixeSizeItemType.U2)
                                        .withItem("outer_class_info_index", FixeSizeItemType.U2)
                                        .withItem("inner_name_index", FixeSizeItemType.U2)
                                        .withItem("inner_class_access_flags", FixeSizeItemType.U2)
                                        .build()
                        },
                        (_, structures) -> structures[0]));
    }
}
