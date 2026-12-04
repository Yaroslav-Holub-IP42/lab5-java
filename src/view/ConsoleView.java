package view;

import java.io.FileNotFoundException;
import java.net.UnknownHostException;
import java.nio.charset.CharacterCodingException;
import java.nio.file.AccessDeniedException;
import java.nio.file.InvalidPathException;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.Scanner;

/** Введення з клавіатури та повідомлення про помилки. */
public class ConsoleView {
    // Читаємо в кодуванні виводу: stdin.encoding в IDE буває хибним
    private static final Scanner in =
            new Scanner(System.in, System.getProperty("stdout.encoding", "UTF-8"));

    public static String readLine(String prompt) {
        System.out.print(prompt);
        return in.nextLine().trim();
    }

    /** Розташування та ім'я файлу. */
    public static Path readPath(String prompt) {
        String text = readLine(prompt).replace("\"", "");
        if (text.isEmpty()) {
            throw new IllegalArgumentException("ім'я файлу порожнє");
        }
        try {
            return Path.of(text);
        } catch (InvalidPathException e) {
            throw new IllegalArgumentException("некоректне ім'я файлу");
        }
    }

    public static char readKey() {
        String text = readLine("Ключовий символ: ");
        if (text.length() != 1) {
            throw new IllegalArgumentException("ключ має складатися з одного символу");
        }
        return text.charAt(0);
    }

    public static void showError(Exception error) {
        String message = switch (error) {
            case NoSuchFileException e ->
                    "файл або папку не знайдено: " + Path.of(e.getFile()).toAbsolutePath();
            case AccessDeniedException e -> "немає доступу до файлу " + e.getFile();
            case CharacterCodingException e -> "файл має бути текстовим у кодуванні UTF-8";
            case UnknownHostException e -> "сайт не знайдено: " + e.getMessage();
            case FileNotFoundException e -> "сторінку не знайдено";
            default -> error.getMessage();
        };
        System.out.println("Помилка: " + message);
    }
}
