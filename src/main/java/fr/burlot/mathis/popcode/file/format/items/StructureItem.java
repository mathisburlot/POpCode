package fr.burlot.mathis.popcode.file.format.items;

import fr.burlot.mathis.popcode.file.format.items.type.ItemType;

/**
 * Declares one named field in a
 * {@link fr.burlot.mathis.popcode.file.format.Structure}.
 *
 * @param name field name used to refer to its value in the structure
 * @param type field width or array layout
 */
public record StructureItem(String name, ItemType type) {}
