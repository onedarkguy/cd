class Vehicle {
    String brand;
    int year;

    Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }

    void display() {
        System.out.println("Brand: " + brand);
        System.out.println("Year: " + year);
    }
}

class Car extends Vehicle {
    String model;

    Car(String brand, int year, String model) {
        super(brand, year);
        this.model = model;
    }

    void display() {
        super.display();
        System.out.println("Model: " + model);
    }
}

public class VehicleCar_SingleInheritence {
    public static void main(String[] args) {
        Car car = new Car("Mahindra", 2025, "XEV 9e");
        car.display();
    }
}
