import java.util.Scanner;

public class InsertString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter base string: ");
        StringBuffer sb = new StringBuffer(sc.nextLine());
        System.out.print("Enter position to insert at: ");
        int pos = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter string to insert: ");
        String ins = sc.nextLine();

        sb.insert(pos, ins);
        System.out.println("Result: " + sb);
        sc.close();
    }
}
