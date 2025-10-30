class GenericClass<T> {

    T obj;

    GenericClass(T obj) {

        this.obj = obj;

    }

    public void print() {

        System.out.println("Object: " + obj);

    }

}

public class DifferentDatatypes {

    public static void main(String[] args) {

        GenericClass<String> obj1 = new GenericClass<>("Hello Generics");

        obj1.print();

        GenericClass<Integer> obj2 = new GenericClass<>(101);

        obj2.print();

    }

}