package controller;

import model.Shape;

import java.util.Comparator;

/** Порядок за зростанням площі. */
public class AreaComparator implements Comparator<Shape> {
    @Override
    public int compare(Shape a, Shape b) {
        return Double.compare(a.calcArea(), b.calcArea());
    }
}
