package fr.burlot.mathis.popcode.file.format;

import fr.burlot.mathis.popcode.file.format.items.StructureItem;

import java.util.Arrays;
import java.util.IdentityHashMap;
import java.util.LinkedList;

/**
 * Defines an ordered binary layout as a sequence of named items and item types.
 *
 * <p>A structure is an ordered collection of named items. It describes how
 * fields are arranged; it does not store values read from a file.</p>
 */
public class Structure {

    private static final ThreadLocal<IdentityHashMap<Structure, Integer>> TO_STRING_CONTEXT = new ThreadLocal<>();

    /** Number of declared fields in this layout. */
    protected final int itemCount;

    /** Field declarations, stored in the order they appear in the binary data. */
    protected final StructureItem[] items;

    /**
     * Creates a structure with room for the requested number of items.
     *
     * @param itemCount number of fields in the structure
     */
    protected Structure(int itemCount) {
        this.itemCount = itemCount;
        this.items = new StructureItem[itemCount];
    }

    /// @return structure item count only on first layer
    public int getItemCount() {
        return this.itemCount;
    }

    /// @return all items in the structure
    public LinkedList<StructureItem> getItems() {
        return new LinkedList<>(Arrays.asList(items));
    }

    /**
     * Formats this layout for diagnostics, marking repeated nested structures
     * as references instead of recursively expanding them.
     *
     * @return diagnostic representation of this structure
     */
    @Override
    public String toString() {
        IdentityHashMap<Structure, Integer> context = TO_STRING_CONTEXT.get();
        boolean root = context == null;
        if (root) {
            context = new IdentityHashMap<>();
            TO_STRING_CONTEXT.set(context);
        }

        Integer reference = context.get(this);
        if (reference != null)
            return "StructureRef#" + reference;

        int id = context.size() + 1;
        context.put(this, id);
        try {
            return "Structure#" + id + "{" +
                    "itemCount=" + itemCount +
                    ", items=" + Arrays.toString(items) +
                    '}';
        } finally {
            if (root)
                TO_STRING_CONTEXT.remove();
        }
    }
}
