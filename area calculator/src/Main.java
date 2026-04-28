import java.util.ArrayList;
import java.util.List;

abstract class Shape{
    abstract double calculateArea();
}

class Circle extends Shape{
    private double radius;

    public Circle(double radius){
        this.radius = radius;
    }

    @Override
    public double calculateArea() {
        return Math.PI * Math.pow(radius, 2);
    }
}

class Rectangle extends Shape{
    private double length;
    private double width;

    public Rectangle(double length, double width){
        this.length = length;
        this.width = width;
    }

    @Override
    public double calculateArea() {
        return length * width;
    }
}

class Triangle extends Shape{
    private double length;
    private double width;

    public Triangle(double length, double width){
        this.length = length;
        this.width = width;
    }

    @Override
    public double calculateArea() {
        return 0.5 * length * width;
    }
}

class ShapeUtils {
    public static void printAreas(List<Shape> shapes) {
        for (Shape shape : shapes) {
            System.out.println("Area: " + shape.calculateArea());
        }
    }
}


public class Main {
    public static void main(String[] args) {
        List<Shape> shapes = new ArrayList<>();

        shapes.add(new Circle(2.5));
        shapes.add(new Triangle(4.7,6.7));
        shapes.add(new Rectangle(5.5,10.5));

        ShapeUtils.printAreas(shapes);
    }
}