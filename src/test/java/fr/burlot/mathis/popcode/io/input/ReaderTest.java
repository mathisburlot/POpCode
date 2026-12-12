package fr.burlot.mathis.popcode.io.input;

import org.jspecify.annotations.NonNull;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.io.*;
import java.util.Arrays;
import java.util.function.Supplier;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ReaderTest {

    private static final Supplier<InputStream> byteArrayStream =
            () -> new ByteArrayInputStream(new byte[] {
                    0, 0, 0, 1, 0, 0, 0, 2, 0, 0, 0, 3
            });

    private static final Supplier<InputStream> unexactStream =
            () -> new ByteArrayInputStream(new byte[] {
                    0, 0, 0, 1, 0, 0, 0, 2, 0, 0, 3
            });

    private static final Supplier<InputStream> emptyStream =
            () -> new ByteArrayInputStream(new byte[] {});

    private static InputStream intStream(int... values) throws IOException {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        try (DataOutputStream out = new DataOutputStream(bytes)) {
            for (int value : values) {
                out.writeInt(value);
            }
        }
        return new ByteArrayInputStream(bytes.toByteArray());
    }

    static Stream<Arguments> notEmptyStream() {
        return Stream.of(
                Arguments.of(byteArrayStream),
                Arguments.of(unexactStream)
        );
    }

    @ParameterizedTest
    @MethodSource("notEmptyStream")
    void testReadAll(@NonNull Supplier<InputStream> supplier) throws IOException {
        Reader<Integer> reader = new ReadImplTest(supplier.get());
        Integer[] result;
        result = reader.readAll();
        reader.close();
        assertArrayEquals(new Integer[] {1, 2, 3}, result);
    }

    @Test
    void testReadAllEmpty() throws IOException {
        Reader<Integer> reader = new ReadImplTest(intStream());
        Integer[] result = reader.readAll();
        reader.close();
        assertArrayEquals(new Integer[] {}, result);
    }

    @Test
    void testReadAllUnexactSize() throws IOException {
        Reader<Integer> reader = new ReadImplTest(unexactStream.get());
        Integer[] result;
        result = reader.readAll();
        reader.close();
        assertArrayEquals(new Integer[] {1, 2, 3}, result);
    }

    @ParameterizedTest
    @MethodSource("notEmptyStream")
    void testReadNScope(@NonNull Supplier<InputStream> supplier) throws IOException {
        Reader<Integer> reader = new ReadImplTest(supplier.get());
        Integer[] result0;
        Integer[] result1;
        result0 = reader.readNValues(2);
        result1 = reader.readNValues(1);
        reader.close();
        assertArrayEquals(new Integer[] {1, 2}, result0);
        assertArrayEquals(new Integer[] {3}, result1);
    }

    @Test
    void testReadNScopeEmpty() throws IOException {
        Reader<Integer> reader = new ReadImplTest(emptyStream.get());
        Integer[] result0 = reader.readNValues(1);
        reader.close();
        assertArrayEquals(new Integer[] {}, result0);
    }

    @Test
    void testReadNScopeBiggerN() throws IOException {
        Reader<Integer> reader = new ReadImplTest(intStream(1, 2, 3));
        Integer[] result0 = reader.readNValues(10);
        reader.close();
        assertArrayEquals(new Integer[] {1, 2, 3}, result0);
    }

    @Test
    void testReadNScopeThrow() throws IOException {
        Reader<Integer> reader = new ReadImplTest(intStream(1, 2, 3));
        assertThrows(IllegalArgumentException.class, () -> reader.readNValues(-1));
    }

    @Test
    void testReadNScopeReturnEmptyWith0() throws IOException {
        assertArrayEquals(new Integer[] {},
                new ReadImplTest(intStream(1, 2, 3, 4, 5)).readNValues(0));
    }

    @Test
    void readNScopeReturnsAvailableValuesAtEof() throws IOException {
        Reader<Integer> reader = new ReadImplTest(intStream(7, 8));

        assertArrayEquals(new Integer[] {7, 8}, reader.readNValues(5));
    }

    @Test
    void readNScopeZeroDoesNotConsumeInput() throws IOException {
        Reader<Integer> reader = new ReadImplTest(intStream(1, 2, 3));

        assertArrayEquals(new Integer[0], reader.readNValues(0));
        assertArrayEquals(new Integer[] {1, 2, 3}, reader.readAll());
    }

    @Test
    void testReadNValuesLargeBuffer() throws IOException {
        InputStream input = new ByteArrayInputStream(
                new byte[257 * Integer.BYTES]
        );
        Reader<Integer> reader = new ReadImplTest(input);
        Integer[] integers = new Integer[257];
        Arrays.fill(integers, 0);

        assertArrayEquals(integers, reader.readNValues(257));
    }

}
