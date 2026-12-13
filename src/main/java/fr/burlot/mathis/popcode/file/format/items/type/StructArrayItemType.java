package fr.burlot.mathis.popcode.file.format.items.type;

import fr.burlot.mathis.popcode.file.format.Structure;
import org.jetbrains.annotations.NotNull;

import java.util.function.Function;

public class StructArrayItemType extends ArrayItemType {

    @FunctionalInterface
    public interface StructureDispatcher {
        Structure dispatch(Object o, Structure[] structures);
    }

    private final Structure[] acceptedStructures;
    private final StructureDispatcher dispatcher;

    public StructArrayItemType(@NotNull String countRef, @NotNull Function<Integer, Integer> countModifier,
                               Structure@NotNull[] acceptedStructures, @NotNull StructureDispatcher dispatcher) {
        super(countRef, countModifier);
        this.acceptedStructures = acceptedStructures;
        this.dispatcher = dispatcher;
    }

    public Structure getStructure(Object o) {
        return dispatcher.dispatch(o, acceptedStructures);
    }
}
