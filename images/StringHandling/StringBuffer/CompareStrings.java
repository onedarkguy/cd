import java.util.Scanner;

public class CompareStrings {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first string: ");
        StringBuffer s1 = new StringBuffer(sc.nextLine());
        System.out.print("Enter second string: ");
        StringBuffer s2 = new StringBuffer(sc.nextLine());

        if (s1.toString().equals(s2.toString()))
            System.out.println("Strings are equal.");
        else
            System.out.println("Strings are not equal.");
        sc.close();
    }
}
