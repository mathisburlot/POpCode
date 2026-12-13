package fr.burlot.mathis.popcode.file.format;

import fr.burlot.mathis.popcode.file.format.items.StructureItem;
import fr.burlot.mathis.popcode.file.format.items.type.FixeSizeItemType;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

class StructureBuilderTest {

    @Test
    void buildCopiesItemsInOrder() {
        StructureItem first = new StructureItem("first", FixeSizeItemType.U1);
        StructureItem second = new StructureItem("second", FixeSizeItemType.U2);
        StructureBuilder builder = StructureBuilder.create()
                .withItem(first)
                .withItem(second);

        Structure structure = builder.build();

        assertEquals(2, structure.itemCount);
        assertArrayEquals(new StructureItem[]{first, second}, structure.items);

        builder.withItem("third", FixeSizeItemType.U4);
        assertEquals(2, structure.items.length);
    }

    @Test
    void buildSupportsEmptyStructure() {
        Structure structure = StructureBuilder.create().build();

        assertEquals(0, structure.itemCount);
        assertEquals(0, structure.items.length);
    }
}
