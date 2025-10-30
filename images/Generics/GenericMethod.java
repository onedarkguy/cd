import java.util.Scanner;

class GenericMethodExample {

    public static <T> void operate(T a, T b) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your choice (1: Add/Concat, 2: Subtract/Substring): ");

        int choice = sc.nextInt();

        if (a instanceof Number && b instanceof Number) {

            double x = ((Number) a).doubleValue();

            double y = ((Number) b).doubleValue();

            if (choice == 1) {

                System.out.println("Addition Result: " + (x + y));

            } else if (choice == 2) {

                System.out.println("Subtraction Result: " + (x - y));

            } else {

                System.out.println("Invalid Choice");

            }

        }

        else if (a instanceof String && b instanceof String) {

            String s1 = (String) a;

            String s2 = (String) b;

            if (choice == 1) {

                System.out.println("Concatenation Result: " + s1 + s2);

            } else if (choice == 2) {

                if (s1.contains(s2)) {

                    System.out.println("Substring found: " + s2);

                } else {

                    System.out.println("Substring not found.");

                }

            } else {

                System.out.println("Invalid Choice");

            }

        }

        else {

            System.out.println("Unsupported data types.");

        }

    }

}

public class GenericMethod {

    public static void main(String[] args) {

        GenericMethodExample.operate(20, 10);

        GenericMethodExample.operate("HelloWorld", "World");

    }

}