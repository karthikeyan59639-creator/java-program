import java.util.Scanner;

class Shape {
    double area() {
        return 0;
    }
}

class Circle extends Shape {
    double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    double area() {
        return Math.PI * radius * radius;
    }
}

class Rectangle extends Shape {
    double length, width;

    Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    double area() {
        return length * width;
    }
}

public class ShapeProgram {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Name: A Karthikeyan");
        System.out.println("Register No: 2117240020186");

        System.out.print("Enter radius: ");
        double radius = sc.nextDouble();

        System.out.print("Enter length: ");
        double length = sc.nextDouble();

        System.out.print("Enter width: ");
        double width = sc.nextDouble();

        Circle c = new Circle(radius);
        Rectangle r = new Rectangle(length, width);

        System.out.println("Area of Circle = " + c.area());
        System.out.println("Area of Rectangle = " + r.area());

        sc.close();
    }
}