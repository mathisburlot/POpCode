package fr.burlot.mathis.popcode.io.input;

import org.jetbrains.annotations.NotNull;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Optional;

public class ReaderImplTest extends Reader<Integer> {


    public ReaderImplTest(@NotNull InputStream inputStream) {
        super(inputStream, INTEGER_ARRAY_FACTORY);
    }

    @Override
    public Optional<Integer> read() throws IOException {
        byte[] result = this.in.readNBytes(4);
        if (result.length == 0) return Optional.empty();

        byte[] complete = new byte[4];
        if (result.length != 4) {
            System.arraycopy(result, 0, complete, 4 - result.length, result.length);
        } else {
            complete = result;
        }

        return Optional.of(ByteBuffer.wrap(complete).getInt());
    }
}
