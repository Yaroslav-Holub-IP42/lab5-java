package io;

import model.Shape;

import java.io.BufferedReader;
import java.io.EOFException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectStreamException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;

/** Уся робота з файлами. */
public class FileManager {

    /** Рядок з найбільшою кількістю слів; null, якщо слів у файлі немає. */
    public String findLongestLine(Path path) throws IOException {
        String result = null;
        int max = 0;
        try (BufferedReader reader = Files.newBufferedReader(path)) {
            String line;
            while ((line = reader.readLine()) != null) {
                int count = countWords(line);
                if (count > max) {
                    max = count;
                    result = line;
                }
            }
        }
        return result;
    }

    /** Слово містить хоча б одну літеру або цифру, тому окреме тире не рахується. */
    public int countWords(String line) {
        int count = 0;
        for (String word : line.split("\\s+")) {
            if (word.matches(".*[\\p{L}\\d].*")) {
                count++;
            }
        }
        return count;
    }

    public void saveShapes(Path path, Shape[] shapes) throws IOException {
        try (ObjectOutputStream out = new ObjectOutputStream(Files.newOutputStream(path))) {
            out.writeObject(shapes);
        }
    }

    public Shape[] loadShapes(Path path) throws IOException {
        try (ObjectInputStream in = new ObjectInputStream(Files.newInputStream(path))) {
            return (Shape[]) in.readObject();
        } catch (ObjectStreamException | EOFException | ClassNotFoundException | ClassCastException e) {
            throw new IOException("файл не містить набору фігур");
        }
    }

    public void encrypt(Path source, Path target, char key) throws IOException {
        checkDifferent(source, target);
        try (Reader reader = Files.newBufferedReader(source);
             Writer writer = new EncryptWriter(Files.newBufferedWriter(target), key)) {
            reader.transferTo(writer);
        }
    }

    public void decrypt(Path source, Path target, char key) throws IOException {
        checkDifferent(source, target);
        try (Reader reader = new DecryptReader(Files.newBufferedReader(source), key);
             Writer writer = Files.newBufferedWriter(target)) {
            reader.transferTo(writer);
        }
    }

    // Інакше вхідний файл було б стерто до читання
    private void checkDifferent(Path source, Path target) throws IOException {
        if (Files.exists(target) && Files.isSameFile(source, target)) {
            throw new IOException("вхідний і вихідний файли мають бути різними");
        }
    }
}
