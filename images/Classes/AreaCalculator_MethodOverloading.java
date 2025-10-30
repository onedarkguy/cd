class AreaCalculator {

    public double area(double side) {
        return side * side;
    }

    public double area(double length, double width) {
        return length * width;
    }

    public double area(float radius) {
        return Math.PI * radius * radius;
    }

    public double area(double base, double height, boolean isTriangle) {
        if (isTriangle) {
            return 0.5 * base * height;
        }
        return 0;
    }
}

public class AreaCalculator_MethodOverloading {
    public static void main(String[] args) {
        AreaCalculator calculator = new AreaCalculator();

        double squareArea = calculator.area(5.0);
        System.out.println("Area of Square: " + squareArea);

        double rectangleArea = calculator.area(4.0, 6.0);
        System.out.println("Area of Rectangle: " + rectangleArea);

        double circleArea = calculator.area(7.0f);
        System.out.println("Area of Circle: " + circleArea);

        double triangleArea = calculator.area(8.0, 3.0, true);
        System.out.println("Area of Triangle: " + triangleArea);
    }
}
