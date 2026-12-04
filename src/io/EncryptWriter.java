package io;

import java.io.FilterWriter;
import java.io.IOException;
import java.io.Writer;

/** Шифрує символи під час запису: до коду символу додається код ключа. */
public class EncryptWriter extends FilterWriter {
    private final char key;

    public EncryptWriter(Writer out, char key) {
        super(out);
        this.key = key;
    }

    @Override
    public void write(int c) throws IOException {
        out.write((char) (c + key));
    }

    @Override
    public void write(char[] buffer, int offset, int length) throws IOException {
        for (int i = offset; i < offset + length; i++) {
            write(buffer[i]);
        }
    }

    @Override
    public void write(String text, int offset, int length) throws IOException {
        write(text.toCharArray(), offset, length);
    }
}
