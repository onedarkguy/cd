import java.util.Scanner;

public class DeleteSubstring {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter string: ");
        StringBuffer sb = new StringBuffer(sc.nextLine());
        System.out.print("Enter start index: ");
        int start = sc.nextInt();
        System.out.print("Enter end index: ");
        int end = sc.nextInt();

        sb.delete(start, end);
        System.out.println("Result: " + sb);
        sc.close();
    }
}
