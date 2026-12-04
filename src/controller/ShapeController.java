package controller;

import io.FileManager;
import model.Circle;
import model.Rectangle;
import model.Shape;
import model.Triangle;
import view.ConsoleView;
import view.ShapeView;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

/** Controller: обробляє масив фігур (модель) і передає результати у view. */
public class ShapeController {
    private Shape[] shapes;
    private final ShapeView view;
    private final FileManager files;

    public ShapeController(Shape[] shapes, ShapeView view, FileManager files) {
        this.shapes = shapes;
        this.view = view;
        this.files = files;
    }

    public void run() {
        while (true) {
            view.showMenu();
            try {
                switch (ConsoleView.readLine("Ваш вибір: ")) {
                    case "1" -> view.showShapes("Набір фігур", shapes);
                    case "2" -> view.drawShapes(shapes);
                    case "3" -> sortByArea();
                    case "4" -> sortByColor();
                    case "5" -> findShapes();
                    case "6" -> save();
                    case "7" -> load();
                    case "0" -> {
                        return;
                    }
                    default -> System.out.println("Невірний вибір, введіть число від 0 до 7.");
                }
            } catch (IOException | IllegalArgumentException e) {
                ConsoleView.showError(e);
            }
        }
    }

    private void sortByArea() {
        Arrays.sort(shapes, new AreaComparator());
        view.showShapes("Сортування за збільшенням площі", shapes);
    }

    private void sortByColor() {
        Arrays.sort(shapes, new ColorComparator());
        view.showShapes("Сортування за кольором", shapes);
    }

    /** Пошук фігур заданого виду та їх сумарна площа. */
    private void findShapes() {
        String name = ConsoleView.readLine("Вид фігури (прямокутник, трикутник, коло): ");
        Class<? extends Shape> type = switch (name.toLowerCase()) {
            case "прямокутник" -> Rectangle.class;
            case "трикутник" -> Triangle.class;
            case "коло" -> Circle.class;
            default -> throw new IllegalArgumentException("невідомий вид фігури");
        };

        ArrayList<Shape> found = new ArrayList<>();
        double area = 0;
        for (Shape shape : shapes) {
            if (type.isInstance(shape)) {
                found.add(shape);
                area += shape.calcArea();
            }
        }
        view.showShapes("Знайдено фігур: " + found.size(), found.toArray(new Shape[0]));
        view.showArea("Сумарна площа", area);
    }

    private void save() throws IOException {
        files.saveShapes(ConsoleView.readPath("Файл для збереження: "), shapes);
        System.out.println("Збережено фігур: " + shapes.length);
    }

    private void load() throws IOException {
        shapes = files.loadShapes(ConsoleView.readPath("Файл з фігурами: "));
        view.showShapes("Прочитано фігур: " + shapes.length, shapes);
    }
}
