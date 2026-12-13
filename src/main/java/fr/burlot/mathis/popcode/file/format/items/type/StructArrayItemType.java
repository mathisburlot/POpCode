package fr.burlot.mathis.popcode.file.format.items.type;

import fr.burlot.mathis.popcode.file.format.Structure;
import org.jetbrains.annotations.NotNull;

import java.util.Arrays;
import java.util.Objects;
import java.util.function.Function;
import java.util.function.Supplier;

public class StructArrayItemType extends ArrayItemType {

    @FunctionalInterface
    public interface StructureDispatcher {
        Structure dispatch(Object o, Structure[] structures);
    }

    private final Supplier<Structure[]> acceptedStructuresSupplier;
    private final StructureDispatcher dispatcher;
    private Structure[] acceptedStructures;

    public StructArrayItemType(@NotNull String countRef, @NotNull Function<Integer, Integer> countModifier,
                               Supplier<Structure@NotNull[]> acceptedStructures, @NotNull StructureDispatcher dispatcher) {
        super(countRef, countModifier);
        this.acceptedStructuresSupplier = acceptedStructures;
        this.dispatcher = dispatcher;
    }

    public Structure getStructure(Object o) {
        return dispatcher.dispatch(o, acceptedStructures());
    }

    private Structure[] acceptedStructures() {
        if (acceptedStructures == null)
            acceptedStructures = Objects.requireNonNull(acceptedStructuresSupplier.get(),
                    "acceptedStructures supplier returned null");
        return acceptedStructures;
    }

    @Override
    public String toString() {
        return "StructArrayItemType{" +
                "acceptedStructures=" + Arrays.toString(acceptedStructures()) +
                ", countRef='" + countRef + '\'' +
                '}';
    }
}
