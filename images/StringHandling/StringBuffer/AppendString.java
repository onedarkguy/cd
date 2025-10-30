import java.util.Scanner;

public class AppendString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter base string: ");
        StringBuffer sb = new StringBuffer(sc.nextLine());
        System.out.print("Enter string to append: ");
        String add = sc.nextLine();

        sb.append(add);
        System.out.println("Result: " + sb);
        sc.close();
    }
}
