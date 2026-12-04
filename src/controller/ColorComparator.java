package controller;

import model.Shape;

import java.util.Comparator;

/** Порядок за кольором (за алфавітом). */
public class ColorComparator implements Comparator<Shape> {
    @Override
    public int compare(Shape a, Shape b) {
        return a.getShapeColor().compareTo(b.getShapeColor());
    }
}
