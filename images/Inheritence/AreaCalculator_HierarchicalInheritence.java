abstract class Figure {
    int dim1, dim2;

    Figure(int dim1, int dim2) {
        this.dim1 = dim1;
        this.dim2 = dim2;
    }

    abstract double area();
}

class Circle extends Figure {

    Circle(int radius) {
        super(radius, 0);
    }

    double area() {
        return Math.PI * dim1 * dim1;
    }
}

class Square extends Figure {

    Square(int side) {
        super(side, 0);
    }

    double area() {
        return dim1 * dim1;
    }
}

class Rectangle extends Figure {

    Rectangle(int length, int breadth) {
        super(length, breadth);
    }

    double area() {
        return dim1 * dim2;
    }
}

public class AreaCalculator_HierarchicalInheritence {
    public static void main(String[] args) {

        Circle c = new Circle(7);
        System.out.println("Area of Circle: " + c.area());

        Square s = new Square(5);
        System.out.println("Area of Square: " + s.area());

        Rectangle r = new Rectangle(4, 6);
        System.out.println("Area of Rectangle: " + r.area());
    }
}
