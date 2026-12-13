package fr.burlot.mathis.popcode.io.input.clazz;

import fr.burlot.mathis.popcode.io.input.Reader;
import org.jetbrains.annotations.NotNull;

import java.io.IOException;
import java.io.InputStream;
import java.util.Optional;

public class ClassReader extends Reader<Object> {

    /**
     * Creates a reader for the specified input stream and array type.
     *
     * @param inputStream  stream to read from
     * @param arrayFactory factory for arrays of values of type {@code T}
     */
    public ClassReader(@NotNull InputStream inputStream, @NotNull GenericArrayFactory<Object> arrayFactory) {
        super(inputStream, arrayFactory);
    }

    @Override
    public Optional<Object> read() throws IOException {
        return Optional.empty();
    }
}
