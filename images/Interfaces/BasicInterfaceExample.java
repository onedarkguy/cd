interface Flyable {

    void fly();
}

interface Swimmable {

    void swim();
}

class Duck implements Flyable, Swimmable {

    public void fly() {
        System.out.println("The duck is flying with its wings.");
    }

    public void swim() {
        System.out.println("The duck is swimming in the pond.");
    }
}

public class BasicInterfaceExample {

    public static void main(String[] args) {
        Duck d = new Duck();

        d.fly();
        d.swim();
    }
}
