package fr.burlot.mathis.popcode.file.format;

import fr.burlot.mathis.popcode.file.format.items.StructureItem;

import java.util.Arrays;
import java.util.IdentityHashMap;

public class Structure {

    private static final ThreadLocal<IdentityHashMap<Structure, Integer>> TO_STRING_CONTEXT = new ThreadLocal<>();

    protected final int itemCount;
    protected final StructureItem[] items;

    protected Structure(int itemCount) {
        this.itemCount = itemCount;
        this.items = new StructureItem[itemCount];
    }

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
