package fr.burlot.mathis.popcode.io.input;

import fr.burlot.mathis.popcode.error.InvalidArgumentException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Range;

import java.io.IOException;
import java.io.InputStream;
import java.util.*;

/**
 * Reads typed values from an input stream.
 *
 * <p>Subclasses define how a value of type {@code T} is decoded by implementing
 * {@link #read()}.</p>
 *
 * @param <T> type of values read
 */
public abstract class Reader<T> {

    /** Factory for {@link Integer} arrays. */
    public static final GenericArrayFactory<Integer> INTEGER_ARRAY_FACTORY = Integer[]::new;
    /** Factory for {@link String} arrays. */
    public static final GenericArrayFactory<String> STRING_ARRAY_FACTORY = String[]::new;
    /** Factory for {@link Float} arrays. */
    public static final GenericArrayFactory<Float> FLOAT_ARRAY_FACTORY = Float[]::new;
    /** Factory for {@link Double} arrays. */
    public static final GenericArrayFactory<Double> DOUBLE_ARRAY_FACTORY = Double[]::new;
    /** Factory for {@link Long} arrays. */
    public static final GenericArrayFactory<Long> LONG_ARRAY_FACTORY = Long[]::new;
    /** Factory for {@link Character} arrays. */
    public static final GenericArrayFactory<Character> CHARACTER_ARRAY_FACTORY = Character[]::new;
    /** Factory for {@link Byte} arrays. */
    public static final GenericArrayFactory<Byte> BYTE_ARRAY_FACTORY = Byte[]::new;
    /** Factory for {@link Short} arrays. */
    public static final GenericArrayFactory<Short> SHORT_ARRAY_FACTORY = Short[]::new;
    /** Factory for {@link Boolean} arrays. */
    public static final GenericArrayFactory<Boolean> BOOLEAN_ARRAY_FACTORY = Boolean[]::new;

    /**
     * Creates arrays used to store values read by a {@link Reader}.
     *
     * @param <T> type of array elements
     */
    @FunctionalInterface
    public interface GenericArrayFactory<T> {
        /**
         * Creates an array with the requested size.
         *
         * @param size number of elements in the array
         * @return a non-null array of length {@code size}
         */
        @NotNull
        T[] newArray(@Range(from = 0, to = Integer.MAX_VALUE) int size);
    }

    private static final int MAX_READ_BUFFER_SIZE = 256;

    /**
     * The stream from which values are decoded.
     */
    protected final InputStream in;
    /**
     * Creates result arrays with the runtime component type expected by
     * subclasses and callers.
     */
    protected final GenericArrayFactory<T> arrayFactory;

    /**
     * Creates a reader for the specified input stream and array type.
     *
     * @param inputStream stream to read from
     * @param arrayFactory factory for arrays of values of type {@code T}
     */
    public Reader(@NotNull InputStream inputStream, @NotNull GenericArrayFactory<T> arrayFactory) {
        this.in = inputStream;
        this.arrayFactory = arrayFactory;
    }

    /**
     * Reads the next available value.
     *
     * @return the value read, or {@link Optional#empty()} if no values remain
     *         in the stream
     * @throws IOException if an I/O error occurs
     */
    public abstract Optional<T> read() throws IOException;

    /**
     * Reads values until the end of the stream.
     *
     * @return all values remaining in the stream, in read order
     * @throws IOException if reading from the stream fails
     */
    public T[] readAll() throws IOException {
        return readNValues(Integer.MAX_VALUE);
    }

    /**
     * Reads at most {@code n} values, stopping early at end of stream.
     *
     * @param n maximum number of values to read; must be non-negative
     * @return values read, in order; may contain fewer than {@code n} elements
     * @throws InvalidArgumentException if {@code n} is negative
     * @throws IOException if reading from the stream fails
     */
    public T[] readNValues(int n) throws IOException {
        if (n < 0)
            throw new InvalidArgumentException("n", n, "n must be greater than or equal to 0");
        if (n == 0)
            return this.arrayFactory.newArray(0);

        int remain = n;
        List<T[]> list = new ArrayList<>();
        int total = 0;
        int count;
        while (remain > 0) {
            // Bound temporary allocations even when the caller requests a very large number.
            T[] buf = this.arrayFactory.newArray(Math.min(remain, MAX_READ_BUFFER_SIZE));
            count = read(buf, 0, buf.length);

            if (count == -1)
                break;

            if (count != buf.length)
                buf = Arrays.copyOf(buf, count);

            total += count;
            remain -= count;
            list.add(buf);
        }

        // Allocate exactly once for the result, then concatenate the filled chunks in order.
        T[] result = this.arrayFactory.newArray(total);
        int index = 0;
        remain = total;
        for (T[] array : list) {
            count = Math.min(remain, array.length);
            System.arraycopy(array, 0, result, index, count);
            remain -= count;
            index += count;
        }

        return result;
    }

    private int read(T[] buffer, @Range(from = 0, to = Integer.MAX_VALUE) int offset, @Range(from = 0, to = Integer.MAX_VALUE) int len) throws IOException{
        Objects.checkFromIndexSize(offset, len, buffer.length);

        if (len == 0)
            return 0;

        Optional<T> optionalT = read();
        if (optionalT.isEmpty())
            return -1;

        buffer[offset] = optionalT.get();
        int i;
        for (i = 1; i < len; i++) {
            optionalT = read();
            if (optionalT.isEmpty()) break;
            buffer[offset + i] = optionalT.get();
        }
        return i;
    }

    /**
     * Closes the input stream associated with this reader.
     *
     * @throws IOException if an error occurs while closing the stream
     */
    public void close() throws IOException {
        this.in.close();
    }
}
