package ua.kpi.lab10.task2_3.model;

public class Circle extends Shape {
    private static final long serialVersionUID = 1L;
    private final double radius;

    public Circle(String shapeColor, double radius) {
        super(shapeColor);
        this.radius = radius;
    }

    @Override
    public double calcArea() {
        return Math.PI * radius * radius;
    }
}
