package fr.burlot.mathis.popcode.file.format.items.type;

import fr.burlot.mathis.popcode.error.InvalidArgumentException;
import fr.burlot.mathis.popcode.file.format.Structure;
import org.jetbrains.annotations.NotNull;

import java.util.Arrays;
import java.util.function.Function;
import java.util.function.Supplier;

/**
 * Describes an array whose elements are structures selected by their content.
 *
 * <p>The dispatcher receives one parsed value and the accepted structures, then
 * chooses the structure used to interpret the corresponding array element.</p>
 */
public class StructArrayItemType extends ArrayItemType {

    /**
     * Selects the structure layout to use for one parsed array element.
     */
    @FunctionalInterface
    public interface StructureDispatcher {
        /**
         * Chooses the matching layout from the supplied candidates.
         *
         * @param o parsed array element or selector value
         * @param structures candidate layouts
         * @return layout to use to parse the element
         */
        Structure dispatch(Object o, Structure[] structures);
    }

    private final Supplier<Structure[]> acceptedStructuresSupplier;
    private final StructureDispatcher dispatcher;
    private volatile Structure[] acceptedStructures;

    /**
     * Creates a structure-array item type.
     *
     * @param countRef name of the item that provides the element count
     * @param countModifier transforms the referenced count
     * @param acceptedStructures supplies the structures available for dispatch
     * @param dispatcher selects a structure from a parsed array element
     * @throws fr.burlot.mathis.popcode.error.InvalidArgumentException
     *         if either supplier or dispatcher is {@code null}
     */
    public StructArrayItemType(@NotNull String countRef, @NotNull Function<Integer, Integer> countModifier,
                               @NotNull Supplier<Structure@NotNull[]> acceptedStructures, @NotNull StructureDispatcher dispatcher) {
        super(countRef, countModifier);
        if (acceptedStructures == null)
            throw new InvalidArgumentException("acceptedStructures", null, "must not be null");
        if (dispatcher == null)
            throw new InvalidArgumentException("dispatcher", null, "must not be null");
        this.acceptedStructuresSupplier = acceptedStructures;
        this.dispatcher = dispatcher;
    }

    /**
     * Dispatches one parsed array element to its matching structure.
     *
     * @param o parsed value used to choose the structure
     * @return the structure corresponding to {@code o}
     */
    public Structure getStructure(Object o) {
        return dispatcher.dispatch(o, acceptedStructures());
    }

    private Structure[] acceptedStructures() {
        if (this.acceptedStructures == null)
            this.acceptedStructures = this.acceptedStructuresSupplier.get();
        return this.acceptedStructures;
    }
    @Override
    public String toString() {
        return "StructArrayItemType{" +
                "acceptedStructures=" + Arrays.toString(acceptedStructures()) +
                ", countRef='" + countRef + '\'' +
                '}';
    }
}
