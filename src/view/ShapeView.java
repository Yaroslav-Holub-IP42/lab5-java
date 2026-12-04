package view;

import model.Shape;

/** View: лише виводить дані в консоль. */
public class ShapeView {

    public void showMenu() {
        System.out.println();
        System.out.println("Фігури:");
        System.out.println("1 - Показати набір");
        System.out.println("2 - Намалювати");
        System.out.println("3 - Сортувати за площею");
        System.out.println("4 - Сортувати за кольором");
        System.out.println("5 - Знайти фігури за видом");
        System.out.println("6 - Зберегти у файл");
        System.out.println("7 - Прочитати з файлу");
        System.out.println("0 - Назад");
    }

    public void showShapes(String title, Shape[] shapes) {
        System.out.println(title);
        for (Shape shape : shapes) {
            System.out.println(shape);
        }
    }

    public void drawShapes(Shape[] shapes) {
        System.out.println("\nМалювання фігур ");
        for (Shape shape : shapes) {
            shape.draw();
        }
    }

    public void showArea(String title, double area) {
        System.out.println(title + ": " + String.format("%.2f", area));
    }
}
