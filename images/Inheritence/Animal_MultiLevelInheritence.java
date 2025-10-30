class Animal {
    public void eat() {
        System.out.println("Animal eats");
    }
}

class Mammal extends Animal {
    public void eat() {
        System.out.println("Mammal eats");
        super.eat();
    }
}

class Dog extends Mammal {
    public void eat() {
        System.out.println("Dog eats");
        super.eat();
    }
}

public class Animal_MultiLevelInheritence {
    public static void main(String args[]) {
        Dog d = new Dog();
        d.eat();
    }
}