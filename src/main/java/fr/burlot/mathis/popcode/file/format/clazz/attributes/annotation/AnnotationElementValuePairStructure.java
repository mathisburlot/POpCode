package fr.burlot.mathis.popcode.file.format.clazz.attributes.annotation;

import fr.burlot.mathis.popcode.file.format.Structure;
import fr.burlot.mathis.popcode.file.format.items.StructureItem;
import fr.burlot.mathis.popcode.file.format.items.type.FixeSizeItemType;
import fr.burlot.mathis.popcode.file.format.items.type.StructArrayItemType;

public class AnnotationElementValuePairStructure extends Structure {

    public AnnotationElementValuePairStructure() {
        super(2);
        this.items[0] = new StructureItem("element_name_index", FixeSizeItemType.U2);
        this.items[1] = new StructureItem("value",
                new StructArrayItemType("tag",
                        ignored -> 1,
                        AnnotationElementValueStructures::elementValues,
                        AnnotationElementValueStructures::dispatcher));
    }
}
