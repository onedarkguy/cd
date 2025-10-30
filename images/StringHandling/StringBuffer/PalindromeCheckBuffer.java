import java.util.Scanner;

public class PalindromeCheckBuffer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter string: ");
        StringBuffer sb = new StringBuffer(sc.nextLine());

        String reversed = new StringBuffer(sb).reverse().toString();
        if (sb.toString().equalsIgnoreCase(reversed))
            System.out.println("The string is a palindrome.");
        else
            System.out.println("The string is not a palindrome.");
        sc.close();
    }
}
