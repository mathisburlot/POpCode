package fr.burlot.mathis.popcode.file.format.items.type;

import fr.burlot.mathis.popcode.file.format.Structure;
import fr.burlot.mathis.popcode.file.format.StructureBuilder;
import org.junit.jupiter.api.Test;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

class StructArrayItemTypeTest {

    @Test
    void toStringDoesNotTraverseRecursiveStructures() {
        AtomicReference<Structure> recursiveStructure = new AtomicReference<>();
        StructArrayItemType itemType = new StructArrayItemType(
                "items_count",
                i -> i,
                () -> new Structure[]{recursiveStructure.get()},
                (_, structures) -> structures[0]);
        Structure structure = StructureBuilder.create()
                .withItem("items", itemType)
                .build();
        recursiveStructure.set(structure);

        String representation = assertDoesNotThrow(structure::toString);
        assertTrue(representation.contains("acceptedStructures="));
        assertTrue(representation.contains("StructureRef#"));
        assertSame(structure, itemType.getStructure(null));
    }

    @Test
    void resolvesAcceptedStructuresOnlyOnce() {
        AtomicInteger supplierCalls = new AtomicInteger();
        Structure expected = StructureBuilder.create().build();
        StructArrayItemType itemType = new StructArrayItemType(
                "items_count",
                i -> i,
                () -> {
                    supplierCalls.incrementAndGet();
                    return new Structure[]{expected};
                },
                (_, structures) -> structures[0]);

        assertSame(expected, itemType.getStructure(null));
        assertSame(expected, itemType.getStructure(null));
        assertEquals(1, supplierCalls.get());
    }
}
