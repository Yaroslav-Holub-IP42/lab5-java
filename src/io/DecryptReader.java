package io;

import java.io.FilterReader;
import java.io.IOException;
import java.io.Reader;

/** Розшифровує символи під час читання: від коду символу віднімається код ключа. */
public class DecryptReader extends FilterReader {
    private final char key;

    public DecryptReader(Reader in, char key) {
        super(in);
        this.key = key;
    }

    @Override
    public int read() throws IOException {
        int c = in.read();
        return c == -1 ? -1 : (char) (c - key);
    }

    @Override
    public int read(char[] buffer, int offset, int length) throws IOException {
        int count = in.read(buffer, offset, length);
        for (int i = offset; i < offset + count; i++) {
            buffer[i] = (char) (buffer[i] - key);
        }
        return count;
    }
}
