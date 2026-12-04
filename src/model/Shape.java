package model;

import java.io.Serializable;

/** Абстрактна фігура з кольором. */
public abstract class Shape implements Drawable, Serializable {
    protected String shapeColor;

    public Shape(String shapeColor) {
        this.shapeColor = shapeColor;
    }

    public String getShapeColor() {
        return shapeColor;
    }

    /** Обчислення площі фігури. */
    public abstract double calcArea();

    @Override
    public String toString() {
        return getClass().getSimpleName() + " [колір: " + shapeColor
                + ", площа: " + String.format("%.2f", calcArea()) + "]";
    }
}
