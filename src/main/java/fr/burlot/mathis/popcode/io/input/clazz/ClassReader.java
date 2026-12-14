package fr.burlot.mathis.popcode.io.input.clazz;

import fr.burlot.mathis.popcode.io.input.Reader;
import org.jetbrains.annotations.NotNull;

import java.io.IOException;
import java.io.InputStream;
import java.util.Optional;

/**
 * Reader intended to decode the binary format of a JVM class file.
 *
 * <p>The expected stream starts with the class-file header and continues with
 * the constant pool, class and interface metadata, fields, methods and
 * attributes:</p>
 *
 * <pre>{@code
 * u4 magic;
 * u2 minor_version;
 * u2 major_version;
 * u2 constant_pool_count;
 * cp_info constant_pool[constant_pool_count - 1];
 * u2 access_flags;
 * u2 this_class;
 * u2 super_class;
 * u2 interfaces_count;
 * u2 interfaces[interfaces_count];
 * u2 fields_count;
 * field_info fields[fields_count];
 * u2 methods_count;
 * method_info methods[methods_count];
 * u2 attributes_count;
 * attribute_info attributes[attributes_count];
 * }</pre>
 *
 * <p>Decoding is not implemented yet: {@link #read()} currently returns an
 * empty optional without consuming the stream.</p>
 *
 * @see <a href="https://docs.oracle.com/javase/specs/jvms/se27/html/jvms-4.html#jvms-4.1">JVMS SE 27, §4.1: The ClassFile Structure</a>
 */
public class ClassReader extends Reader<Object> {

    /**
     * Creates a reader for a class-file stream.
     *
     * @param inputStream source stream
     * @param arrayFactory factory for arrays of values returned by this reader
     */
    public ClassReader(@NotNull InputStream inputStream, @NotNull GenericArrayFactory<Object> arrayFactory) {
        super(inputStream, arrayFactory);
    }

    /**
     * Reads the next decoded value from the class file.
     *
     * <p>Class-file decoding is not implemented yet, so this method currently
     * returns {@link Optional#empty()} without consuming the stream.</p>
     *
     * @return an empty optional until class-file decoding is implemented
     * @throws IOException if reading from the stream fails
     */
    @Override
    public Optional<Object> read() throws IOException {
        return Optional.empty();
    }
}
