//Edu/lis/24/117
//Nwukabu Hosea 
//Library and information science
//LAB 6
//TASK 6.1: Rectangle.

public class Rectangle {
    private double length;
    private double width;

    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    public double getLength() {
        return length;
    }

    public double getWidth() {
        return width;
    }

    public double area() {
        return length * width;
    }

    public double perimeter() {
        return 4 * (length + width);
    }
}
public class TestRectangle {
    public static void main(String[] args) {
        Rectangle r1 = new Rectangle(8, 6);
        Rectangle r2 = new Rectangle(10, 5);

        System.out.println("Rectangle 1 - Length: " + r1.getLength() + ", Width: " + r1.getWidth());
        System.out.println("Area: " + r1.area() + ", Perimeter: " + r1.perimeter());

        System.out.println("Rectangle 2 - Length: " + r2.getLength() + ", Width: " + r2.getWidth());
        System.out.println("Area: " + r2.area() + ", Perimeter: " + r2.perimeter());
    }
}
