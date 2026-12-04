import controller.ShapeController;
import io.FileManager;
import io.TagCounter;
import model.Circle;
import model.Rectangle;
import model.Shape;
import model.Triangle;
import view.ConsoleView;
import view.ShapeView;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Map;
import java.util.NoSuchElementException;

/** Лабораторна робота 5: потоки введення-виведення. */
public class Main {
    private static final FileManager files = new FileManager();

    public static void main(String[] args) {
        // Дані з лабораторної роботи 3
        Shape[] shapes = {
                new Rectangle("червоний", 4, 5),
                new Circle("синій", 3),
                new Triangle("зелений", 6, 4),
                new Rectangle("жовтий", 2, 7),
                new Circle("червоний", 1.5),
                new Triangle("синій", 10, 3),
                new Rectangle("зелений", 3, 3),
                new Circle("жовтий", 5),
                new Triangle("червоний", 8, 2),
                new Rectangle("синій", 6, 1)
        };
        ShapeController controller = new ShapeController(shapes, new ShapeView(), files);

        while (true) {
            printMenu();
            try {
                switch (ConsoleView.readLine("Ваш вибір: ")) {
                    case "1" -> findLongestLine();
                    case "2" -> controller.run();
                    case "3" -> encrypt();
                    case "4" -> decrypt();
                    case "5" -> countTags();
                    case "0" -> {
                        return;
                    }
                    default -> System.out.println("Невірний вибір, введіть число від 0 до 5.");
                }
            } catch (IOException | IllegalArgumentException e) {
                ConsoleView.showError(e);
            } catch (NoSuchElementException e) {
                return;   // введення закрито
            }
        }
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("Меню:");
        System.out.println("1 - Рядок з найбільшою кількістю слів");
        System.out.println("2 - Фігури");
        System.out.println("3 - Зашифрувати файл");
        System.out.println("4 - Розшифрувати файл");
        System.out.println("5 - Порахувати теги на сторінці");
        System.out.println("0 - Вихід");
    }

    private static void findLongestLine() throws IOException {
        String line = files.findLongestLine(ConsoleView.readPath("Текстовий файл: "));
        if (line == null) {
            System.out.println("У файлі немає слів.");
            return;
        }
        System.out.println("Рядок: " + line);
        System.out.println("Кількість слів: " + files.countWords(line));
    }

    private static void encrypt() throws IOException {
        Path source = ConsoleView.readPath("Файл, який треба зашифрувати: ");
        Path target = ConsoleView.readPath("Файл для результату: ");
        files.encrypt(source, target, ConsoleView.readKey());
        System.out.println("Зашифровано у файл " + target);
    }

    private static void decrypt() throws IOException {
        Path source = ConsoleView.readPath("Зашифрований файл: ");
        Path target = ConsoleView.readPath("Файл для результату: ");
        files.decrypt(source, target, ConsoleView.readKey());
        System.out.println("Розшифровано у файл " + target);
    }

    private static void countTags() throws IOException {
        String url = ConsoleView.readLine("URL (наприклад, https://example.com): ");
        Map<String, Integer> tags = new TagCounter().count(url);

        System.out.println("За алфавітом:");
        for (String tag : tags.keySet()) {
            System.out.println(tag + " - " + tags.get(tag));
        }

        ArrayList<String> byCount = new ArrayList<>(tags.keySet());
        byCount.sort((a, b) -> Integer.compare(tags.get(a), tags.get(b)));
        System.out.println("\nЗа частотою:");
        for (String tag : byCount) {
            System.out.println(tag + " - " + tags.get(tag));
        }
    }
}
