package ua.kpi.lab10.task2_3.model;

import java.io.Serializable;

public abstract class Shape implements Serializable {
    private static final long serialVersionUID = 1L;
    private final String shapeColor;

    public Shape(String shapeColor) {
        this.shapeColor = shapeColor;
    }

    public String getShapeColor() {
        return shapeColor;
    }

    public abstract double calcArea();

    @Override
    public String toString() {
        return String.format("%s [color=%s, area=%.2f]",
                getClass().getSimpleName(), shapeColor, calcArea());
    }
}
