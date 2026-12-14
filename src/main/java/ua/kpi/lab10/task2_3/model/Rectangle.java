package ua.kpi.lab10.task2_3.model;

public class Rectangle extends Shape {
    private static final long serialVersionUID = 1L;
    private final double width;
    private final double height;

    public Rectangle(String shapeColor, double width, double height) {
        super(shapeColor);
        this.width = width;
        this.height = height;
    }

    @Override
    public double calcArea() {
        return width * height;
    }
}
