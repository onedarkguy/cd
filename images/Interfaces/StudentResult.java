interface Sport {

    int sport_point = 20;

    void calculate();
}

class Student {

    int rollNumber;
    String name;

    Student(int rollNumber, String name) {
        this.rollNumber = rollNumber;
        this.name = name;
    }
}

class Test extends Student {

    int mark1, mark2;

    Test(int rollNumber, String name, int mark1, int mark2) {
        super(rollNumber, name);
        this.mark1 = mark1;
        this.mark2 = mark2;
    }
}

class Result extends Test implements Sport {

    Result(int rollNumber, String name, int mark1, int mark2) {
        super(rollNumber, name, mark1, mark2);
    }

    public void calculate() {
        int total_marks = mark1 + mark2 + sport_point;

        System.out.println("----- Student Result -----");
        System.out.println("Roll Number : " + rollNumber);
        System.out.println("Name        : " + name);
        System.out.println("Mark 1      : " + mark1);
        System.out.println("Mark 2      : " + mark2);
        System.out.println("Sport Point : " + sport_point);
        System.out.println("Total Marks : " + total_marks);
        System.out.println("--------------------------");
    }
}

public class StudentResult {

    public static void main(String[] args) {
        Result r = new Result(101, "Rahul", 80, 75);

        r.calculate();
    }
}
