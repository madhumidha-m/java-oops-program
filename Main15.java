
abstract class Shape {

    abstract void calculateArea();

    void displayShape() {
        System.out.println("This is a shape");
    }
}
class Circle extends Shape {

    double radius = 5;

    @Override
    void calculateArea() {
        double area = 3.14 * radius * radius;
        System.out.println("Area of Circle: " + area);
    }
}

class Rectangle extends Shape {

    double length = 4;
    double breadth = 6;

    @Override
    void calculateArea() {
        double area = length * breadth;
        System.out.println("Area of Rectangle: " + area);
    }
}
public class Main15 {
    public static void main(String[] args) {

        Shape s;

        s = new Circle();     
        s.displayShape();
        s.calculateArea();

        s = new Rectangle(); 
        s.displayShape();
        s.calculateArea();
    }
}