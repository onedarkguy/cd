import java.util.Scanner;

public class ReplaceSubstring {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter string: ");
        StringBuffer sb = new StringBuffer(sc.nextLine());
        System.out.print("Enter old substring: ");
        String oldSub = sc.nextLine();
        System.out.print("Enter new substring: ");
        String newSub = sc.nextLine();

        String result = sb.toString().replace(oldSub, newSub);
        System.out.println("Result: " + result);
        sc.close();
    }
}
